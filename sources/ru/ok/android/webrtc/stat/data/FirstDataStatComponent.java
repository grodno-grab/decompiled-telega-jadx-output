package ru.ok.android.webrtc.stat.data;

import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.analytics.events.EventItemValueKt;
import ru.ok.android.externcalls.analytics.events.EventItemsMap;
import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.stat.call.methods.eventual.CallEventualStatSender;
import ru.ok.android.webrtc.stat.scheme.FirstMediaCallType;
import ru.ok.android.webrtc.topology.StatsCallback;
import ru.ok.android.webrtc.utils.time.TimeProvider;

/* JADX INFO: loaded from: classes5.dex */
public abstract class FirstDataStatComponent implements FirstDataStat {
    public final TimeProvider a;
    public final CallEventualStatSender b;
    public final RTCLog c;
    public boolean d;
    public FirstMediaCallType e;
    public final String f;
    public Long g;

    public FirstDataStatComponent(TimeProvider timeProvider, CallEventualStatSender eventualStatSender, RTCLog logger) {
        Intrinsics.checkNotNullParameter(timeProvider, "timeProvider");
        Intrinsics.checkNotNullParameter(eventualStatSender, "eventualStatSender");
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.a = timeProvider;
        this.b = eventualStatSender;
        this.c = logger;
        this.e = FirstMediaCallType.NONE;
        this.f = "firstDataStat";
    }

    public FirstMediaCallType getCallType() {
        return this.e;
    }

    public abstract String getLogTag();

    @Override // ru.ok.android.webrtc.stat.data.FirstDataStat
    public boolean isReported() {
        return this.d;
    }

    @Override // ru.ok.android.webrtc.stat.data.FirstDataStat
    public void onFirstData(StatsCallback.Stats stats) {
        Intrinsics.checkNotNullParameter(stats, "stats");
        if (isReported()) {
            return;
        }
        Long l = this.g;
        if (l == null) {
            this.c.log(getLogTag(), "Data is received but accept event wasn't triggered");
            return;
        }
        this.b.send("first_media_received", EventItemValueKt.toEventItemValue(this.a.getMsSinceBoot() - l.longValue()), new EventItemsMap(MapsKt.mapOf(TuplesKt.to("call_type", EventItemValueKt.toEventItemValue(getCallType().getKey())))));
        setReported(true);
    }

    public void setCallType(FirstMediaCallType firstMediaCallType) {
        Intrinsics.checkNotNullParameter(firstMediaCallType, "<set-?>");
        this.e = firstMediaCallType;
    }

    public void setReported(boolean z) {
        this.d = z;
    }

    public final void trackStart() {
        this.g = Long.valueOf(this.a.getMsSinceBoot());
    }
}
