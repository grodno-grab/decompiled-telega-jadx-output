package okcalls;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class t2 extends Lambda implements Function0 {
    public static final t2 a = new t2();

    public t2() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return Integer.valueOf(Runtime.getRuntime().availableProcessors());
    }
}
