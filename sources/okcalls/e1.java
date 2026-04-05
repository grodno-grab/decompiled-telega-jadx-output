package okcalls;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.listeners.CallParticipantsListener;
import ru.ok.android.webrtc.stereo.CallStereoRoom;

/* JADX INFO: loaded from: classes4.dex */
public final class e1 implements CallParticipantsListener {
    public final /* synthetic */ CallStereoRoom a;

    public e1(CallStereoRoom callStereoRoom) {
        this.a = callStereoRoom;
    }

    @Override // ru.ok.android.webrtc.listeners.CallParticipantsListener
    public final void onCallParticipantsAdded(CallParticipantsListener.AddedParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (this.a.a.isAnswered() || this.a.a.getParticipants().isEmpty()) {
            return;
        }
        this.a.a.onUserAnswered();
    }

    @Override // ru.ok.android.webrtc.listeners.CallParticipantsListener
    public final void onCallParticipantsChanged(CallParticipantsListener.ChangedParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // ru.ok.android.webrtc.listeners.CallParticipantsListener
    public final void onCallParticipantsDeAnonimized(CallParticipantsListener.DeAnonParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // ru.ok.android.webrtc.listeners.CallParticipantsListener
    public final void onCallParticipantsRemoved(CallParticipantsListener.RemovedParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }
}
