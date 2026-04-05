package ru.ok.android.externcalls.sdk.stat.p2prelay;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.analytics.events.EventItemValueKt;
import ru.ok.android.webrtc.stat.call.methods.eventual.CallEventualStatSender;

/* JADX INFO: compiled from: P2PRelayRequestedStat.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class P2PRelayRequestedStat {
    private final Function0 getEventualStatSender;

    public P2PRelayRequestedStat(Function0 getEventualStatSender) {
        Intrinsics.checkNotNullParameter(getEventualStatSender, "getEventualStatSender");
        this.getEventualStatSender = getEventualStatSender;
    }

    public final void onP2PRelayRequested(P2PRelayRequestReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        CallEventualStatSender callEventualStatSender = (CallEventualStatSender) this.getEventualStatSender.invoke();
        if (callEventualStatSender != null) {
            CallEventualStatSender.send$default(callEventualStatSender, "client_requested_p2p_relay", EventItemValueKt.toEventItemValue(reason.asStatString()), null, 4, null);
        }
    }
}
