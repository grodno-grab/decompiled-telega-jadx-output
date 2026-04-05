package okcalls;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import ru.ok.android.webrtc.opengl.CallOpenGLContext;
import ru.ok.android.webrtc.opengl.CallOpenGLDrawer;
import ru.ok.android.webrtc.opengl.CallOpenGLRenderer;

/* JADX INFO: loaded from: classes4.dex */
public final class w0 extends Lambda implements Function1 {
    public final /* synthetic */ CallOpenGLDrawer a;
    public final /* synthetic */ CallOpenGLRenderer b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(CallOpenGLDrawer callOpenGLDrawer, CallOpenGLRenderer callOpenGLRenderer) {
        super(1);
        this.a = callOpenGLDrawer;
        this.b = callOpenGLRenderer;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        CallOpenGLContext it = (CallOpenGLContext) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        this.a.render$webrtc_android_sdk_release(this.b, it);
        return Unit.INSTANCE;
    }
}
