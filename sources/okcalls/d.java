package okcalls;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.animoji.render.api.AnimojiDataSupplierInterface;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class d extends FunctionReferenceImpl implements Function1 {
    public d(Object obj) {
        super(1, obj, AnimojiDataSupplierInterface.class, "createRender", "createRender(Lkotlin/jvm/functions/Function1;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Function1 p0 = (Function1) obj;
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((AnimojiDataSupplierInterface) this.receiver).mo18490createRender(p0);
        return Unit.INSTANCE;
    }
}
