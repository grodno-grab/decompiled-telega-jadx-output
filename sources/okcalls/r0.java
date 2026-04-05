package okcalls;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import ru.ok.android.webrtc.opengl.CallOpenGLContext;
import ru.ok.android.webrtc.opengl.CallOpenGLDrawer;
import ru.ok.android.webrtc.opengl.CallOpenGLRenderer;

/* JADX INFO: loaded from: classes4.dex */
public final class r0 extends Lambda implements Function1 {
    public final /* synthetic */ CallOpenGLDrawer a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ CallOpenGLRenderer c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(CallOpenGLDrawer callOpenGLDrawer, Object obj, CallOpenGLRenderer callOpenGLRenderer) {
        super(1);
        this.a = callOpenGLDrawer;
        this.b = obj;
        this.c = callOpenGLRenderer;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        CallOpenGLContext it = (CallOpenGLContext) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        this.a.onInitialize$webrtc_android_sdk_release(it, this.b);
        this.c.j.add(this.a);
        return Unit.INSTANCE;
    }
}
