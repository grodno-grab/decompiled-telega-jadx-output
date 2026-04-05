package tech.kwik.core.stream;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.function.Function;
import tech.kwik.core.common.EncryptionLevel;
import tech.kwik.core.frame.DataBlockedFrame;
import tech.kwik.core.frame.QuicFrame;
import tech.kwik.core.frame.ResetStreamFrame;
import tech.kwik.core.frame.StreamDataBlockedFrame;
import tech.kwik.core.frame.StreamFrame;
import tech.kwik.core.log.Logger;

/* JADX INFO: loaded from: classes5.dex */
class StreamOutputStreamImpl extends StreamOutputStream implements FlowControlUpdateListener {
    private volatile boolean aborted;
    private long blockedOffset;
    private boolean closed;
    private long currentOffset;
    protected final FlowControl flowController;
    private final Object lock = new Object();
    private final Logger log;
    private final int maxBufferSize;
    private final QuicStreamImpl quicStream;
    private volatile boolean reset;
    private volatile long resetErrorCode;
    private final RetransmitBuffer retransmitBuffer;
    private final SendBuffer sendBuffer;
    private volatile boolean sendRequestQueued;

    StreamOutputStreamImpl(QuicStreamImpl quicStreamImpl, Integer num, FlowControl flowControl, Logger logger) {
        this.quicStream = quicStreamImpl;
        this.flowController = flowControl;
        SendBuffer sendBuffer = new SendBuffer(num);
        this.sendBuffer = sendBuffer;
        this.log = logger;
        this.maxBufferSize = sendBuffer.getMaxSize();
        this.retransmitBuffer = new RetransmitBuffer();
        flowControl.streamOpened(quicStreamImpl);
        flowControl.register(quicStreamImpl, this);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws IOException {
        checkState();
        try {
            int i3 = this.maxBufferSize;
            if (i2 <= i3) {
                this.sendBuffer.write(bArr, i, i2);
                synchronized (this.lock) {
                    try {
                        if (!this.sendRequestQueued) {
                            this.sendRequestQueued = true;
                            this.quicStream.connection.send(new StreamOutputStreamImpl$$ExternalSyntheticLambda0(this), 20, getEncryptionLevel(), new StreamOutputStreamImpl$$ExternalSyntheticLambda1(this), true);
                        }
                    } finally {
                    }
                }
                return;
            }
            int i4 = i3 / 2;
            int i5 = i2 / i4;
            for (int i6 = 0; i6 < i5; i6++) {
                write(bArr, (i6 * i4) + i, i4);
            }
            int i7 = i2 % i4;
            if (i7 > 0) {
                write(bArr, i + (i5 * i4), i7);
            }
        } catch (InterruptedException unused) {
            throw new InterruptedIOException("write failed because stream was " + (!this.closed ? this.reset ? "reset" : "aborted" : "closed"));
        }
    }

    @Override // java.io.OutputStream
    public void write(int i) throws IOException {
        write(new byte[]{(byte) i}, 0, 1);
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        checkState();
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.closed || this.aborted || this.reset) {
            return;
        }
        this.sendBuffer.close();
        this.closed = true;
        synchronized (this.lock) {
            try {
                if (!this.sendRequestQueued) {
                    this.sendRequestQueued = true;
                    this.quicStream.connection.send(new StreamOutputStreamImpl$$ExternalSyntheticLambda0(this), 20, getEncryptionLevel(), new StreamOutputStreamImpl$$ExternalSyntheticLambda1(this), true);
                }
            } finally {
            }
        }
    }

    private void checkState() throws IOException {
        if (this.closed || this.reset) {
            throw new IOException("output stream " + (this.closed ? "already closed" : "is reset"));
        }
        if (this.aborted) {
            throw new IOException("output aborted because connection is closed");
        }
    }

    QuicFrame sendFrame(int i) {
        StreamFrame streamFrame = null;
        if (this.reset) {
            return null;
        }
        synchronized (this.lock) {
            this.sendRequestQueued = false;
        }
        if (this.retransmitBuffer.hasDataToRetransmit()) {
            streamFrame = this.retransmitBuffer.getFrameToRetransmit(i);
            this.quicStream.log.recovery("Retransmitted lost stream frame " + streamFrame);
        } else if (this.sendBuffer.hasData()) {
            long flowControlLimit = this.flowController.getFlowControlLimit(this.quicStream);
            int availableBytes = this.sendBuffer.getAvailableBytes();
            long j = this.currentOffset;
            if (flowControlLimit > j || availableBytes == 0) {
                QuicStreamImpl quicStreamImpl = this.quicStream;
                int iMin = Integer.min(availableBytes, (i - new StreamFrame(quicStreamImpl.quicVersion, quicStreamImpl.streamId, j, new byte[0], false).getFrameLength()) - 1);
                int iMin2 = Integer.min((int) (this.flowController.increaseFlowControlLimit(this.quicStream, this.currentOffset + ((long) iMin)) - this.currentOffset), iMin);
                SendBuffer sendBuffer = this.sendBuffer;
                QuicStreamImpl quicStreamImpl2 = this.quicStream;
                streamFrame = sendBuffer.getStreamFrame(quicStreamImpl2.quicVersion, quicStreamImpl2.streamId, this.currentOffset, iMin2);
                if (streamFrame != null) {
                    this.currentOffset += (long) streamFrame.getLength();
                }
                if (streamFrame != null && streamFrame.isFinal()) {
                    finalFrameSent();
                }
            } else if (j != this.blockedOffset) {
                this.blockedOffset = j;
                this.log.stream(this.quicStream + " blocked at " + j);
                this.quicStream.connection.send(new StreamOutputStreamImpl$$ExternalSyntheticLambda4(this), StreamDataBlockedFrame.getMaxSize(this.quicStream.streamId), EncryptionLevel.App, new StreamOutputStreamImpl$$ExternalSyntheticLambda5(this), true);
                return null;
            }
        }
        if (streamFrame != null && (this.sendBuffer.hasData() || this.retransmitBuffer.hasDataToRetransmit())) {
            synchronized (this.lock) {
                this.sendRequestQueued = true;
            }
            this.quicStream.connection.send(new StreamOutputStreamImpl$$ExternalSyntheticLambda0(this), 20, getEncryptionLevel(), new StreamOutputStreamImpl$$ExternalSyntheticLambda1(this), true);
        }
        return streamFrame;
    }

    protected void finalFrameSent() {
        stopFlowControl();
        this.quicStream.outputClosed();
    }

    @Override // tech.kwik.core.stream.FlowControlUpdateListener
    public void streamNotBlocked(int i) {
        this.log.stream(this.quicStream + " unblocked at " + this.currentOffset);
        this.quicStream.connection.send(new StreamOutputStreamImpl$$ExternalSyntheticLambda0(this), 20, getEncryptionLevel(), new StreamOutputStreamImpl$$ExternalSyntheticLambda1(this), false);
    }

    void interruptBlockingThread() {
        this.sendBuffer.interruptBlockedWriter();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public QuicFrame sendBlockReason(int i) {
        int i2 = AnonymousClass1.$SwitchMap$tech$kwik$core$stream$BlockReason[this.flowController.getFlowControlBlockReason(this.quicStream).ordinal()];
        if (i2 == 1) {
            QuicStreamImpl quicStreamImpl = this.quicStream;
            return new StreamDataBlockedFrame(quicStreamImpl.quicVersion, quicStreamImpl.streamId, this.currentOffset);
        }
        if (i2 != 2) {
            return null;
        }
        return new DataBlockedFrame(this.flowController.getConnectionDataLimit());
    }

    /* JADX INFO: renamed from: tech.kwik.core.stream.StreamOutputStreamImpl$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$tech$kwik$core$stream$BlockReason;

        static {
            int[] iArr = new int[BlockReason.values().length];
            $SwitchMap$tech$kwik$core$stream$BlockReason = iArr;
            try {
                iArr[BlockReason.STREAM_DATA_BLOCKED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$tech$kwik$core$stream$BlockReason[BlockReason.DATA_BLOCKED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void retransmitSendBlockReason(QuicFrame quicFrame) {
        this.quicStream.connection.send(new StreamOutputStreamImpl$$ExternalSyntheticLambda4(this), StreamDataBlockedFrame.getMaxSize(this.quicStream.streamId), EncryptionLevel.App, new StreamOutputStreamImpl$$ExternalSyntheticLambda5(this), true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void retransmitStreamFrame(QuicFrame quicFrame) {
        if (this.reset) {
            return;
        }
        this.retransmitBuffer.add((StreamFrame) quicFrame);
        this.quicStream.connection.send(new StreamOutputStreamImpl$$ExternalSyntheticLambda0(this), 20, getEncryptionLevel(), new StreamOutputStreamImpl$$ExternalSyntheticLambda1(this), true);
    }

    protected EncryptionLevel getEncryptionLevel() {
        return EncryptionLevel.App;
    }

    @Override // tech.kwik.core.stream.StreamOutputStream
    protected void resetOutputStream() {
        this.closed = false;
        restart();
    }

    private void restart() {
        this.currentOffset = 0L;
        this.sendBuffer.clear();
        this.sendRequestQueued = false;
    }

    @Override // tech.kwik.core.stream.StreamOutputStream
    protected void reset(long j) {
        if (this.closed || this.reset) {
            return;
        }
        this.reset = true;
        this.resetErrorCode = j;
        discardAllData();
        this.quicStream.connection.send(new Function() { // from class: tech.kwik.core.stream.StreamOutputStreamImpl$$ExternalSyntheticLambda2
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return this.f$0.createResetFrame(((Integer) obj).intValue());
            }
        }, ResetStreamFrame.getMaximumFrameSize(this.quicStream.streamId, j), EncryptionLevel.App, new StreamOutputStreamImpl$$ExternalSyntheticLambda3(this), true);
        interruptBlockingThread();
        this.quicStream.outputClosed();
    }

    private void discardAllData() {
        this.sendBuffer.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public QuicFrame createResetFrame(int i) {
        return new ResetStreamFrame(this.quicStream.streamId, this.resetErrorCode, this.currentOffset);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void retransmitResetFrame(QuicFrame quicFrame) {
        this.quicStream.connection.send(quicFrame, new StreamOutputStreamImpl$$ExternalSyntheticLambda3(this));
    }

    @Override // tech.kwik.core.stream.StreamOutputStream
    protected void stopFlowControl() {
        this.flowController.unregister(this.quicStream);
        this.flowController.streamClosed(this.quicStream);
    }

    @Override // tech.kwik.core.stream.StreamOutputStream
    void abort() {
        this.aborted = true;
        interruptBlockingThread();
    }
}
