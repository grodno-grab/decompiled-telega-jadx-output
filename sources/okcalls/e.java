package okcalls;

import androidx.appcompat.app.WindowDecorActionBar$$ExternalSyntheticThrowCCEIfNotNull0;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import ru.ok.android.webrtc.animoji.render.AnimojiRenderWrapperImpl;

/* JADX INFO: loaded from: classes4.dex */
public final class e extends Lambda implements Function1 {
    public final /* synthetic */ AnimojiRenderWrapperImpl a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(AnimojiRenderWrapperImpl animojiRenderWrapperImpl) {
        super(1);
        this.a = animojiRenderWrapperImpl;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        WindowDecorActionBar$$ExternalSyntheticThrowCCEIfNotNull0.m(obj);
        Intrinsics.checkNotNullParameter(null, "newRenderInterface");
        this.a.e.initDrawer$webrtc_android_sdk_release(this.a, null);
        return Unit.INSTANCE;
    }
}
