package io.appmetrica.analytics.impl;

import kotlin.text.Charsets;

/* JADX INFO: loaded from: classes4.dex */
public abstract class G9 {
    public static final A9 a(int i, String str) {
        byte[] bytes;
        A9 a9 = new A9();
        a9.a = i;
        if (str == null || (bytes = str.getBytes(Charsets.UTF_8)) == null) {
            bytes = a9.b;
        }
        a9.b = bytes;
        return a9;
    }
}
