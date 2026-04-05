package ru.ok.android.webrtc.protocol.screenshare.recv;

import okcalls.j1;
import ru.ok.android.webrtc.participant.CallParticipant;
import ru.ok.android.webrtc.protocol.RtcFormat;
import ru.ok.android.webrtc.protocol.RtcTransport;

/* JADX INFO: loaded from: classes5.dex */
public final class g implements RtcTransport.DataListener {
    public final /* synthetic */ ScreenshareReceiver a;

    public g(ScreenshareReceiver screenshareReceiver) {
        this.a = screenshareReceiver;
    }

    @Override // ru.ok.android.webrtc.protocol.RtcTransport.DataListener
    public final void onReceive(RtcTransport rtcTransport, byte[] bArr, RtcFormat rtcFormat) {
        c cVar;
        ScreenshareReceiver screenshareReceiver = this.a;
        if (screenshareReceiver.g) {
            return;
        }
        j1 j1Var = new j1(bArr);
        CallParticipant.ParticipantId participantIdQuery = screenshareReceiver.c.query(j1Var.d);
        if (participantIdQuery == null) {
            return;
        }
        c cVarA = screenshareReceiver.a(participantIdQuery);
        if (cVarA != null) {
            cVarA.b(j1Var);
        }
        if (!j1Var.isEos() || (cVar = (c) screenshareReceiver.a.get(participantIdQuery)) == null) {
            return;
        }
        cVar.e();
        screenshareReceiver.a.remove(participantIdQuery);
    }
}
