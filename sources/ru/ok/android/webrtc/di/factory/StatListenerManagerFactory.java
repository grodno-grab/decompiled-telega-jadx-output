package ru.ok.android.webrtc.di.factory;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.stat.listener.StatListenerManager;
import ru.ok.android.webrtc.stat.listener.mapper.WebRTCToInternalStatsMapper;
import ru.ok.android.webrtc.utils.time.TimeProvider;

/* JADX INFO: loaded from: classes5.dex */
public final class StatListenerManagerFactory {
    public final WebRTCToInternalStatsMapper a;
    public final RTCLog b;
    public final TimeProvider c;

    public StatListenerManagerFactory(WebRTCToInternalStatsMapper statsMapper, RTCLog logger, TimeProvider timeProvider) {
        Intrinsics.checkNotNullParameter(statsMapper, "statsMapper");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(timeProvider, "timeProvider");
        this.a = statsMapper;
        this.b = logger;
        this.c = timeProvider;
    }

    public final StatListenerManager createStatListenerManager(Function1 getDeprecatedStats, Function1 getStats, StatListenerManager.ExtendedStatsObserver extendedStatsObserver) {
        Intrinsics.checkNotNullParameter(getDeprecatedStats, "getDeprecatedStats");
        Intrinsics.checkNotNullParameter(getStats, "getStats");
        Intrinsics.checkNotNullParameter(extendedStatsObserver, "extendedStatsObserver");
        return new StatListenerManager(this.b, this.a, getDeprecatedStats, getStats, extendedStatsObserver, this.c);
    }
}
