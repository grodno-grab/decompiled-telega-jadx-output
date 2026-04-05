package io.appmetrica.analytics.impl;

import android.util.SparseArray;

/* JADX INFO: loaded from: classes4.dex */
public final class Gc {
    public static final SparseArray c;
    public final String a;
    public final String b;

    static {
        SparseArray sparseArray = new SparseArray();
        c = sparseArray;
        EnumC0135bb enumC0135bb = EnumC0135bb.EVENT_TYPE_UNDEFINED;
        sparseArray.put(5891, new Gc("jvm", "binder"));
        sparseArray.put(5890, new Gc("jvm", "file"));
        sparseArray.put(5889, new Gc("jvm", "file"));
        sparseArray.put(5897, new Gc("jni_native", "file"));
        sparseArray.put(5898, new Gc("jni_native", "file"));
    }

    public Gc(String str, String str2) {
        this.a = str;
        this.b = str2;
    }
}
