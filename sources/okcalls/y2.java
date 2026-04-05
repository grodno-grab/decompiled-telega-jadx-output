package okcalls;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class y2 extends Lambda implements Function2 {
    public static final y2 a = new y2();

    public y2() {
        super(2);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((Throwable) obj, "<anonymous parameter 0>");
        return Unit.INSTANCE;
    }
}
