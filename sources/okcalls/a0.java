package okcalls;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import ru.ok.android.webrtc.asr_online.CallAsrOnlineManagerImpl;
import ru.ok.android.webrtc.di.CallModuleImpl;

/* JADX INFO: loaded from: classes4.dex */
public final class a0 extends Lambda implements Function0 {
    public final /* synthetic */ CallModuleImpl a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(CallModuleImpl callModuleImpl) {
        super(0);
        this.a = callModuleImpl;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return new CallAsrOnlineManagerImpl(this.a.r);
    }
}
