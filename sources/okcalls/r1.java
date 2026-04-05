package okcalls;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import org.webrtc.IceCandidate;
import ru.ok.android.webrtc.PeerConnectionClient;
import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.participant.CallParticipant;

/* JADX INFO: loaded from: classes4.dex */
public final class r1 {
    public final HashMap a = new HashMap();
    public final RTCLog b;
    public boolean c;

    public r1(RTCLog rTCLog) {
        this.b = rTCLog;
    }

    public final void a(CallParticipant callParticipant, PeerConnectionClient peerConnectionClient) {
        this.b.log("IceCandidatesHandler", "handle, participant=" + callParticipant + ", client=" + peerConnectionClient);
        if (!this.c || !callParticipant.isCallAccepted() || peerConnectionClient == null || !peerConnectionClient.isReadyForIceCandidates()) {
            this.b.log("IceCandidatesHandler", "Cant apply ice candidates, isIceApplyPermitted=" + this.c + ", " + callParticipant + ", client=" + peerConnectionClient);
            return;
        }
        this.b.log("IceCandidatesHandler", peerConnectionClient + " is iceable for " + callParticipant);
        Map map = (Map) this.a.get(callParticipant);
        if (map != null) {
            if (CallParticipant.isPeerEquals(callParticipant.getAcceptedCallPeer(), CallParticipant.FAKE_PEER)) {
                this.b.log("IceCandidatesHandler", "push all ice candidates to " + peerConnectionClient);
                for (Map.Entry entry : map.entrySet()) {
                    Iterator it = ((List) ((Pair) entry.getValue()).getFirst()).iterator();
                    while (it.hasNext()) {
                        peerConnectionClient.addRemoteIceCandidate((IceCandidate) it.next());
                    }
                    if (!((List) ((Pair) entry.getValue()).getSecond()).isEmpty()) {
                        peerConnectionClient.removeRemoteIceCandidates((IceCandidate[]) ((List) ((Pair) entry.getValue()).getSecond()).toArray(new IceCandidate[((List) ((Pair) entry.getValue()).getSecond()).size()]));
                    }
                }
            } else {
                Pair pair = (Pair) map.get(callParticipant.getAcceptedCallPeer());
                if (pair != null) {
                    Iterator it2 = ((List) pair.getFirst()).iterator();
                    while (it2.hasNext()) {
                        peerConnectionClient.addRemoteIceCandidate((IceCandidate) it2.next());
                    }
                    if (!((List) pair.getSecond()).isEmpty()) {
                        peerConnectionClient.removeRemoteIceCandidates((IceCandidate[]) ((List) pair.getSecond()).toArray(new IceCandidate[((List) pair.getSecond()).size()]));
                    }
                }
            }
            map.clear();
        }
    }
}
