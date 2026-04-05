package ru.ok.android.externcalls.sdk.ml.delegate;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MLFeatureDelegate.kt */
/* JADX INFO: loaded from: classes5.dex */
/* synthetic */ class MLFeatureDelegate$clearDir$1$1 extends FunctionReferenceImpl implements Function1 {
    MLFeatureDelegate$clearDir$1$1(Object obj) {
        super(1, obj, MLFeatureDelegate.class, "log", "log(Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((String) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(String p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((MLFeatureDelegate) this.receiver).log(p0);
    }
}
