package ru.ok.android.webrtc;

import ru.ok.android.webrtc.participant.talking.OwnTalkingReporter;
import ru.ok.android.webrtc.participant.talking.VoiceAudioLevelListener;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class Call$$ExternalSyntheticLambda20 implements VoiceAudioLevelListener.Listener {
    public final /* synthetic */ OwnTalkingReporter f$0;

    @Override // ru.ok.android.webrtc.participant.talking.VoiceAudioLevelListener.Listener
    public final void onVoiceDetected() {
        this.f$0.onVoiceDetected();
    }
}
