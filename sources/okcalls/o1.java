package okcalls;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import ru.ok.android.webrtc.di.FirstDataStatModuleImpl;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class o1 extends FunctionReferenceImpl implements Function0 {
    public o1(FirstDataStatModuleImpl firstDataStatModuleImpl) {
        super(0, firstDataStatModuleImpl, FirstDataStatModuleImpl.class, "isServerTopology", "isServerTopology()Z", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return Boolean.valueOf(FirstDataStatModuleImpl.access$isServerTopology((FirstDataStatModuleImpl) this.receiver));
    }
}
