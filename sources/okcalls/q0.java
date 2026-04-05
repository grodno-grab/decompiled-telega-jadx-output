package okcalls;

import android.view.Surface;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import ru.ok.android.webrtc.opengl.CallOpenGLContext;
import ru.ok.android.webrtc.opengl.CallOpenGLDrawer;

/* JADX INFO: loaded from: classes4.dex */
public final class q0 extends Lambda implements Function1 {
    public final /* synthetic */ CallOpenGLDrawer a;
    public final /* synthetic */ Surface b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(CallOpenGLDrawer callOpenGLDrawer, Surface surface) {
        super(1);
        this.a = callOpenGLDrawer;
        this.b = surface;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        CallOpenGLContext it = (CallOpenGLContext) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.releaseSurface(this.a.getSurface$webrtc_android_sdk_release());
        this.a.setSurface$webrtc_android_sdk_release(it.createSurface(this.b));
        return Unit.INSTANCE;
    }
}
