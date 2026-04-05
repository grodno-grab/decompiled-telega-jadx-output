package io.appmetrica.analytics.impl;

import java.io.File;
import java.util.ArrayList;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.a7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0105a7 {
    public final I6 a;
    public final ArrayList b;

    public C0105a7(File file) {
        ArrayList arrayList = new ArrayList();
        this.b = arrayList;
        if (file != null) {
            this.a = new C0520qe(file, new N6());
            arrayList.add(new C0520qe(file, new C0344je()));
        } else {
            this.a = new J6(new N6());
        }
        arrayList.add(new J6(new C0344je()));
    }
}
