package ru.ok.android.webrtc.topology.server.layout;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.layout.CallDisplayLayoutItem;
import ru.ok.android.webrtc.layout.VideoDisplayLayout;
import ru.ok.android.webrtc.layout.internal.ServerDisplayLayout;
import ru.ok.android.webrtc.layout.internal.ServerDisplayLayoutItem;
import ru.ok.android.webrtc.participant.CallParticipant;
import ru.ok.android.webrtc.protocol.RtcCommand;
import ru.ok.android.webrtc.protocol.RtcCommandOnErrorListener;
import ru.ok.android.webrtc.protocol.RtcCommandOnSuccessListener;
import ru.ok.android.webrtc.protocol.RtcResponse;
import ru.ok.android.webrtc.protocol.commands.UpdateDisplayLayoutV2Command;
import ru.ok.android.webrtc.protocol.commands.UpdateDisplayLayoutV2Response;
import ru.ok.android.webrtc.topology.server.PeerConnectionWrapper;
import ru.ok.android.webrtc.videotracks.CallVideoTrackParticipantKey;
import ru.ok.android.webrtc.videotracks.VideoTrackType;

/* JADX INFO: loaded from: classes5.dex */
public final class DiffDisplayLayouts implements DisplayLayouts {
    public static final ServerDisplayLayout f;
    public final RTCLog a;
    public final PeerConnectionWrapper b;
    public List c = Collections.EMPTY_LIST;
    public Map d = Collections.EMPTY_MAP;
    public boolean e = false;

    static {
        ServerDisplayLayout serverDisplayLayout = new ServerDisplayLayout();
        f = serverDisplayLayout;
        serverDisplayLayout.setStopStream(true);
    }

    public DiffDisplayLayouts(RTCLog rTCLog, PeerConnectionWrapper peerConnectionWrapper) {
        this.a = rTCLog;
        this.b = peerConnectionWrapper;
    }

    public final void a(List list) {
        List<CallDisplayLayoutItem> list2 = this.e ? Collections.EMPTY_LIST : this.c;
        HashMap map = new HashMap();
        for (CallDisplayLayoutItem callDisplayLayoutItem : list2) {
            map.put(callDisplayLayoutItem.getVideoTrackParticipantKey(), callDisplayLayoutItem);
        }
        HashMap map2 = new HashMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            CallDisplayLayoutItem callDisplayLayoutItem2 = (CallDisplayLayoutItem) it.next();
            map2.put(callDisplayLayoutItem2.getVideoTrackParticipantKey(), callDisplayLayoutItem2);
        }
        ArrayList arrayList = new ArrayList();
        for (CallVideoTrackParticipantKey callVideoTrackParticipantKey : map2.keySet()) {
            CallDisplayLayoutItem callDisplayLayoutItem3 = (CallDisplayLayoutItem) map.get(callVideoTrackParticipantKey);
            CallDisplayLayoutItem callDisplayLayoutItem4 = (CallDisplayLayoutItem) map2.get(callVideoTrackParticipantKey);
            if (callDisplayLayoutItem4 != null && (callDisplayLayoutItem3 == null || !callDisplayLayoutItem3.getLayout().equals(callDisplayLayoutItem4.getLayout()))) {
                CallVideoTrackParticipantKey videoTrackParticipantKey = callDisplayLayoutItem4.getVideoTrackParticipantKey();
                VideoDisplayLayout layout = callDisplayLayoutItem4.getLayout();
                ServerDisplayLayout serverDisplayLayout = new ServerDisplayLayout();
                serverDisplayLayout.setFit(layout.getFit() == VideoDisplayLayout.Fit.COVER ? ServerDisplayLayout.Fit.COVER : ServerDisplayLayout.Fit.CONTAIN);
                serverDisplayLayout.setWidth(layout.getWidth());
                serverDisplayLayout.setHeight(layout.getHeight());
                serverDisplayLayout.setStopStream(false);
                arrayList.add(new ServerDisplayLayoutItem(videoTrackParticipantKey, serverDisplayLayout));
            }
        }
        for (CallVideoTrackParticipantKey callVideoTrackParticipantKey2 : map.keySet()) {
            CallDisplayLayoutItem callDisplayLayoutItem5 = (CallDisplayLayoutItem) map.get(callVideoTrackParticipantKey2);
            if (callDisplayLayoutItem5 != null && !map2.containsKey(callVideoTrackParticipantKey2)) {
                arrayList.add(new ServerDisplayLayoutItem(callDisplayLayoutItem5.getVideoTrackParticipantKey(), f));
            }
        }
        a(arrayList, this.e);
        this.c = list;
        HashMap map3 = new HashMap();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            CallDisplayLayoutItem callDisplayLayoutItem6 = (CallDisplayLayoutItem) it2.next();
            CallParticipant.ParticipantId participantId = callDisplayLayoutItem6.getVideoTrackParticipantKey().getParticipantId();
            Set hashSet = (Set) map3.get(participantId);
            if (hashSet == null) {
                hashSet = new HashSet();
                map3.put(participantId, hashSet);
            }
            hashSet.add(callDisplayLayoutItem6.getVideoTrackParticipantKey());
        }
        this.d = map3;
        this.e = false;
    }

    public final /* synthetic */ void b(UpdateDisplayLayoutV2Command updateDisplayLayoutV2Command, UpdateDisplayLayoutV2Response updateDisplayLayoutV2Response) {
        this.a.log("DisplayLayouts", "Stop stream on participant removed response: " + updateDisplayLayoutV2Response);
    }

    @Override // ru.ok.android.webrtc.topology.server.layout.DisplayLayouts
    public List getLatestDisplayLayouts() {
        return this.c;
    }

    @Override // ru.ok.android.webrtc.topology.server.layout.DisplayLayouts
    public void removeDisplayLayoutsForParticipant(CallParticipant.ParticipantId participantId) {
        a(participantId);
    }

    @Override // ru.ok.android.webrtc.topology.server.layout.DisplayLayouts
    public void resendLatestDisplayLayouts() {
        this.e = true;
        a(this.c);
    }

    @Override // ru.ok.android.webrtc.topology.server.layout.DisplayLayouts
    public void updateDisplayLayouts(List list) {
        a(list);
    }

    public final /* synthetic */ void b(UpdateDisplayLayoutV2Command updateDisplayLayoutV2Command, Throwable th) {
        this.a.log("DisplayLayouts", "Stop stream on participant removed error: " + th.getMessage());
    }

    public final void a(ArrayList arrayList, boolean z) {
        if (arrayList.isEmpty()) {
            return;
        }
        this.b.getCommandExecutor().execute(new UpdateDisplayLayoutV2Command(arrayList, z), new RtcCommandOnSuccessListener() { // from class: ru.ok.android.webrtc.topology.server.layout.DiffDisplayLayouts$$ExternalSyntheticLambda0
            @Override // ru.ok.android.webrtc.protocol.RtcCommandOnSuccessListener
            public final void onRtcCommandSuccess(RtcCommand rtcCommand, RtcResponse rtcResponse) {
                this.f$0.a((UpdateDisplayLayoutV2Command) rtcCommand, (UpdateDisplayLayoutV2Response) rtcResponse);
            }
        }, new RtcCommandOnErrorListener() { // from class: ru.ok.android.webrtc.topology.server.layout.DiffDisplayLayouts$$ExternalSyntheticLambda1
            @Override // ru.ok.android.webrtc.protocol.RtcCommandOnErrorListener
            public final void onRtcCommandError(RtcCommand rtcCommand, Throwable th) {
                this.f$0.a((UpdateDisplayLayoutV2Command) rtcCommand, th);
            }
        });
    }

    public final void a(UpdateDisplayLayoutV2Command updateDisplayLayoutV2Command, UpdateDisplayLayoutV2Response updateDisplayLayoutV2Response) {
        if (updateDisplayLayoutV2Response.participantsToErrorMap.isEmpty()) {
            return;
        }
        this.a.log("DisplayLayouts", "Resend next time after response with errors");
        this.e = true;
    }

    public final void a(UpdateDisplayLayoutV2Command updateDisplayLayoutV2Command, Throwable th) {
        this.a.log("DisplayLayouts", "Resend next time after error");
        this.e = true;
    }

    public final void a(CallParticipant.ParticipantId participantId) {
        Set hashSet = (Set) this.d.get(participantId);
        if (hashSet == null) {
            hashSet = new HashSet();
        }
        hashSet.add(new CallVideoTrackParticipantKey.Builder().setParticipantId(participantId).setType(VideoTrackType.VIDEO).build());
        hashSet.add(new CallVideoTrackParticipantKey.Builder().setParticipantId(participantId).setType(VideoTrackType.SCREEN_CAPTURE).build());
        ServerDisplayLayout serverDisplayLayout = new ServerDisplayLayout();
        serverDisplayLayout.setStopStream(true);
        ArrayList arrayList = new ArrayList();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            arrayList.add(new ServerDisplayLayoutItem((CallVideoTrackParticipantKey) it.next(), serverDisplayLayout));
        }
        this.b.getCommandExecutor().execute(new UpdateDisplayLayoutV2Command(arrayList, false), new RtcCommandOnSuccessListener() { // from class: ru.ok.android.webrtc.topology.server.layout.DiffDisplayLayouts$$ExternalSyntheticLambda2
            @Override // ru.ok.android.webrtc.protocol.RtcCommandOnSuccessListener
            public final void onRtcCommandSuccess(RtcCommand rtcCommand, RtcResponse rtcResponse) {
                this.f$0.b((UpdateDisplayLayoutV2Command) rtcCommand, (UpdateDisplayLayoutV2Response) rtcResponse);
            }
        }, new RtcCommandOnErrorListener() { // from class: ru.ok.android.webrtc.topology.server.layout.DiffDisplayLayouts$$ExternalSyntheticLambda3
            @Override // ru.ok.android.webrtc.protocol.RtcCommandOnErrorListener
            public final void onRtcCommandError(RtcCommand rtcCommand, Throwable th) {
                this.f$0.b((UpdateDisplayLayoutV2Command) rtcCommand, th);
            }
        });
    }
}
