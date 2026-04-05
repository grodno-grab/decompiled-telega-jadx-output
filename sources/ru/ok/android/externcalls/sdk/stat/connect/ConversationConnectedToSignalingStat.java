package ru.ok.android.externcalls.sdk.stat.connect;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.analytics.events.EventItemValueKt;
import ru.ok.android.externcalls.sdk.stat.internal.SingleShotStat;
import ru.ok.android.webrtc.stat.call.methods.eventual.CallEventualStatSender;
import ru.ok.android.webrtc.utils.time.TimeProvider;

/* JADX INFO: compiled from: ConversationConnectedToSignalingStat.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class ConversationConnectedToSignalingStat extends SingleShotStat {
    private final long startTimeMs;
    private final TimeProvider timeProvider;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConversationConnectedToSignalingStat(TimeProvider timeProvider, Function0 getEventualStatSender) {
        super(getEventualStatSender);
        Intrinsics.checkNotNullParameter(timeProvider, "timeProvider");
        Intrinsics.checkNotNullParameter(getEventualStatSender, "getEventualStatSender");
        this.timeProvider = timeProvider;
        this.startTimeMs = timeProvider.getMsSinceBoot();
    }

    /* JADX INFO: renamed from: ru.ok.android.externcalls.sdk.stat.connect.ConversationConnectedToSignalingStat$onConnectedToSignaling$1, reason: invalid class name */
    /* JADX INFO: compiled from: ConversationConnectedToSignalingStat.kt */
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1 {
        AnonymousClass1(Object obj) {
            super(1, obj, ConversationConnectedToSignalingStat.class, "report", "report(Lru/ok/android/webrtc/stat/call/methods/eventual/CallEventualStatSender;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((CallEventualStatSender) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(CallEventualStatSender p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            ((ConversationConnectedToSignalingStat) this.receiver).report(p0);
        }
    }

    public final void onConnectedToSignaling() {
        reportOnce(new AnonymousClass1(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void report(CallEventualStatSender callEventualStatSender) {
        CallEventualStatSender.send$default(callEventualStatSender, "signaling_connected", EventItemValueKt.toEventItemValue(this.timeProvider.getMsSinceBoot() - this.startTimeMs), null, 4, null);
    }
}
