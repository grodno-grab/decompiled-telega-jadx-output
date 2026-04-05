package okcalls;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.animoji.AnimojiCore;
import ru.ok.android.webrtc.participant.CallParticipant;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a extends FunctionReferenceImpl implements Function1 {
    public a(AnimojiCore animojiCore) {
        super(1, animojiCore, AnimojiCore.class, "shouldRenderLocally", "shouldRenderLocally(Lru/ok/android/webrtc/participant/CallParticipant$ParticipantId;)Z", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        CallParticipant.ParticipantId p0 = (CallParticipant.ParticipantId) obj;
        Intrinsics.checkNotNullParameter(p0, "p0");
        return Boolean.valueOf(AnimojiCore.access$shouldRenderLocally((AnimojiCore) this.receiver, p0));
    }
}
