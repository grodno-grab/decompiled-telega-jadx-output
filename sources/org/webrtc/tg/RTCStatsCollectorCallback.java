package org.webrtc.tg;

/* JADX INFO: loaded from: classes5.dex */
public interface RTCStatsCollectorCallback {
    @CalledByNative
    void onStatsDelivered(RTCStatsReport rTCStatsReport);
}
