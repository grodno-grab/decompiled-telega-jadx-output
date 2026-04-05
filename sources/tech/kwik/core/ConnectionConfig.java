package tech.kwik.core;

/* JADX INFO: loaded from: classes5.dex */
public interface ConnectionConfig {
    long maxBidirectionalStreamBufferSize();

    long maxConnectionBufferSize();

    int maxIdleTimeout();

    int maxOpenPeerInitiatedBidirectionalStreams();

    int maxOpenPeerInitiatedUnidirectionalStreams();

    long maxTotalPeerInitiatedBidirectionalStreams();

    long maxTotalPeerInitiatedUnidirectionalStreams();

    long maxUnidirectionalStreamBufferSize();

    boolean useStrictSmallestAllowedMaximumDatagramSize();
}
