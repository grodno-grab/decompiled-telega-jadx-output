package ru.ok.android.externcalls.sdk.net.internal.monitor;

import io.reactivex.rxjava3.core.Observable;
import ru.ok.android.webrtc.listeners.CallRtcStatsListener;

/* JADX INFO: compiled from: StatMonitor.kt */
/* JADX INFO: loaded from: classes5.dex */
public interface StatMonitor extends CallRtcStatsListener {
    Observable observeStat();
}
