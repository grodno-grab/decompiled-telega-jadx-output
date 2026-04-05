package ru.ok.android.externcalls.sdk.stat.mldownload;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.analytics.events.EventItemValue;
import ru.ok.android.externcalls.analytics.events.EventItemValueKt;
import ru.ok.android.externcalls.analytics.events.EventItemsMap;
import ru.ok.android.externcalls.sdk.stat.internal.SingleShotStat;
import ru.ok.android.webrtc.stat.call.methods.eventual.CallEventualStatSender;

/* JADX INFO: compiled from: MLDownloadStat.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class MLDownloadStat extends SingleShotStat {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MLDownloadStat(Function0 getEventualStatSender) {
        super(getEventualStatSender);
        Intrinsics.checkNotNullParameter(getEventualStatSender, "getEventualStatSender");
    }

    public final void readyToUse(final String modelId, final long j) {
        Intrinsics.checkNotNullParameter(modelId, "modelId");
        reportOnce(new Function1() { // from class: ru.ok.android.externcalls.sdk.stat.mldownload.MLDownloadStat.readyToUse.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((CallEventualStatSender) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(CallEventualStatSender statSender) {
                Intrinsics.checkNotNullParameter(statSender, "statSender");
                EventItemValue eventItemValue = EventItemValueKt.toEventItemValue(j);
                EventItemsMap eventItemsMap = new EventItemsMap();
                eventItemsMap.set("source", modelId);
                Unit unit = Unit.INSTANCE;
                statSender.send("ml_ready_to_use", eventItemValue, eventItemsMap);
            }
        });
    }

    public final void error(final String modelId, final String str) {
        Intrinsics.checkNotNullParameter(modelId, "modelId");
        reportOnce(new Function1() { // from class: ru.ok.android.externcalls.sdk.stat.mldownload.MLDownloadStat.error.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((CallEventualStatSender) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(CallEventualStatSender statSender) {
                Intrinsics.checkNotNullParameter(statSender, "statSender");
                String str2 = str;
                EventItemValue eventItemValue = str2 != null ? EventItemValueKt.toEventItemValue(str2) : null;
                EventItemsMap eventItemsMap = new EventItemsMap();
                eventItemsMap.set("source", modelId);
                Unit unit = Unit.INSTANCE;
                statSender.send("ml_error", eventItemValue, eventItemsMap);
            }
        });
    }
}
