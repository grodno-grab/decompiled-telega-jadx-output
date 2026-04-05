package ru.ok.android.webrtc.participant.visible;

import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import okcalls.q3;
import ru.ok.android.webrtc.layout.CallDisplayLayoutItem;

/* JADX INFO: loaded from: classes5.dex */
public class VisibleParticipantsFactory {
    public VisibleParticipants createFromDisplayLayout(List list) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            CallDisplayLayoutItem callDisplayLayoutItem = (CallDisplayLayoutItem) it.next();
            int i = q3.a[callDisplayLayoutItem.getVideoTrackParticipantKey().getType().ordinal()];
            if (i == 1) {
                hashSet.add(callDisplayLayoutItem.getVideoTrackParticipantKey().getParticipantId());
            } else if (i == 2) {
                hashSet2.add(callDisplayLayoutItem.getVideoTrackParticipantKey().getParticipantId());
            } else if (i == 3) {
                hashSet3.add(callDisplayLayoutItem.getVideoTrackParticipantKey().getParticipantId());
            }
        }
        return new VisibleParticipants(hashSet, hashSet2, hashSet3);
    }
}
