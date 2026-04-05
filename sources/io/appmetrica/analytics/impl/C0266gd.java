package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.modulesapi.internal.service.event.ModuleServiceEventHandler;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.gd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0266gd extends Rg {
    public final ArrayList b;

    public C0266gd(X4 x4) {
        super(x4);
        String strB = x4.b().b();
        strB = strB == null ? "empty" : strB;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String.format("[ModulesEventHandler-%s]", Arrays.copyOf(new Object[]{strB}, 1));
        LinkedHashMap linkedHashMapA = C0441na.k().o().a(strB);
        ArrayList arrayList = new ArrayList(linkedHashMapA.size());
        for (Map.Entry entry : linkedHashMapA.entrySet()) {
            arrayList.add(TuplesKt.to(entry.getValue(), new Tc(x4, (String) entry.getKey())));
        }
        this.b = arrayList;
    }

    @Override // io.appmetrica.analytics.impl.Rg
    public final boolean a(P5 p5) {
        if (!this.a.t.c()) {
            return false;
        }
        ArrayList<Pair> arrayList = this.b;
        if (arrayList != null && arrayList.isEmpty()) {
            return false;
        }
        for (Pair pair : arrayList) {
            ModuleServiceEventHandler moduleServiceEventHandler = (ModuleServiceEventHandler) pair.component1();
            Tc tc = (Tc) pair.component2();
            if (moduleServiceEventHandler.handle(new Wc(tc.b, tc.a, new Vc(tc.d, tc.c, p5)), p5)) {
                return true;
            }
        }
        return false;
    }
}
