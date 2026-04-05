package okcalls;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.opengl.CallOpenGLContext;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class m0 extends FunctionReferenceImpl implements Function1 {
    public m0(CallOpenGLContext callOpenGLContext) {
        super(1, callOpenGLContext, CallOpenGLContext.class, "processError", "processError(Ljava/lang/Throwable;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Throwable p0 = (Throwable) obj;
        Intrinsics.checkNotNullParameter(p0, "p0");
        CallOpenGLContext callOpenGLContext = (CallOpenGLContext) this.receiver;
        callOpenGLContext.a.reportException(callOpenGLContext.j, "Unexpected error during media processing", p0);
        return Unit.INSTANCE;
    }
}
