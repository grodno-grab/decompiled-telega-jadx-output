package okcalls;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import ru.ok.android.webrtc.di.CallModuleImpl;
import ru.ok.android.webrtc.stat.screenshare.ScreenshareFirstFrameStat;

/* JADX INFO: loaded from: classes4.dex */
public final class j0 extends Lambda implements Function0 {
    public final /* synthetic */ CallModuleImpl a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(CallModuleImpl callModuleImpl) {
        super(0);
        this.a = callModuleImpl;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return new ScreenshareFirstFrameStat(this.a.y.getCallEventualStatSender(), this.a.m);
    }
}
