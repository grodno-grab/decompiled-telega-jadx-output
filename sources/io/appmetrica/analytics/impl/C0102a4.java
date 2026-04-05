package io.appmetrica.analytics.impl;

import android.content.Context;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.a4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0102a4 {
    public final Object a;
    public final C0181d5 b;
    public final HashMap c;
    public final C0491pa d;
    public final Context e;
    public final C0309i4 f;

    public C0102a4(Context context, C0181d5 c0181d5) {
        this(context, c0181d5, new C0309i4());
    }

    public final InterfaceC0231f4 a(P3 p3, C0485p4 c0485p4) {
        InterfaceC0231f4 interfaceC0231f4A;
        synchronized (this.a) {
            try {
                interfaceC0231f4A = (InterfaceC0231f4) this.c.get(p3);
                if (interfaceC0231f4A == null) {
                    this.f.getClass();
                    interfaceC0231f4A = C0309i4.a(p3).a(this.e, this.b, p3, c0485p4);
                    this.c.put(p3, interfaceC0231f4A);
                    this.d.a(new Z3(p3.b, p3.c, p3.d), p3);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return interfaceC0231f4A;
    }

    public C0102a4(Context context, C0181d5 c0181d5, C0309i4 c0309i4) {
        this.a = new Object();
        this.c = new HashMap();
        this.d = new C0491pa();
        this.e = context.getApplicationContext();
        this.b = c0181d5;
        this.f = c0309i4;
    }

    public final void a(String str, Integer num, String str2) {
        synchronized (this.a) {
            try {
                C0491pa c0491pa = this.d;
                Collection collection = (Collection) c0491pa.a.remove(new Z3(str, num, str2));
                if (!lo.a(collection)) {
                    collection.size();
                    ArrayList arrayList = new ArrayList(collection.size());
                    Iterator it = collection.iterator();
                    while (it.hasNext()) {
                        arrayList.add((InterfaceC0231f4) this.c.remove((P3) it.next()));
                    }
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        ((InterfaceC0231f4) it2.next()).a();
                    }
                }
            } finally {
            }
        }
    }
}
