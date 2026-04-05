package ru.ok.android.webrtc.stat.data;

import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.listeners.CallParticipantsListener;
import ru.ok.android.webrtc.participant.CallParticipant;

/* JADX INFO: loaded from: classes5.dex */
public final class FirstDataStatCallParticipantsListener implements CallParticipantsListener {
    public final Function0 a;
    public final FirstDataStat b;
    public boolean c;
    public boolean d;

    public FirstDataStatCallParticipantsListener(Function0 meInternalId, FirstDataStat firstDataStat) {
        Intrinsics.checkNotNullParameter(meInternalId, "meInternalId");
        Intrinsics.checkNotNullParameter(firstDataStat, "firstDataStat");
        this.a = meInternalId;
        this.b = firstDataStat;
    }

    public final void a(CallParticipant.ParticipantId participantId, List list) {
        if (this.c && this.d) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            CallParticipant callParticipant = (CallParticipant) it.next();
            if (callParticipant.isCallAccepted()) {
                if (Intrinsics.areEqual(callParticipant.getParticipantId(), participantId)) {
                    if (!this.c) {
                        this.b.onMeAccepted();
                        this.c = true;
                    }
                } else if (!this.d) {
                    this.b.onAnyOtherAccept();
                    this.d = true;
                }
            }
        }
    }

    @Override // ru.ok.android.webrtc.listeners.CallParticipantsListener
    public void onCallParticipantsAdded(CallParticipantsListener.AddedParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        a((CallParticipant.ParticipantId) this.a.invoke(), params.getAddedParticipants());
    }

    @Override // ru.ok.android.webrtc.listeners.CallParticipantsListener
    public void onCallParticipantsChanged(CallParticipantsListener.ChangedParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        a((CallParticipant.ParticipantId) this.a.invoke(), params.getChangedParticipants());
    }

    @Override // ru.ok.android.webrtc.listeners.CallParticipantsListener
    public void onCallParticipantsDeAnonimized(CallParticipantsListener.DeAnonParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        a((CallParticipant.ParticipantId) this.a.invoke(), params.getChangedParticipants());
    }

    @Override // ru.ok.android.webrtc.listeners.CallParticipantsListener
    public void onCallParticipantsRemoved(CallParticipantsListener.RemovedParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }
}
