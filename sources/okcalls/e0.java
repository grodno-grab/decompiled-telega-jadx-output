package okcalls;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import ru.ok.android.webrtc.participant.CallParticipants;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class e0 extends FunctionReferenceImpl implements Function0 {
    public e0(CallParticipants callParticipants) {
        super(0, callParticipants, CallParticipants.class, "size", "size()I", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return Integer.valueOf(((CallParticipants) this.receiver).size());
    }
}
