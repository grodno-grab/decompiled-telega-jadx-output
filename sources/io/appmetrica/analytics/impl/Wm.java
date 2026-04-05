package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes4.dex */
public final class Wm implements InterfaceC0225eo {
    public final ArrayList a;

    public Wm(String str, List<String> list, int i, Ln ln, so soVar, J2 j2) {
        List listTake = CollectionsKt.take(CollectionsKt.toList(CollectionsKt.toSet(list)), i);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listTake, 10));
        int i2 = 0;
        for (Object obj : listTake) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            arrayList.add(new Ym(str + '_' + i2, (String) obj, ln, soVar, j2));
            i2 = i3;
        }
        this.a = arrayList;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC0225eo
    public final void a(Cdo cdo) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((Ym) it.next()).a(cdo);
        }
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC0225eo
    public final void a(PublicLogger publicLogger) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((Ym) it.next()).e = publicLogger;
        }
    }
}
