package okcalls;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import ru.ok.android.webrtc.animoji.render.AnimojiRenderWrapperImpl;
import ru.ok.android.webrtc.opengl.CallOpenGLContext;

/* JADX INFO: loaded from: classes4.dex */
public final class i extends Lambda implements Function1 {
    public final /* synthetic */ AnimojiRenderWrapperImpl a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(AnimojiRenderWrapperImpl animojiRenderWrapperImpl) {
        super(1);
        this.a = animojiRenderWrapperImpl;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        CallOpenGLContext it = (CallOpenGLContext) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        float[] fArr = (float[]) this.a.o.getAndSet(null);
        this.a.q.set(false);
        if (fArr != null) {
            AnimojiRenderWrapperImpl.access$getRenderInterface$p(this.a);
        }
        return Unit.INSTANCE;
    }
}
