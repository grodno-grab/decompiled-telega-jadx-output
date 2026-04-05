package io.appmetrica.analytics.impl;

/* JADX INFO: loaded from: classes4.dex */
public final class Pk {
    public final Vk a;
    public final Integer b;

    public Pk(Ok ok) {
        this.a = ok.a;
        this.b = ok.b;
    }

    public static final Ok a(Vk vk) {
        return new Ok(vk);
    }

    public final Vk b() {
        return this.a;
    }

    public final Integer a() {
        return this.b;
    }
}
