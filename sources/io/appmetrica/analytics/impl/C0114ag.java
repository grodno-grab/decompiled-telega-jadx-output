package io.appmetrica.analytics.impl;

import java.util.ArrayList;
import kotlin.collections.CollectionsKt;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.ag, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0114ag implements Wf {
    public final /* synthetic */ C0217eg a;

    public C0114ag(C0217eg c0217eg) {
        this.a = c0217eg;
    }

    @Override // io.appmetrica.analytics.impl.Wf
    public final void a() {
        C0217eg c0217eg = this.a;
        ArrayList arrayList = c0217eg.g;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            C0447ng c0447ng = (C0447ng) obj;
            c0217eg.c.getClass();
            String str = c0447ng != null ? c0447ng.a : null;
            if (!(str == null || str.length() == 0)) {
                arrayList2.add(obj);
            }
        }
        c0217eg.a(c0217eg.c.a(CollectionsKt.filterNotNull(arrayList2)));
    }
}
