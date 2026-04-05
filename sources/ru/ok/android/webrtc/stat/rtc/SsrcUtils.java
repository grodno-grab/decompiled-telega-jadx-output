package ru.ok.android.webrtc.stat.rtc;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ru.ok.android.webrtc.stat.rtc.Ssrc;

/* JADX INFO: loaded from: classes5.dex */
public abstract class SsrcUtils {
    public static List incomingVideo(List list) {
        ArrayList arrayList = new ArrayList(list.size() / 2);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Ssrc ssrc = (Ssrc) it.next();
            if (ssrc.direction == a.RECV && ssrc.mediaType == b.VIDEO) {
                arrayList.add((Ssrc.VideoRecv) ssrc);
            }
        }
        return arrayList;
    }

    public static List outgoingAudio(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Ssrc ssrc = (Ssrc) it.next();
            if (ssrc.direction == a.SEND && ssrc.mediaType == b.AUDIO) {
                arrayList.add((Ssrc.AudioSend) ssrc);
            }
        }
        return arrayList;
    }

    public static List outgoingVideo(List list) {
        ArrayList arrayList = new ArrayList(list.size() / 2);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Ssrc ssrc = (Ssrc) it.next();
            if (ssrc.direction == a.SEND && ssrc.mediaType == b.VIDEO) {
                arrayList.add((Ssrc.VideoSend) ssrc);
            }
        }
        return arrayList;
    }

    public static Ssrc.Pack split(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        ArrayList arrayList2 = new ArrayList(list.size());
        ArrayList arrayList3 = new ArrayList(list.size() / 2);
        ArrayList arrayList4 = new ArrayList(list.size() / 2);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Ssrc ssrc = (Ssrc) it.next();
            b bVar = ssrc.mediaType;
            if (bVar == b.AUDIO) {
                a aVar = ssrc.direction;
                if (aVar == a.RECV) {
                    arrayList.add((Ssrc.AudioRecv) ssrc);
                } else {
                    if (aVar != a.SEND) {
                        throw new AssertionError("unreachable: " + ssrc);
                    }
                    arrayList2.add((Ssrc.AudioSend) ssrc);
                }
            } else {
                if (bVar != b.VIDEO) {
                    throw new AssertionError("unreachable: " + ssrc);
                }
                a aVar2 = ssrc.direction;
                if (aVar2 == a.RECV) {
                    arrayList3.add((Ssrc.VideoRecv) ssrc);
                } else {
                    if (aVar2 != a.SEND) {
                        throw new AssertionError("unreachable: " + ssrc);
                    }
                    arrayList4.add((Ssrc.VideoSend) ssrc);
                }
            }
        }
        return new Ssrc.Pack(arrayList, arrayList3, arrayList2, arrayList4);
    }

    public static List ssrcForConnection(List list, CandidatePair candidatePair) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Ssrc ssrc = (Ssrc) it.next();
            if (candidatePair.channelId.equals(ssrc.transportId)) {
                arrayList.add(ssrc);
            }
        }
        return arrayList;
    }
}
