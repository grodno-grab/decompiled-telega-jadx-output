package tech.kwik.core.stream;

import tech.kwik.core.ConnectionConfig;

/* JADX INFO: loaded from: classes5.dex */
public class ConnectionConfigImpl implements ConnectionConfig {
    private final long maxBidirectionalStreamBufferSize;
    private final long maxConnectionBufferSize;
    private final int maxIdleTimeout;
    private final int maxOpenBidirectionalStreams;
    private final int maxOpenUnidirectionalStreams;
    private final long maxTotalBidirectionalStreams;
    private final long maxTotalUnidirectionalStreams;
    private final long maxUnidirectionalStreamBufferSize;

    @Override // tech.kwik.core.ConnectionConfig
    public boolean useStrictSmallestAllowedMaximumDatagramSize() {
        return false;
    }

    public static ConnectionConfig cloneWithMaxBidirectionalStreamReceiveBufferSize(ConnectionConfig connectionConfig, long j) {
        return new ConnectionConfigImpl(connectionConfig.maxIdleTimeout(), connectionConfig.maxOpenPeerInitiatedUnidirectionalStreams(), connectionConfig.maxTotalPeerInitiatedUnidirectionalStreams(), connectionConfig.maxOpenPeerInitiatedBidirectionalStreams(), connectionConfig.maxTotalPeerInitiatedBidirectionalStreams(), connectionConfig.maxConnectionBufferSize(), connectionConfig.maxUnidirectionalStreamBufferSize(), j);
    }

    private ConnectionConfigImpl(int i, int i2, long j, int i3, long j2, long j3, long j4, long j5) {
        this.maxIdleTimeout = i;
        this.maxOpenUnidirectionalStreams = i2;
        this.maxTotalUnidirectionalStreams = j;
        this.maxOpenBidirectionalStreams = i3;
        this.maxTotalBidirectionalStreams = j2;
        this.maxConnectionBufferSize = j3;
        this.maxUnidirectionalStreamBufferSize = j4;
        this.maxBidirectionalStreamBufferSize = j5;
    }

    @Override // tech.kwik.core.ConnectionConfig
    public int maxIdleTimeout() {
        return this.maxIdleTimeout;
    }

    @Override // tech.kwik.core.ConnectionConfig
    public int maxOpenPeerInitiatedUnidirectionalStreams() {
        return this.maxOpenUnidirectionalStreams;
    }

    @Override // tech.kwik.core.ConnectionConfig
    public long maxTotalPeerInitiatedUnidirectionalStreams() {
        return this.maxTotalUnidirectionalStreams;
    }

    @Override // tech.kwik.core.ConnectionConfig
    public int maxOpenPeerInitiatedBidirectionalStreams() {
        return this.maxOpenBidirectionalStreams;
    }

    @Override // tech.kwik.core.ConnectionConfig
    public long maxTotalPeerInitiatedBidirectionalStreams() {
        return this.maxTotalBidirectionalStreams;
    }

    @Override // tech.kwik.core.ConnectionConfig
    public long maxConnectionBufferSize() {
        return this.maxConnectionBufferSize;
    }

    @Override // tech.kwik.core.ConnectionConfig
    public long maxUnidirectionalStreamBufferSize() {
        return this.maxUnidirectionalStreamBufferSize;
    }

    @Override // tech.kwik.core.ConnectionConfig
    public long maxBidirectionalStreamBufferSize() {
        return this.maxBidirectionalStreamBufferSize;
    }
}
