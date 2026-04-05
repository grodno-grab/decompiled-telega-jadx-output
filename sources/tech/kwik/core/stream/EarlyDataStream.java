package tech.kwik.core.stream;

import java.io.IOException;
import tech.kwik.core.common.EncryptionLevel;
import tech.kwik.core.impl.QuicClientConnectionImpl;
import tech.kwik.core.impl.Role;
import tech.kwik.core.impl.Version;
import tech.kwik.core.log.Logger;

/* JADX INFO: loaded from: classes5.dex */
public class EarlyDataStream extends QuicStreamImpl {
    private byte[] earlyData;
    private boolean earlyDataIsFinalInStream;
    private volatile boolean earlyDataSent;
    private volatile boolean finalFrameSent;
    private final FlowControl flowController;
    private byte[] remainingData;
    private volatile boolean sendingEarlyData;
    private boolean writingEarlyData;

    public EarlyDataStream(Version version, int i, QuicClientConnectionImpl quicClientConnectionImpl, StreamManager streamManager, FlowControl flowControl, Logger logger) {
        super(version, i, Role.Client, quicClientConnectionImpl, streamManager, flowControl, logger);
        this.sendingEarlyData = true;
        this.earlyData = new byte[0];
        this.remainingData = new byte[0];
        this.writingEarlyData = true;
        this.flowController = flowControl;
    }

    public void writeRemaining(boolean z) throws IOException {
        this.writingEarlyData = false;
        if (z) {
            if (this.remainingData.length > 0) {
                getOutputStream().write(this.remainingData);
                getOutputStream().close();
                return;
            } else {
                this.earlyDataSent = true;
                if (this.finalFrameSent) {
                    stopFlowControl();
                    return;
                }
                return;
            }
        }
        resetOutputStream();
        getOutputStream().write(this.earlyData);
        this.earlyDataSent = true;
        if (this.earlyDataIsFinalInStream) {
            getOutputStream().close();
        }
    }

    @Override // tech.kwik.core.stream.QuicStreamImpl
    protected StreamOutputStream createStreamOutputStream(Integer num, FlowControl flowControl) {
        return new EarlyDataStreamOutputStreamImpl(num, flowControl);
    }

    protected class EarlyDataStreamOutputStreamImpl extends StreamOutputStreamImpl {
        protected EarlyDataStreamOutputStreamImpl(Integer num, FlowControl flowControl) {
            super(EarlyDataStream.this, num, flowControl, EarlyDataStream.this.log);
        }

        @Override // tech.kwik.core.stream.StreamOutputStreamImpl
        protected EncryptionLevel getEncryptionLevel() {
            return EarlyDataStream.this.writingEarlyData ? EncryptionLevel.ZeroRTT : EncryptionLevel.App;
        }

        @Override // tech.kwik.core.stream.StreamOutputStreamImpl
        protected void finalFrameSent() {
            EarlyDataStream.this.finalFrameSent = true;
            if (EarlyDataStream.this.earlyDataSent) {
                stopFlowControl();
            }
        }
    }
}
