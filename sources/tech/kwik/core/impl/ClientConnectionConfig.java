package tech.kwik.core.impl;

import tech.kwik.core.ConnectionConfig;

/* JADX INFO: loaded from: classes5.dex */
public class ClientConnectionConfig implements ConnectionConfig {
    private int activeConnectionIdLimit;
    private boolean enforceMaxUdpPayloadSize;
    private long maxBidirectionalStreamBufferSize;
    private long maxConnectionBufferSize;
    private int maxIdleTimeout;
    private int maxOpenBidirectionalStreams;
    private int maxOpenUnidirectionalStreams;
    private int maxUdpPayloadSize;
    private long maxUnidirectionalStreamBufferSize;
    private boolean useStrictSmallestAllowedMaximumDatagramSize;

    @Override // tech.kwik.core.ConnectionConfig
    public long maxTotalPeerInitiatedBidirectionalStreams() {
        return Long.MAX_VALUE;
    }

    @Override // tech.kwik.core.ConnectionConfig
    public long maxTotalPeerInitiatedUnidirectionalStreams() {
        return Long.MAX_VALUE;
    }

    @Override // tech.kwik.core.ConnectionConfig
    public int maxIdleTimeout() {
        return this.maxIdleTimeout;
    }

    void setMaxIdleTimeout(int i) {
        this.maxIdleTimeout = i;
    }

    @Override // tech.kwik.core.ConnectionConfig
    public int maxOpenPeerInitiatedUnidirectionalStreams() {
        return this.maxOpenUnidirectionalStreams;
    }

    void setMaxOpenPeerInitiatedUnidirectionalStreams(int i) {
        this.maxOpenUnidirectionalStreams = i;
    }

    @Override // tech.kwik.core.ConnectionConfig
    public int maxOpenPeerInitiatedBidirectionalStreams() {
        return this.maxOpenBidirectionalStreams;
    }

    void setMaxOpenPeerInitiatedBidirectionalStreams(int i) {
        this.maxOpenBidirectionalStreams = i;
    }

    @Override // tech.kwik.core.ConnectionConfig
    public long maxConnectionBufferSize() {
        return this.maxConnectionBufferSize;
    }

    void setMaxConnectionBufferSize(long j) {
        this.maxConnectionBufferSize = j;
    }

    @Override // tech.kwik.core.ConnectionConfig
    public long maxUnidirectionalStreamBufferSize() {
        return this.maxUnidirectionalStreamBufferSize;
    }

    void setMaxUnidirectionalStreamBufferSize(long j) {
        this.maxUnidirectionalStreamBufferSize = j;
    }

    @Override // tech.kwik.core.ConnectionConfig
    public long maxBidirectionalStreamBufferSize() {
        return this.maxBidirectionalStreamBufferSize;
    }

    void setMaxBidirectionalStreamBufferSize(long j) {
        this.maxBidirectionalStreamBufferSize = j;
    }

    public int getActiveConnectionIdLimit() {
        return this.activeConnectionIdLimit;
    }

    public void setActiveConnectionIdLimit(int i) {
        this.activeConnectionIdLimit = i;
    }

    public int getMaxUdpPayloadSize() {
        return this.maxUdpPayloadSize;
    }

    public void setMaxUdpPayloadSize(int i) {
        this.maxUdpPayloadSize = i;
    }

    @Override // tech.kwik.core.ConnectionConfig
    public boolean useStrictSmallestAllowedMaximumDatagramSize() {
        return this.useStrictSmallestAllowedMaximumDatagramSize;
    }

    public boolean getEnforceMaxUdpPayloadSize() {
        return this.enforceMaxUdpPayloadSize;
    }
}
