package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.backport.Consumer;
import io.appmetrica.analytics.coreapi.internal.executors.IHandlerExecutor;
import io.appmetrica.analytics.coreutils.internal.logger.LoggerStorage;
import io.appmetrica.analytics.ndkcrashesapi.internal.NativeCrash;
import io.appmetrica.analytics.ndkcrashesapi.internal.NativeCrashHandler;
import io.appmetrica.analytics.ndkcrashesapi.internal.NativeCrashSource;
import java.io.File;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: loaded from: classes4.dex */
public final class Jd implements NativeCrashHandler {
    public final Function1 a;
    public final IHandlerExecutor b = C0441na.k().w().d();
    public final Md c;

    public Jd(Context context, Sg sg, Function1 function1, Rd rd, EnumC0135bb enumC0135bb, String str) {
        this.a = function1;
        this.c = new Md(context, sg, rd, enumC0135bb);
    }

    public static final void a(Jd jd, NativeCrash nativeCrash, File file) {
        jd.a.invoke(nativeCrash.getUuid());
    }

    @Override // io.appmetrica.analytics.ndkcrashesapi.internal.NativeCrashHandler
    public final void newCrash(final NativeCrash nativeCrash) {
        G0 g0;
        Z9 z9;
        try {
            NativeCrashSource source = nativeCrash.getSource();
            String handlerVersion = nativeCrash.getHandlerVersion();
            String uuid = nativeCrash.getUuid();
            String dumpFile = nativeCrash.getDumpFile();
            long creationTime = nativeCrash.getCreationTime();
            H0 h0A = I0.a(nativeCrash.getMetadata());
            Intrinsics.checkNotNull(h0A);
            g0 = new G0(source, handlerVersion, uuid, dumpFile, creationTime, h0A);
        } catch (Throwable unused) {
            g0 = null;
        }
        if (g0 == null) {
            this.a.invoke(nativeCrash.getUuid());
            return;
        }
        LoggerStorage.getOrCreatePublicLogger(g0.f.a).info("Detected native crash with uuid = " + g0.c, new Object[0]);
        IHandlerExecutor iHandlerExecutor = this.b;
        Md md = this.c;
        Consumer consumer = new Consumer() { // from class: io.appmetrica.analytics.impl.Jd$$ExternalSyntheticLambda0
            @Override // io.appmetrica.analytics.coreapi.internal.backport.Consumer
            public final void consume(Object obj) {
                Jd.a(this.f$0, nativeCrash, (File) obj);
            }
        };
        md.getClass();
        Fd fd = new Fd(new Hd(g0.a, g0.b), md.f);
        Cd cd = new Cd(md.b, g0.f, new Ld(g0, md.d));
        C0108aa c0108aa = md.e;
        String str = g0.d;
        c0108aa.getClass();
        File file = new File(str);
        Context context = md.a;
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
        Z9 z92 = Z9.c;
        if (z92 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("INSTANCE");
            z9 = null;
        } else {
            z9 = z92;
        }
        iHandlerExecutor.execute(new Tf(file, fd, consumer, cd, z9, md.c.a(g0)));
    }
}
