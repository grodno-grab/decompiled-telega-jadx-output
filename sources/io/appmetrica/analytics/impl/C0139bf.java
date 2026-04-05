package io.appmetrica.analytics.impl;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.bf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0139bf implements InterfaceC0148bo {
    public final boolean a;

    public C0139bf(C0191df c0191df) {
        boolean z;
        List<C0165cf> list = c0191df.b;
        if ((list instanceof Collection) && list.isEmpty()) {
            z = true;
        } else {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((C0165cf) it.next()).c == S7.c) {
                    z = false;
                    break;
                }
            }
            z = true;
        }
        this.a = z;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC0148bo, kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final List<C0165cf> invoke(List<? extends C0165cf> list, C0521qf c0521qf) {
        C0165cf c0165cf = new C0165cf(c0521qf.a, c0521qf.b, c0521qf.e);
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((C0165cf) it.next()).c == c0521qf.e) {
                    if (c0165cf.c == S7.c && this.a) {
                        return CollectionsKt.plus(list, c0165cf);
                    }
                    return null;
                }
            }
        }
        return CollectionsKt.plus(list, c0165cf);
    }
}
