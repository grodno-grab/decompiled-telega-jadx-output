package ru.ok.android.webrtc.videotracks;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.webrtc.MediaStream;
import org.webrtc.PeerConnection;
import org.webrtc.RtpReceiver;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;
import org.webrtc.VideoTrack;
import ru.ok.android.webrtc.CallParams;
import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.participant.CallParticipant;
import ru.ok.android.webrtc.protocol.mappings.MappingProcessor;
import ru.ok.android.webrtc.utils.Consumer;
import ru.ok.android.webrtc.utils.VideoRendererProxy;
import ru.ok.android.webrtc.videotracks.CallVideoTrackParticipantKey;
import ru.ok.android.webrtc.videotracks.RemoteVideoTracks;

/* JADX INFO: loaded from: classes5.dex */
public final class DefaultRemoteVideoTracks extends RemoteVideoTracks {
    public static final VideoTrackType[] j = {VideoTrackType.VIDEO, VideoTrackType.SCREEN_CAPTURE};
    public final ConcurrentHashMap f;
    public final HashMap g;
    public final ConcurrentHashMap h;
    public final ConcurrentHashMap i;

    public DefaultRemoteVideoTracks(RemoteVideoTracks.Executor executor, RTCLog rTCLog, RemoteVideoTracks.Listener listener, MappingProcessor mappingProcessor, CallParams callParams) {
        super(executor, rTCLog, listener, mappingProcessor, callParams);
        this.f = new ConcurrentHashMap();
        this.g = new HashMap();
        this.h = new ConcurrentHashMap();
        this.i = new ConcurrentHashMap();
    }

    public final /* synthetic */ void a(String str, CallVideoTrackParticipantKey callVideoTrackParticipantKey, List list, PeerConnection peerConnection) {
        a(str, callVideoTrackParticipantKey, list);
    }

    @Override // ru.ok.android.webrtc.videotracks.RemoteVideoTracks
    public void clearRemoteVideoRenderers() {
        this.a.executeWithPeerConnection("DefaultRemoteVideoTracks.clearRemoteVideoRenderers", new Consumer() { // from class: ru.ok.android.webrtc.videotracks.DefaultRemoteVideoTracks$$ExternalSyntheticLambda2
            @Override // ru.ok.android.webrtc.utils.Consumer
            public final void accept(Object obj) {
                this.f$0.a((PeerConnection) obj);
            }
        });
    }

    @Override // ru.ok.android.webrtc.videotracks.RemoteVideoTracks
    public void clearRemoteVideoRenderersForParticipant(String str, CallParticipant.ParticipantId participantId) {
        for (VideoTrackType videoTrackType : j) {
            setRemoteVideoRenderers(str, new CallVideoTrackParticipantKey.Builder().setType(videoTrackType).setParticipantId(participantId).build(), null);
        }
    }

    @Override // ru.ok.android.webrtc.videotracks.RemoteVideoTracks
    public void close() {
        super.close();
        synchronized (this.f) {
            try {
                Iterator it = this.f.values().iterator();
                while (it.hasNext()) {
                    Iterator it2 = ((List) it.next()).iterator();
                    while (it2.hasNext()) {
                        ((VideoRendererProxy) it2.next()).setDelegate(null);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.a.execute("DefaultRemoteVideoTracks.closeOnExecutor", new Runnable() { // from class: ru.ok.android.webrtc.videotracks.DefaultRemoteVideoTracks$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.a();
            }
        });
    }

    @Override // ru.ok.android.webrtc.protocol.screenshare.recv.ParticipantRendererCollection
    public void deliverScreenCaptureFrame(CallParticipant.ParticipantId participantId, VideoFrame videoFrame) {
        List list = (List) this.f.get(new CallVideoTrackParticipantKey.Builder().setParticipantId(participantId).setType(VideoTrackType.SCREEN_CAPTURE).build());
        if (list == null) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((VideoRendererProxy) it.next()).onFrameForced(videoFrame);
        }
    }

    @Override // ru.ok.android.webrtc.videotracks.RemoteVideoTracks
    public void handleVideoTracks(final RtpReceiver rtpReceiver, final MediaStream[] mediaStreamArr) {
        this.a.executeWithPeerConnection("DefaultRemoteVideoTracks.handleVideoTracksOnExecutor", new Consumer() { // from class: ru.ok.android.webrtc.videotracks.DefaultRemoteVideoTracks$$ExternalSyntheticLambda3
            @Override // ru.ok.android.webrtc.utils.Consumer
            public final void accept(Object obj) {
                this.f$0.a(rtpReceiver, mediaStreamArr, (PeerConnection) obj);
            }
        });
    }

    @Override // ru.ok.android.webrtc.videotracks.RemoteVideoTracks
    public void setRemoteVideoRenderers(final String str, final CallVideoTrackParticipantKey callVideoTrackParticipantKey, final List list) {
        this.a.executeWithPeerConnection("DefaultRemoteVideoTracks.setRemoteVideoRenderersOnExecutor", new Consumer() { // from class: ru.ok.android.webrtc.videotracks.DefaultRemoteVideoTracks$$ExternalSyntheticLambda0
            @Override // ru.ok.android.webrtc.utils.Consumer
            public final void accept(Object obj) {
                this.f$0.a(str, callVideoTrackParticipantKey, list, (PeerConnection) obj);
            }
        });
    }

    public final void a(PeerConnection peerConnection) {
        synchronized (this.f) {
            try {
                for (String str : this.h.keySet()) {
                    a(str, (CallVideoTrackParticipantKey) this.h.get(str), (List) null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void a(String str, CallVideoTrackParticipantKey callVideoTrackParticipantKey, List list) {
        synchronized (this.f) {
            try {
                VideoTrack videoTrack = (VideoTrack) this.g.get(str);
                if (videoTrack == null) {
                    this.b.log("DefaultRemoteVideoTracks", "no " + callVideoTrackParticipantKey + " track");
                    return;
                }
                List<VideoRendererProxy> list2 = (List) this.f.get(callVideoTrackParticipantKey);
                if (list2 == null) {
                    this.b.log("DefaultRemoteVideoTracks", "no renderers for " + callVideoTrackParticipantKey + " track");
                } else {
                    for (VideoRendererProxy videoRendererProxy : list2) {
                        videoRendererProxy.setDelegate(null);
                        videoRendererProxy.safelyRemoveSelf(videoTrack);
                    }
                }
                ArrayList arrayList = new ArrayList();
                if (list != null) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        VideoSink videoSink = (VideoSink) it.next();
                        VideoRendererProxy videoRendererProxy2 = new VideoRendererProxy();
                        videoRendererProxy2.setDelegate(videoSink);
                        arrayList.add(videoRendererProxy2);
                        if (callVideoTrackParticipantKey.getType() == VideoTrackType.VIDEO && !videoTrack.isDisposed()) {
                            videoTrack.addSink(videoRendererProxy2);
                        }
                    }
                }
                CallVideoTrackParticipantKey callVideoTrackParticipantKey2 = (CallVideoTrackParticipantKey) this.h.get(str);
                if (callVideoTrackParticipantKey2 != null) {
                    this.h.remove(str);
                    this.i.remove(callVideoTrackParticipantKey2);
                }
                this.h.put(str, callVideoTrackParticipantKey);
                this.i.put(callVideoTrackParticipantKey, str);
                this.f.put(callVideoTrackParticipantKey, Collections.unmodifiableList(arrayList));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(org.webrtc.RtpReceiver r5, org.webrtc.MediaStream[] r6, org.webrtc.PeerConnection r7) {
        /*
            r4 = this;
            org.webrtc.MediaStreamTrack r5 = r5.track()
            r7 = 0
            r6 = r6[r7]
            java.util.List<org.webrtc.VideoTrack> r6 = r6.videoTracks
            java.util.Iterator r6 = r6.iterator()
        Ld:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L80
            java.lang.Object r7 = r6.next()
            org.webrtc.VideoTrack r7 = (org.webrtc.VideoTrack) r7
            java.lang.String r0 = r7.id()
            ru.ok.android.webrtc.RTCLog r1 = r4.b
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "remote video track "
            r2.<init>(r3)
            r2.append(r0)
            java.lang.String r2 = r2.toString()
            java.lang.String r3 = "DefaultRemoteVideoTracks"
            r1.log(r3, r2)
            if (r5 == 0) goto Ld
            java.lang.String r1 = r5.id()
            boolean r1 = r0.equals(r1)
            if (r1 != 0) goto L3f
            goto Ld
        L3f:
            ru.ok.android.webrtc.RTCLog r1 = r4.b
            java.lang.String r2 = "add remote video track "
            java.lang.String r2 = r2.concat(r0)
            r1.log(r3, r2)
            java.lang.String r1 = "video-"
            boolean r1 = r0.startsWith(r1)
            if (r1 != 0) goto L53
            goto L70
        L53:
            r1 = 6
            java.lang.String r1 = r0.substring(r1)
            java.lang.String r2 = "u"
            boolean r2 = r1.startsWith(r2)
            if (r2 != 0) goto L70
            java.lang.String r2 = "g"
            boolean r2 = r1.startsWith(r2)
            if (r2 == 0) goto L69
            goto L70
        L69:
            java.lang.String r2 = "video-u"
            java.lang.String r1 = r2.concat(r1)
            goto L71
        L70:
            r1 = r0
        L71:
            java.util.HashMap r2 = r4.g
            r2.put(r1, r7)
            r1 = 1
            r7.setEnabled(r1)
            ru.ok.android.webrtc.videotracks.RemoteVideoTracks$Listener r7 = r4.d
            r7.onPeerConnectionRemoteVideoTrackAdded(r0)
            goto Ld
        L80:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.ok.android.webrtc.videotracks.DefaultRemoteVideoTracks.a(org.webrtc.RtpReceiver, org.webrtc.MediaStream[], org.webrtc.PeerConnection):void");
    }

    public final void a() {
        synchronized (this.f) {
            try {
                this.b.log("DefaultRemoteVideoTracks", this + ": remove remote video renderers");
                for (Map.Entry entry : this.f.entrySet()) {
                    if (((CallVideoTrackParticipantKey) entry.getKey()).getType() == VideoTrackType.VIDEO) {
                        VideoTrack videoTrack = (VideoTrack) this.g.get((String) this.i.get(entry.getKey()));
                        for (VideoRendererProxy videoRendererProxy : (List) entry.getValue()) {
                            videoRendererProxy.setDelegate(null);
                            if (videoTrack != null) {
                                videoRendererProxy.safelyRemoveSelf(videoTrack);
                            }
                        }
                    }
                }
                this.f.clear();
                this.g.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
