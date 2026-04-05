package okcalls;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import ru.ok.android.webrtc.opengl.CallOpenGLContext;
import ru.ok.android.webrtc.opengl.CallOpenGLDrawer;
import ru.ok.android.webrtc.opengl.CallOpenGLRenderer;

/* JADX INFO: loaded from: classes4.dex */
public final class u0 extends Lambda implements Function1 {
    public final /* synthetic */ CallOpenGLRenderer a;
    public final /* synthetic */ CallOpenGLDrawer b;
    public final /* synthetic */ Function0 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(CallOpenGLRenderer callOpenGLRenderer, CallOpenGLDrawer callOpenGLDrawer, Function0 function0) {
        super(1);
        this.a = callOpenGLRenderer;
        this.b = callOpenGLDrawer;
        this.c = function0;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        CallOpenGLContext it = (CallOpenGLContext) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        try {
            CallOpenGLRenderer.access$releaseDrawerSurface(this.a, it, this.b);
            return Unit.INSTANCE;
        } finally {
            Function0 function0 = this.c;
            if (function0 != null) {
                function0.invoke();
            }
        }
    }
}
