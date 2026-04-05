package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.backport.Consumer;
import java.io.File;
import java.util.concurrent.Executor;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.g6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0259g6 implements Consumer {
    public final Executor a;
    public final Ug b;

    public C0259g6(Context context, InterfaceC0182d6 interfaceC0182d6, EnumC0135bb enumC0135bb, InterfaceC0119al interfaceC0119al, Executor executor, String str) {
        this.a = executor;
        this.b = new Ug(context, interfaceC0182d6, enumC0135bb, interfaceC0119al);
    }

    @Override // io.appmetrica.analytics.coreapi.internal.backport.Consumer
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void consume(File file) {
        if (file == null) {
            return;
        }
        Executor executor = this.a;
        Ug ug = this.b;
        C0442nb c0442nb = ug.c;
        Consumer consumer = ug.e;
        Context context = ug.a;
        if (Z9.c == null) {
            synchronized (Reflection.getOrCreateKotlinClass(Z9.class)) {
                try {
                    if (Z9.c == null) {
                        Z9.c = new Z9(context);
                    }
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        Z9 z9 = Z9.c;
        if (z9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("INSTANCE");
            z9 = null;
        }
        executor.execute(new Tf(file, c0442nb, c0442nb, consumer, z9, ug.b));
    }
}
