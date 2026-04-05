package ru.ok.android.webrtc.stereo;

import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;
import okcalls.e1;
import ru.ok.android.webrtc.Call;

/* JADX INFO: loaded from: classes5.dex */
public final class CallStereoRoom {
    public final Call a;
    public e1 b;

    public CallStereoRoom(Call call) {
        Intrinsics.checkNotNullParameter(call, "call");
        this.a = call;
    }

    public final boolean canAnswerRightNow() {
        Collection participants = this.a.getParticipants();
        Intrinsics.checkNotNullExpressionValue(participants, "getParticipants(...)");
        if (!participants.isEmpty()) {
            return true;
        }
        if (this.b != null) {
            return false;
        }
        e1 e1Var = new e1(this);
        this.a.getCallListenersCollection().addParticipantsListener(e1Var);
        this.b = e1Var;
        return false;
    }

    public final boolean isActive() {
        return this.a.containsInOptions(Call.Option.AUDIENCE_MODE);
    }

    public final void onUserAnswered() {
        e1 e1Var = this.b;
        if (e1Var != null) {
            this.a.getCallListenersCollection().removeParticipantsListener(e1Var);
            this.b = null;
        }
    }
}
