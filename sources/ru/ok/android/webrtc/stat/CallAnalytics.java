package ru.ok.android.webrtc.stat;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.analytics.CallAnalyticsSender;
import ru.ok.android.webrtc.RTCStatistics;

/* JADX INFO: loaded from: classes5.dex */
public final class CallAnalytics {
    public final RTCStatistics a;
    public final CallAnalyticsSender b;
    public boolean c;
    public boolean d;

    public CallAnalytics(RTCStatistics stat, CallAnalyticsSender analyticsSender) {
        Intrinsics.checkNotNullParameter(stat, "stat");
        Intrinsics.checkNotNullParameter(analyticsSender, "analyticsSender");
        this.a = stat;
        this.b = analyticsSender;
        analyticsSender.setIdle(this.d);
    }

    public final CallAnalyticsSender getAnalyticsSender() {
        return this.b;
    }

    public final RTCStatistics getStat() {
        return this.a;
    }

    public final boolean isIdle$webrtc_android_sdk_release() {
        return this.d;
    }

    public final void release() {
        this.c = true;
        this.b.setIdle(true);
    }

    public final void setIdle(boolean z) {
        if (this.d == z) {
            return;
        }
        this.d = z;
        this.b.setIdle(this.c || z);
    }
}
