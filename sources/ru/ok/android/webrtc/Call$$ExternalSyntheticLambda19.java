package ru.ok.android.webrtc;

import ru.ok.android.webrtc.participant.CallParticipants;
import ru.ok.android.webrtc.participant.talking.OwnTalkingReporter;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class Call$$ExternalSyntheticLambda19 implements OwnTalkingReporter.Listener {
    public final /* synthetic */ CallParticipants f$0;

    public /* synthetic */ Call$$ExternalSyntheticLambda19(CallParticipants callParticipants) {
        this.f$0 = callParticipants;
    }

    @Override // ru.ok.android.webrtc.participant.talking.OwnTalkingReporter.Listener
    public final void onTalking(boolean z) {
        this.f$0.setMeTalking(z);
    }
}
