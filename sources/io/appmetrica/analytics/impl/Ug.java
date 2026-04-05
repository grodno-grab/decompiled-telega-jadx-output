package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.backport.Consumer;
import io.appmetrica.analytics.coreutils.internal.logger.LoggerStorage;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import java.util.HashMap;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class Ug {
    public final Context a;
    public final InterfaceC0119al b;
    public final C0442nb c = new C0442nb();
    public final C0485p4 d = new C0485p4(new Zl(), new C0460o4(), null);
    public final Consumer e;

    public Ug(Context context, final InterfaceC0182d6 interfaceC0182d6, final EnumC0135bb enumC0135bb, InterfaceC0119al interfaceC0119al) {
        this.a = context;
        this.b = interfaceC0119al;
        this.e = new Consumer() { // from class: io.appmetrica.analytics.impl.Ug$$ExternalSyntheticLambda0
            @Override // io.appmetrica.analytics.coreapi.internal.backport.Consumer
            public final void consume(Object obj) {
                Ug.a(enumC0135bb, interfaceC0182d6, this, (C0341jb) obj);
            }
        };
    }

    public static final void a(EnumC0135bb enumC0135bb, InterfaceC0182d6 interfaceC0182d6, Ug ug, C0341jb c0341jb) {
        String str = c0341jb.h;
        P3 p3 = new P3(str, c0341jb.e, c0341jb.f, c0341jb.g, c0341jb.i);
        String str2 = c0341jb.b;
        byte[] bArr = c0341jb.a;
        int i = c0341jb.c;
        HashMap map = c0341jb.d;
        String str3 = c0341jb.j;
        PublicLogger orCreatePublicLogger = LoggerStorage.getOrCreatePublicLogger(str);
        Set set = AbstractC0664w9.a;
        M3 m3 = new M3(bArr, str2, enumC0135bb.a, orCreatePublicLogger);
        m3.q = map;
        m3.g = i;
        m3.c = str3;
        ((Sg) interfaceC0182d6).a(p3, m3, ug.d);
    }
}
