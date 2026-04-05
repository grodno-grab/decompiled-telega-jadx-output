package org.webrtc;

/* JADX INFO: loaded from: classes5.dex */
public interface StatsObserver {
    @CalledByNative
    void onComplete(StatsReport[] statsReportArr);
}
