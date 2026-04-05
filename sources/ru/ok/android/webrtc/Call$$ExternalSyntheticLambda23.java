package ru.ok.android.webrtc;

import ru.ok.android.webrtc.signaling.api.Signaling;
import ru.ok.android.webrtc.stat.call.CallStatisticsLogger;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class Call$$ExternalSyntheticLambda23 implements Signaling.ConnectionListener {
    public final /* synthetic */ CallStatisticsLogger f$0;

    public /* synthetic */ Call$$ExternalSyntheticLambda23(CallStatisticsLogger callStatisticsLogger) {
        this.f$0 = callStatisticsLogger;
    }

    @Override // ru.ok.android.webrtc.signaling.api.Signaling.ConnectionListener
    public final void onConnectedStateChanged(boolean z) {
        this.f$0.onSignalingConnected(z);
    }
}
