package ru.ok.android.externcalls.sdk.stat.finish;

import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.analytics.events.EventItemValue;
import ru.ok.android.externcalls.analytics.events.EventItemValueKt;
import ru.ok.android.externcalls.analytics.events.EventItemsMap;
import ru.ok.android.externcalls.sdk.events.end.ConversationEndReason;
import ru.ok.android.externcalls.sdk.rate.RateHint;
import ru.ok.android.externcalls.sdk.stat.internal.SingleShotStat;
import ru.ok.android.webrtc.stat.call.methods.eventual.CallEventualStatSender;

/* JADX INFO: compiled from: CallFinishStat.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class CallFinishStat extends SingleShotStat {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CallFinishStat(Function0 getEventualStatSender) {
        super(getEventualStatSender);
        Intrinsics.checkNotNullParameter(getEventualStatSender, "getEventualStatSender");
    }

    public final void onCallFinished(final ConversationEndReason reason, final List rateReasons, final String str, final boolean z) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(rateReasons, "rateReasons");
        reportOnce(new Function1() { // from class: ru.ok.android.externcalls.sdk.stat.finish.CallFinishStat.onCallFinished.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((CallEventualStatSender) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(CallEventualStatSender callEventualStatSender) {
                Intrinsics.checkNotNullParameter(callEventualStatSender, "callEventualStatSender");
                CallFinishStat.this.report(callEventualStatSender, reason, rateReasons, str, z);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void report(CallEventualStatSender callEventualStatSender, ConversationEndReason conversationEndReason, List list, String str, boolean z) {
        if ((conversationEndReason instanceof ConversationEndReason.Missed) && z) {
            conversationEndReason = ConversationEndReason.CallTimeout.INSTANCE;
        }
        if (str == null) {
            str = "";
        }
        EventItemValue eventItemValue = EventItemValueKt.toEventItemValue(str);
        EventItemsMap eventItemsMap = new EventItemsMap();
        eventItemsMap.set("reason", conversationEndReason.getKey());
        List list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(((RateHint) it.next()).getReason());
        }
        eventItemsMap.set("rate_reasons", CollectionsKt.joinToString$default(CollectionsKt.sorted(arrayList), StringUtils.COMMA, null, null, 0, null, null, 62, null));
        Unit unit = Unit.INSTANCE;
        callEventualStatSender.send("call_finish", eventItemValue, eventItemsMap);
    }
}
