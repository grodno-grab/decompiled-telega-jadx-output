package ru.ok.android.externcalls.sdk.stat.init;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.analytics.events.EventItemValue;
import ru.ok.android.externcalls.analytics.events.EventItemValueKt;
import ru.ok.android.externcalls.analytics.events.EventItemsMap;
import ru.ok.android.externcalls.sdk.Conversation;
import ru.ok.android.externcalls.sdk.stat.internal.SingleShotStat;
import ru.ok.android.externcalls.sdk.stat.internal.StatExtensionsKt;
import ru.ok.android.webrtc.stat.call.methods.eventual.CallEventualStatSender;

/* JADX INFO: compiled from: CallInitStat.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class CallInitStat extends SingleShotStat {
    private final Conversation.CallType callType;
    private final boolean isAnon;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CallInitStat(Conversation.CallType callType, boolean z, Function0 getEventualStatSender) {
        super(getEventualStatSender);
        Intrinsics.checkNotNullParameter(callType, "callType");
        Intrinsics.checkNotNullParameter(getEventualStatSender, "getEventualStatSender");
        this.callType = callType;
        this.isAnon = z;
    }

    /* JADX INFO: renamed from: ru.ok.android.externcalls.sdk.stat.init.CallInitStat$onCallInitialized$1, reason: invalid class name */
    /* JADX INFO: compiled from: CallInitStat.kt */
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1 {
        AnonymousClass1(Object obj) {
            super(1, obj, CallInitStat.class, "report", "report(Lru/ok/android/webrtc/stat/call/methods/eventual/CallEventualStatSender;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((CallEventualStatSender) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(CallEventualStatSender p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            ((CallInitStat) this.receiver).report(p0);
        }
    }

    public final void onCallInitialized() {
        reportOnce(new AnonymousClass1(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void report(CallEventualStatSender callEventualStatSender) {
        EventItemValue eventItemValue = EventItemValueKt.toEventItemValue("");
        EventItemsMap eventItemsMap = new EventItemsMap();
        eventItemsMap.set("source", StatExtensionsKt.asString(this.callType, this.isAnon));
        Unit unit = Unit.INSTANCE;
        callEventualStatSender.send("call_init", eventItemValue, eventItemsMap);
    }
}
