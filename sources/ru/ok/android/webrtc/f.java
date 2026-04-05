package ru.ok.android.webrtc;

import ru.ok.android.externcalls.sdk.events.end.ConversationEndReason;
import ru.ok.android.externcalls.sdk.exception.CallTerminatingException;
import ru.ok.android.externcalls.sdk.exception.Domain;
import ru.ok.android.externcalls.sdk.exception.SubDomain;

/* JADX INFO: loaded from: classes5.dex */
public final class f implements Runnable {
    public final /* synthetic */ Call a;

    public f(Call call) {
        this.a = call;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.logger.log("OKRTCCall", "💀 pc.timeout");
        Call call = this.a;
        HangupReason hangupReason = HangupReason.TIMEOUT;
        call.hangup(hangupReason);
        Call call2 = this.a;
        call2.rejectReason = hangupReason;
        call2.callEndInfoHolder.setReason(ConversationEndReason.PeerConnectionTimeout.INSTANCE);
        this.a.callFinishReason = new CallTerminatingException.Builder(Domain.NETWORK, "pc timeout").setSubDomain(SubDomain.RTC).build();
        this.a.b(CallEvents.PARTICIPANT_HANGUP, (Object) null);
    }
}
