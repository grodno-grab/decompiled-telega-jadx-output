package io.appmetrica.analytics.impl;

/* JADX INFO: loaded from: classes4.dex */
public abstract class T4 {
    public final X4 a;
    public final String b = "[ComponentMigrationToV113]";

    public T4(X4 x4) {
        this.a = x4;
    }

    public final X4 a() {
        return this.a;
    }

    public final String b() {
        return this.b;
    }

    public abstract boolean b(int i);

    public abstract void c();

    public final void a(int i) {
        if (b(i)) {
            c();
        }
    }
}
