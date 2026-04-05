package ru.ok.android.externcalls.sdk.stat.api;

import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.analytics.events.EventItemValueKt;
import ru.ok.android.externcalls.analytics.events.EventItemsMap;
import ru.ok.android.webrtc.stat.call.methods.eventual.CallEventualStatSender;

/* JADX INFO: compiled from: ApiStats.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class ApiStats {
    private final Function0 getEventualStatSender;

    public ApiStats(Function0 getEventualStatSender) {
        Intrinsics.checkNotNullParameter(getEventualStatSender, "getEventualStatSender");
        this.getEventualStatSender = getEventualStatSender;
    }

    public final void reportExecutionTime(String methodName, long j) {
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        CallEventualStatSender callEventualStatSender = (CallEventualStatSender) this.getEventualStatSender.invoke();
        if (callEventualStatSender != null) {
            callEventualStatSender.send("api_call", EventItemValueKt.toEventItemValue(j), new EventItemsMap(MapsKt.mapOf(TuplesKt.to("api_method", EventItemValueKt.toEventItemValue(methodName)))));
        }
    }
}
