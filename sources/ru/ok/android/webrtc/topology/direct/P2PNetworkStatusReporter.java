package ru.ok.android.webrtc.topology.direct;

import io.reactivex.rxjava3.core.Scheduler;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.connection.BadNetworkIndicatorConfig;

/* JADX INFO: loaded from: classes5.dex */
public abstract class P2PNetworkStatusReporter {
    public static final Companion Companion = new Companion(null);

    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        public final P2PNetworkStatusReporter create(BadNetworkIndicatorConfig badNetworkIndicatorConfig, RTCLog rtcLogger, Function1 getStats, Function1 onNetworkStatus) {
            Intrinsics.checkNotNullParameter(rtcLogger, "rtcLogger");
            Intrinsics.checkNotNullParameter(getStats, "getStats");
            Intrinsics.checkNotNullParameter(onNetworkStatus, "onNetworkStatus");
            if (badNetworkIndicatorConfig == null) {
                return null;
            }
            badNetworkIndicatorConfig.getReportNetworkStatusConfig();
            return null;
        }
    }

    public static final P2PNetworkStatusReporter create(BadNetworkIndicatorConfig badNetworkIndicatorConfig, RTCLog rTCLog, Function1 function1, Function1 function12) {
        return Companion.create(badNetworkIndicatorConfig, rTCLog, function1, function12);
    }

    public abstract void start(Scheduler scheduler);

    public abstract void stop();

    public abstract void submitBitrate(double d);
}
