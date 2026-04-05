package ru.ok.android.webrtc.participant.talking;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.participant.CallParticipant;
import ru.ok.android.webrtc.participant.CallParticipantModifierKt;

/* JADX INFO: loaded from: classes5.dex */
public final class TalkingParticipantsCollection {
    public Set a = SetsKt.emptySet();

    public static final class Diff {
        public final List a;

        public Diff(List changedParticipants) {
            Intrinsics.checkNotNullParameter(changedParticipants, "changedParticipants");
            this.a = changedParticipants;
        }

        public final List getChangedParticipants() {
            return this.a;
        }
    }

    public final void clear() {
        this.a = SetsKt.emptySet();
    }

    public final Diff setTalkingParticipants(List talkingParticipantIds, Map idToParticipantMap) {
        Intrinsics.checkNotNullParameter(talkingParticipantIds, "talkingParticipantIds");
        Intrinsics.checkNotNullParameter(idToParticipantMap, "idToParticipantMap");
        HashSet hashSet = new HashSet(talkingParticipantIds);
        ArrayList arrayList = new ArrayList();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            CallParticipant callParticipant = (CallParticipant) idToParticipantMap.get((CallParticipant.ParticipantId) it.next());
            if (callParticipant != null) {
                boolean zIsTalkingWithAudioCheck = callParticipant.isTalkingWithAudioCheck();
                CallParticipantModifierKt.invokeSetTalking(callParticipant, true);
                if (zIsTalkingWithAudioCheck != callParticipant.isTalkingWithAudioCheck()) {
                    arrayList.add(callParticipant);
                }
            }
        }
        for (CallParticipant.ParticipantId participantId : this.a) {
            CallParticipant callParticipant2 = (CallParticipant) idToParticipantMap.get(participantId);
            if (callParticipant2 != null && !hashSet.contains(participantId)) {
                boolean zIsTalkingWithAudioCheck2 = callParticipant2.isTalkingWithAudioCheck();
                CallParticipantModifierKt.invokeSetTalking(callParticipant2, false);
                if (zIsTalkingWithAudioCheck2 != callParticipant2.isTalkingWithAudioCheck()) {
                    arrayList.add(callParticipant2);
                }
            }
        }
        this.a = hashSet;
        return new Diff(arrayList);
    }
}
