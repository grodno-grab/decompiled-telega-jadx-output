package okcalls;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import ru.ok.android.webrtc.opengl.CallVideoFrameDrawer;

/* JADX INFO: loaded from: classes4.dex */
public final class f1 extends Lambda implements Function0 {
    public final /* synthetic */ CallVideoFrameDrawer a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(CallVideoFrameDrawer callVideoFrameDrawer) {
        super(0);
        this.a = callVideoFrameDrawer;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return Boolean.valueOf(this.a.e.isPaused());
    }
}
