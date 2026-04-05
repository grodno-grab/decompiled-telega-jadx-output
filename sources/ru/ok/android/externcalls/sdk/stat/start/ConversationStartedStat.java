package ru.ok.android.externcalls.sdk.stat.start;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;
import ru.ok.android.externcalls.analytics.events.EventItemValue;
import ru.ok.android.externcalls.analytics.events.EventItemValueKt;
import ru.ok.android.externcalls.analytics.events.EventItemsMap;
import ru.ok.android.externcalls.sdk.Conversation;
import ru.ok.android.externcalls.sdk.stat.internal.SingleShotStat;
import ru.ok.android.externcalls.sdk.stat.internal.StatExtensionsKt;
import ru.ok.android.webrtc.stat.call.methods.eventual.CallEventualStatSender;
import ru.ok.android.webrtc.utils.time.TimeProvider;

/* JADX INFO: compiled from: ConversationStartedStat.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class ConversationStartedStat extends SingleShotStat {
    private static final Companion Companion = new Companion(null);
    private final Conversation.CallType callType;
    private final long startTimeMs;
    private final TimeProvider timeProvider;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConversationStartedStat(Conversation.CallType callType, TimeProvider timeProvider, Function0 getEventualStatSender) {
        super(getEventualStatSender);
        Intrinsics.checkNotNullParameter(callType, "callType");
        Intrinsics.checkNotNullParameter(timeProvider, "timeProvider");
        Intrinsics.checkNotNullParameter(getEventualStatSender, "getEventualStatSender");
        this.callType = callType;
        this.timeProvider = timeProvider;
        this.startTimeMs = timeProvider.getMsSinceBoot();
    }

    /* JADX INFO: renamed from: ru.ok.android.externcalls.sdk.stat.start.ConversationStartedStat$onConversationStarted$1, reason: invalid class name */
    /* JADX INFO: compiled from: ConversationStartedStat.kt */
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1 {
        AnonymousClass1(Object obj) {
            super(1, obj, ConversationStartedStat.class, "report", "report(Lru/ok/android/webrtc/stat/call/methods/eventual/CallEventualStatSender;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((CallEventualStatSender) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(CallEventualStatSender p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            ((ConversationStartedStat) this.receiver).report(p0);
        }
    }

    public final void onConversationStarted() {
        reportOnce(new AnonymousClass1(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void report(CallEventualStatSender callEventualStatSender) {
        EventItemValue eventItemValue = EventItemValueKt.toEventItemValue(this.timeProvider.getMsSinceBoot() - this.startTimeMs);
        EventItemsMap eventItemsMap = new EventItemsMap();
        List listListOf = CollectionsKt.listOf((Object[]) new String[]{StatExtensionsKt.asString$default(this.callType, false, 1, null), getWarmupStatusString()});
        ArrayList arrayList = new ArrayList();
        for (Object obj : listListOf) {
            if (!StringsKt.isBlank((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(EventItemValue.StringValue.m18373boximpl(EventItemValue.StringValue.m18374constructorimpl((String) it.next())));
        }
        if (!arrayList2.isEmpty()) {
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                jSONArray.put(it2.next());
            }
            Unit unit = Unit.INSTANCE;
            eventItemsMap.set("string_value", jSONObject.put("labels", jSONArray).toString());
        }
        Unit unit2 = Unit.INSTANCE;
        callEventualStatSender.send("call_start", eventItemValue, eventItemsMap);
    }

    private final String getWarmupStatusString() {
        return "warmup_start";
    }

    /* JADX INFO: compiled from: ConversationStartedStat.kt */
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
