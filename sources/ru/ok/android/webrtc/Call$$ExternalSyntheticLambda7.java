package ru.ok.android.webrtc;

import ru.ok.android.webrtc.participant.CallParticipants;
import ru.ok.android.webrtc.participant.current.CurrentParticipantMediaChangedReporter;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class Call$$ExternalSyntheticLambda7 implements CurrentParticipantMediaChangedReporter.Listener {
    public final /* synthetic */ CallParticipants f$0;

    @Override // ru.ok.android.webrtc.participant.current.CurrentParticipantMediaChangedReporter.Listener
    public final void onCurrentUserChanged() {
        this.f$0.notifyCurrentParticipantChanged();
    }
}
