package ru.ok.android.externcalls.sdk;

import kotlin.jvm.functions.Function0;
import ru.ok.android.webrtc.Call;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class ConversationImpl$$ExternalSyntheticLambda9 implements Function0 {
    public final /* synthetic */ Call f$0;

    public /* synthetic */ ConversationImpl$$ExternalSyntheticLambda9(Call call) {
        this.f$0 = call;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return this.f$0.getCallEventualStatSender();
    }
}
