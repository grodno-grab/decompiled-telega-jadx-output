package tech.kwik.core.stream;

import java.io.InputStream;
import java.io.OutputStream;
import java.util.concurrent.locks.ReentrantLock;
import tech.kwik.core.QuicConstants$TransportErrorCode;
import tech.kwik.core.QuicStream;
import tech.kwik.core.frame.StreamFrame;
import tech.kwik.core.impl.QuicConnectionImpl;
import tech.kwik.core.impl.Role;
import tech.kwik.core.impl.TransportError;
import tech.kwik.core.impl.Version;
import tech.kwik.core.log.Logger;

/* JADX INFO: loaded from: classes5.dex */
public class QuicStreamImpl implements QuicStream {
    protected final QuicConnectionImpl connection;
    private volatile boolean inputClosed;
    private final StreamInputStream inputStream;
    protected final Logger log;
    private volatile boolean outputClosed;
    private final StreamOutputStream outputStream;
    protected final Version quicVersion;
    protected final Role role;
    private final ReentrantLock stateLock;
    protected final int streamId;
    private final StreamManager streamManager;

    public QuicStreamImpl(Version version, int i, Role role, QuicConnectionImpl quicConnectionImpl, StreamManager streamManager, FlowControl flowControl, Logger logger) {
        this(version, i, role, quicConnectionImpl, streamManager, flowControl, logger, null);
    }

    QuicStreamImpl(Version version, int i, Role role, QuicConnectionImpl quicConnectionImpl, StreamManager streamManager, FlowControl flowControl, Logger logger, Integer num) {
        this.quicVersion = version;
        this.streamId = i;
        this.role = role;
        this.connection = quicConnectionImpl;
        this.streamManager = streamManager;
        this.log = logger;
        if (isBidirectional() || (isUnidirectional() && isPeerInitiated())) {
            this.inputStream = new StreamInputStreamImpl(this, determineInitialReceiveBufferSize(), logger);
        } else {
            this.inputStream = new NullStreamInputStream();
        }
        if (isBidirectional() || (isUnidirectional() && isSelfInitiated())) {
            this.outputStream = createStreamOutputStream(num, flowControl);
        } else {
            this.outputStream = new NullStreamOutputStream();
        }
        this.stateLock = new ReentrantLock();
    }

    private long determineInitialReceiveBufferSize() {
        if (isBidirectional()) {
            return this.streamManager.getMaxBidirectionalStreamBufferSize();
        }
        return this.streamManager.getMaxUnidirectionalStreamBufferSize();
    }

    @Override // tech.kwik.core.QuicStream
    public InputStream getInputStream() {
        return this.inputStream;
    }

    @Override // tech.kwik.core.QuicStream
    public OutputStream getOutputStream() {
        return this.outputStream;
    }

    long addStreamData(StreamFrame streamFrame) throws TransportError {
        if (isBidirectional() || (isUnidirectional() && isPeerInitiated())) {
            return this.inputStream.addDataFrom(streamFrame);
        }
        throw new TransportError(QuicConstants$TransportErrorCode.STREAM_STATE_ERROR);
    }

    long getReceivedMaxOffset() {
        return this.inputStream.getCurrentReceiveOffset();
    }

    @Override // tech.kwik.core.QuicStream
    public int getStreamId() {
        return this.streamId;
    }

    @Override // tech.kwik.core.QuicStream
    public boolean isUnidirectional() {
        return (this.streamId & 2) == 2;
    }

    @Override // tech.kwik.core.QuicStream
    public boolean isClientInitiatedBidirectional() {
        return (this.streamId & 3) == 0;
    }

    @Override // tech.kwik.core.QuicStream
    public boolean isServerInitiatedBidirectional() {
        return (this.streamId & 3) == 1;
    }

    public boolean isSelfInitiated() {
        Role role = this.role;
        if (role == Role.Client && (this.streamId & 1) == 0) {
            return true;
        }
        return role == Role.Server && (this.streamId & 1) == 1;
    }

    public boolean isPeerInitiated() {
        return !isSelfInitiated();
    }

    @Override // tech.kwik.core.QuicStream
    public void abortReading(long j) {
        this.inputStream.abortReading(j);
    }

    @Override // tech.kwik.core.QuicStream
    public void resetStream(long j) {
        this.outputStream.reset(j);
    }

    public String toString() {
        return "Stream " + this.streamId;
    }

    protected StreamOutputStream createStreamOutputStream(Integer num, FlowControl flowControl) {
        return new StreamOutputStreamImpl(this, num, flowControl, this.log);
    }

    long terminateStream(long j, long j2) {
        return this.inputStream.terminate(j, j2);
    }

    protected void resetOutputStream() {
        this.outputStream.resetOutputStream();
    }

    protected void stopFlowControl() {
        this.outputStream.stopFlowControl();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void abort() {
        this.outputStream.abort();
        this.inputStream.abort();
    }

    void updateConnectionFlowControl(int i) {
        this.streamManager.updateConnectionFlowControl(i);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001b A[Catch: all -> 0x0013, TRY_LEAVE, TryCatch #0 {all -> 0x0013, blocks: (B:2:0x0000, B:4:0x000e, B:11:0x001b, B:9:0x0015), top: B:16:0x0000 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    void outputClosed() {
        /*
            r2 = this;
            java.util.concurrent.locks.ReentrantLock r0 = r2.stateLock     // Catch: java.lang.Throwable -> L13
            r0.lock()     // Catch: java.lang.Throwable -> L13
            r0 = 1
            r2.outputClosed = r0     // Catch: java.lang.Throwable -> L13
            boolean r0 = r2.isBidirectional()     // Catch: java.lang.Throwable -> L13
            if (r0 == 0) goto L15
            boolean r0 = r2.inputClosed     // Catch: java.lang.Throwable -> L13
            if (r0 != 0) goto L1b
            goto L15
        L13:
            r0 = move-exception
            goto L28
        L15:
            boolean r0 = r2.isUnidirectional()     // Catch: java.lang.Throwable -> L13
            if (r0 == 0) goto L22
        L1b:
            tech.kwik.core.stream.StreamManager r0 = r2.streamManager     // Catch: java.lang.Throwable -> L13
            int r1 = r2.streamId     // Catch: java.lang.Throwable -> L13
            r0.streamClosed(r1)     // Catch: java.lang.Throwable -> L13
        L22:
            java.util.concurrent.locks.ReentrantLock r0 = r2.stateLock
            r0.unlock()
            return
        L28:
            java.util.concurrent.locks.ReentrantLock r1 = r2.stateLock
            r1.unlock()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: tech.kwik.core.stream.QuicStreamImpl.outputClosed():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001b A[Catch: all -> 0x0013, TRY_LEAVE, TryCatch #0 {all -> 0x0013, blocks: (B:2:0x0000, B:4:0x000e, B:11:0x001b, B:9:0x0015), top: B:16:0x0000 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    void inputClosed() {
        /*
            r2 = this;
            java.util.concurrent.locks.ReentrantLock r0 = r2.stateLock     // Catch: java.lang.Throwable -> L13
            r0.lock()     // Catch: java.lang.Throwable -> L13
            r0 = 1
            r2.inputClosed = r0     // Catch: java.lang.Throwable -> L13
            boolean r0 = r2.isBidirectional()     // Catch: java.lang.Throwable -> L13
            if (r0 == 0) goto L15
            boolean r0 = r2.outputClosed     // Catch: java.lang.Throwable -> L13
            if (r0 != 0) goto L1b
            goto L15
        L13:
            r0 = move-exception
            goto L28
        L15:
            boolean r0 = r2.isUnidirectional()     // Catch: java.lang.Throwable -> L13
            if (r0 == 0) goto L22
        L1b:
            tech.kwik.core.stream.StreamManager r0 = r2.streamManager     // Catch: java.lang.Throwable -> L13
            int r1 = r2.streamId     // Catch: java.lang.Throwable -> L13
            r0.streamClosed(r1)     // Catch: java.lang.Throwable -> L13
        L22:
            java.util.concurrent.locks.ReentrantLock r0 = r2.stateLock
            r0.unlock()
            return
        L28:
            java.util.concurrent.locks.ReentrantLock r1 = r2.stateLock
            r1.unlock()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: tech.kwik.core.stream.QuicStreamImpl.inputClosed():void");
    }
}
