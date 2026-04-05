package okcalls;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.opengl.CallOpenGLContext;
import ru.ok.android.webrtc.opengl.CallOpenGLRenderer;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class s0 extends FunctionReferenceImpl implements Function1 {
    public s0(CallOpenGLRenderer callOpenGLRenderer) {
        super(1, callOpenGLRenderer, CallOpenGLRenderer.class, "onReleaseContext", "onReleaseContext(Lru/ok/android/webrtc/opengl/CallOpenGLContext;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        CallOpenGLContext p0 = (CallOpenGLContext) obj;
        Intrinsics.checkNotNullParameter(p0, "p0");
        CallOpenGLRenderer.access$onReleaseContext((CallOpenGLRenderer) this.receiver, p0);
        return Unit.INSTANCE;
    }
}
