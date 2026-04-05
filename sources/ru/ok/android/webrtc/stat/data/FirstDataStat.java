package ru.ok.android.webrtc.stat.data;

import ru.ok.android.webrtc.topology.StatsCallback;

/* JADX INFO: loaded from: classes5.dex */
public interface FirstDataStat {
    boolean isReported();

    default void onAnyOtherAccept() {
    }

    void onFirstData(StatsCallback.Stats stats);

    default void onMeAccepted() {
    }

    default void onSignalingConnected() {
    }
}
