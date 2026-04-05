package io.appmetrica.analytics.impl;

/* JADX INFO: loaded from: classes4.dex */
public final class Ye {
    public final String a;
    public final String b;

    public Ye(String str, String str2) {
        this.a = str;
        this.b = a(str2);
    }

    public final String a(String str) {
        if (str == null) {
            return this.a;
        }
        return this.a + str;
    }
}
