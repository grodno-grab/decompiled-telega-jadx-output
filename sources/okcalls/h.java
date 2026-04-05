package okcalls;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import ru.ok.android.webrtc.animoji.render.AnimojiRenderWrapperImpl;
import ru.ok.android.webrtc.opengl.CallOpenGLContext;

/* JADX INFO: loaded from: classes4.dex */
public final class h extends Lambda implements Function1 {
    public final /* synthetic */ AnimojiRenderWrapperImpl a;
    public final /* synthetic */ int b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(AnimojiRenderWrapperImpl animojiRenderWrapperImpl, int i) {
        super(1);
        this.a = animojiRenderWrapperImpl;
        this.b = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        CallOpenGLContext it = (CallOpenGLContext) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        AnimojiRenderWrapperImpl.access$getRenderInterface$p(this.a);
        return Unit.INSTANCE;
    }
}
