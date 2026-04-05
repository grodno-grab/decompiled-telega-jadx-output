package tech.kwik.core.stream;

import j$.time.Duration;
import j$.time.Instant;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.nio.ByteBuffer;
import org.telegram.tgnet.ConnectionsManager;
import tech.kwik.core.QuicConstants$TransportErrorCode;
import tech.kwik.core.frame.MaxStreamDataFrame;
import tech.kwik.core.frame.QuicFrame;
import tech.kwik.core.frame.StopSendingFrame;
import tech.kwik.core.frame.StreamFrame;
import tech.kwik.core.impl.TransportError;
import tech.kwik.core.log.Logger;

/* JADX INFO: loaded from: classes5.dex */
class StreamInputStreamImpl extends StreamInputStream {
    protected static long waitForNextFrameTimeout = Long.MAX_VALUE;
    private volatile boolean aborted;
    private volatile Thread blockingReaderThread;
    private volatile boolean closed;
    private long largestOffsetReceived;
    private long lastCommunicatedMaxData;
    private final Logger log;
    private final QuicStreamImpl quicStream;
    private long receiverFlowControlLimit;
    private final long receiverMaxDataIncrement;
    private volatile boolean reset;
    private final Object addMonitor = new Object();
    private volatile long finalSize = -1;
    private final ReceiveBuffer receiveBuffer = new ReceiveBufferImpl();

    public StreamInputStreamImpl(QuicStreamImpl quicStreamImpl, long j, Logger logger) {
        this.quicStream = quicStreamImpl;
        this.log = logger;
        this.receiverFlowControlLimit = j;
        this.lastCommunicatedMaxData = j;
        this.receiverMaxDataIncrement = (long) (j * 0.1f);
    }

    @Override // tech.kwik.core.stream.StreamInputStream
    long addDataFrom(StreamFrame streamFrame) throws TransportError {
        long jMax;
        if (this.finalSize >= 0 && streamFrame.getUpToOffset() > this.finalSize) {
            throw new TransportError(QuicConstants$TransportErrorCode.FINAL_SIZE_ERROR);
        }
        if (this.finalSize >= 0 && streamFrame.isFinal() && streamFrame.getUpToOffset() != this.finalSize) {
            throw new TransportError(QuicConstants$TransportErrorCode.FINAL_SIZE_ERROR);
        }
        if (streamFrame.isFinal()) {
            this.finalSize = streamFrame.getUpToOffset();
        }
        if (this.aborted || this.closed || this.reset) {
            return 0L;
        }
        synchronized (this.addMonitor) {
            try {
                if (streamFrame.getUpToOffset() > this.receiverFlowControlLimit) {
                    this.log.error("Flow control error on stream " + this.quicStream.streamId + ": frame up to offset " + streamFrame.getUpToOffset() + " exceeds flow control limit " + this.receiverFlowControlLimit);
                    throw new TransportError(QuicConstants$TransportErrorCode.FLOW_CONTROL_ERROR);
                }
                this.receiveBuffer.add(streamFrame);
                jMax = Long.max(0L, streamFrame.getUpToOffset() - this.largestOffsetReceived);
                this.largestOffsetReceived = Long.max(this.largestOffsetReceived, streamFrame.getUpToOffset());
                this.addMonitor.notifyAll();
            } catch (Throwable th) {
                throw th;
            }
        }
        return jMax;
    }

    @Override // tech.kwik.core.stream.StreamInputStream
    long getCurrentReceiveOffset() {
        return this.largestOffsetReceived;
    }

    @Override // java.io.InputStream
    public int available() {
        long jBytesAvailable = this.receiveBuffer.bytesAvailable();
        return jBytesAvailable > 2147483647L ? ConnectionsManager.DEFAULT_DATACENTER_ID : (int) jBytesAvailable;
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        byte[] bArr = new byte[1];
        int i = read(bArr, 0, 1);
        if (i == 1) {
            return bArr[0] & 255;
        }
        if (i < 0) {
            return -1;
        }
        throw new RuntimeException();
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        if (i2 == 0) {
            return 0;
        }
        Instant instantNow = Instant.now();
        long jMax = waitForNextFrameTimeout;
        while (!this.aborted && !this.closed && !this.reset) {
            synchronized (this.addMonitor) {
                try {
                    this.blockingReaderThread = Thread.currentThread();
                    int i3 = this.receiveBuffer.read(ByteBuffer.wrap(bArr, i, i2));
                    if (i3 > 0) {
                        updateAllowedFlowControl(i3);
                        return i3;
                    }
                    if (i3 < 0) {
                        allDataRead();
                        return -1;
                    }
                    try {
                        this.addMonitor.wait(jMax);
                    } catch (InterruptedException unused) {
                    }
                    if (this.receiveBuffer.bytesAvailable() == 0) {
                        long millis = Duration.between(instantNow, Instant.now()).toMillis();
                        long j = waitForNextFrameTimeout;
                        if (millis > j) {
                            throw new SocketTimeoutException("Read timeout on stream " + this.quicStream.streamId + "; read up to " + this.receiveBuffer.readOffset());
                        }
                        jMax = Long.max(1L, j - millis);
                    }
                } finally {
                    this.blockingReaderThread = null;
                }
            }
        }
        throw new IOException(!this.aborted ? this.closed ? "Stream closed" : "Stream reset by peer" : "Connection closed");
    }

    private void allDataRead() {
        this.quicStream.inputClosed();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        abortReading(0L);
    }

    @Override // tech.kwik.core.stream.StreamInputStream
    void abortReading(long j) {
        if (!this.receiveBuffer.allDataReceived()) {
            QuicStreamImpl quicStreamImpl = this.quicStream;
            quicStreamImpl.connection.send(new StopSendingFrame(quicStreamImpl.quicVersion, Integer.valueOf(quicStreamImpl.streamId), Long.valueOf(j)), new StreamInputStreamImpl$$ExternalSyntheticLambda0(this), true);
        }
        this.closed = true;
        this.receiveBuffer.discardAllData();
        interruptBlockingReader();
        this.quicStream.inputClosed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void retransmitStopInput(QuicFrame quicFrame) {
        if (this.receiveBuffer.allDataReceived()) {
            return;
        }
        this.quicStream.connection.send(quicFrame, new StreamInputStreamImpl$$ExternalSyntheticLambda0(this));
    }

    private void updateAllowedFlowControl(int i) {
        this.receiverFlowControlLimit += (long) i;
        this.quicStream.updateConnectionFlowControl(i);
        long j = this.receiverFlowControlLimit;
        if (j - this.lastCommunicatedMaxData > this.receiverMaxDataIncrement) {
            QuicStreamImpl quicStreamImpl = this.quicStream;
            quicStreamImpl.connection.send(new MaxStreamDataFrame(quicStreamImpl.streamId, j), new StreamInputStreamImpl$$ExternalSyntheticLambda1(this), true);
            this.lastCommunicatedMaxData = this.receiverFlowControlLimit;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void retransmitMaxData(QuicFrame quicFrame) {
        QuicStreamImpl quicStreamImpl = this.quicStream;
        quicStreamImpl.connection.send(new MaxStreamDataFrame(quicStreamImpl.streamId, this.receiverFlowControlLimit), new StreamInputStreamImpl$$ExternalSyntheticLambda1(this));
        this.quicStream.log.recovery("Retransmitted max stream data, because lost frame " + quicFrame);
    }

    @Override // tech.kwik.core.stream.StreamInputStream
    long terminate(long j, long j2) throws TransportError {
        if (this.finalSize >= 0 && j2 != this.finalSize) {
            throw new TransportError(QuicConstants$TransportErrorCode.FINAL_SIZE_ERROR);
        }
        long j3 = this.largestOffsetReceived;
        if (j2 < j3) {
            throw new TransportError(QuicConstants$TransportErrorCode.FINAL_SIZE_ERROR);
        }
        long j4 = j2 - j3;
        if (this.finalSize < 0) {
            this.finalSize = j2;
        }
        if (!this.aborted && !this.closed && !this.reset) {
            this.reset = true;
            this.quicStream.updateConnectionFlowControl((int) (this.finalSize - this.receiveBuffer.readOffset()));
            this.receiveBuffer.discardAllData();
            interruptBlockingReader();
            this.quicStream.inputClosed();
        }
        return j4;
    }

    @Override // tech.kwik.core.stream.StreamInputStream
    void abort() {
        this.aborted = true;
        interruptBlockingReader();
    }

    private void interruptBlockingReader() {
        Thread thread = this.blockingReaderThread;
        if (thread != null) {
            thread.interrupt();
        }
    }
}
