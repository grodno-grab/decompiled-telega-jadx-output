package okcalls;

import android.opengl.EGLSurface;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import ru.ok.android.webrtc.opengl.CallOpenGLContext;
import ru.ok.android.webrtc.opengl.CallVideoFrameDrawer;

/* JADX INFO: loaded from: classes4.dex */
public final class o0 extends Lambda implements Function1 {
    public final /* synthetic */ CallVideoFrameDrawer a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(CallVideoFrameDrawer callVideoFrameDrawer) {
        super(1);
        this.a = callVideoFrameDrawer;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        CallOpenGLContext it = (CallOpenGLContext) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        EGLSurface surface$webrtc_android_sdk_release = this.a.getSurface$webrtc_android_sdk_release();
        if (surface$webrtc_android_sdk_release != null) {
            it.clearImage(surface$webrtc_android_sdk_release);
        }
        return Unit.INSTANCE;
    }
}
