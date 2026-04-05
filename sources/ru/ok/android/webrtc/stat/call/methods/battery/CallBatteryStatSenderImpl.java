package ru.ok.android.webrtc.stat.call.methods.battery;

import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.analytics.CallAnalyticsSender;
import ru.ok.android.externcalls.analytics.events.EventItemValueKt;
import ru.ok.android.externcalls.analytics.events.EventItemsMap;
import ru.ok.android.externcalls.analytics.events.SdkIntervalStatEvent;
import ru.ok.android.webrtc.stat.call.methods.battery.CallBatteryRetriever;
import ru.ok.android.webrtc.stat.scheme.CallStatMetric;
import ru.ok.android.webrtc.utils.time.TimeProvider;

/* JADX INFO: loaded from: classes5.dex */
public final class CallBatteryStatSenderImpl implements CallBatteryStatSender {
    public final CallAnalyticsSender a;
    public final CallBatteryRetriever b;
    public final TimeProvider c;
    public boolean d;
    public CallBatteryRetriever.BatteryInfo e;
    public CallBatteryRetriever.BatteryInfo f;
    public CallBatteryRetriever.BatteryInfo g;
    public final CallBatteryStatSenderImpl$batteryListener$1 h;
    public EventItemsMap i;

    /* JADX WARN: Type inference failed for: r2v2, types: [ru.ok.android.webrtc.stat.call.methods.battery.CallBatteryStatSenderImpl$batteryListener$1] */
    public CallBatteryStatSenderImpl(CallAnalyticsSender analyticsSender, CallBatteryRetriever batteryHandler, TimeProvider timeProvider) {
        Intrinsics.checkNotNullParameter(analyticsSender, "analyticsSender");
        Intrinsics.checkNotNullParameter(batteryHandler, "batteryHandler");
        Intrinsics.checkNotNullParameter(timeProvider, "timeProvider");
        this.a = analyticsSender;
        this.b = batteryHandler;
        this.c = timeProvider;
        this.d = true;
        this.h = new CallBatteryRetriever.Listener() { // from class: ru.ok.android.webrtc.stat.call.methods.battery.CallBatteryStatSenderImpl$batteryListener$1
            @Override // ru.ok.android.webrtc.stat.call.methods.battery.CallBatteryRetriever.Listener
            public void onInfoUpdated(CallBatteryRetriever.BatteryInfo info) {
                Intrinsics.checkNotNullParameter(info, "info");
                if (info.isCharging()) {
                    this.a.d = false;
                }
                if (this.a.e == null) {
                    this.a.e = info;
                    return;
                }
                if (this.a.f != null) {
                    this.a.g = info;
                    return;
                }
                CallBatteryRetriever.BatteryInfo batteryInfo = this.a.e;
                if (batteryInfo == null || batteryInfo.getLevel() != info.getLevel()) {
                    this.a.f = info;
                }
            }
        };
    }

    @Override // ru.ok.android.webrtc.stat.call.methods.battery.CallBatteryStatSender
    public void onCallFinished() {
        long msSinceBoot;
        int level;
        this.b.stopListening();
        CallBatteryRetriever.BatteryInfo batteryInfo = this.e;
        if (batteryInfo != null && this.d) {
            CallBatteryRetriever.BatteryInfo batteryInfo2 = this.f;
            CallBatteryRetriever.BatteryInfo batteryInfo3 = this.g;
            if (batteryInfo2 == null || batteryInfo3 == null) {
                msSinceBoot = this.c.getMsSinceBoot() - batteryInfo.getTimestamp();
                level = 0;
            } else {
                level = batteryInfo3.getLevel() - batteryInfo2.getLevel();
                msSinceBoot = batteryInfo3.getTimestamp() - batteryInfo2.getTimestamp();
            }
            Long serverTimeMs = this.c.getServerTimeMs();
            if (serverTimeMs != null) {
                Map mapMapOf = MapsKt.mapOf(TuplesKt.to(CallStatMetric.BatteryLevelChange.getKey(), EventItemValueKt.toEventItemValue(Math.abs(level))), TuplesKt.to("stat_time_delta", EventItemValueKt.toEventItemValue(msSinceBoot)), TuplesKt.to("timestamp", EventItemValueKt.toEventItemValue(serverTimeMs.longValue())));
                EventItemsMap eventItemsMap = this.i;
                if (eventItemsMap == null) {
                    return;
                }
                this.a.send(new SdkIntervalStatEvent.Builder().addAll(new EventItemsMap(MapsKt.plus(eventItemsMap.getItems(), mapMapOf))).build());
            }
        }
    }

    @Override // ru.ok.android.webrtc.stat.call.methods.battery.CallBatteryStatSender
    public void onCallStarted() {
        this.e = this.b.startListening(this.h);
    }

    public final void onRtcStats(EventItemsMap rtcStat) {
        Intrinsics.checkNotNullParameter(rtcStat, "rtcStat");
        this.i = rtcStat;
    }
}
