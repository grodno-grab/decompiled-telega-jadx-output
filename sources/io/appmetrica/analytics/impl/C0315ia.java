package io.appmetrica.analytics.impl;

import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.text.Charsets;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.ia, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0315ia implements N9 {
    public final J8 a = new J8();

    public final C0159c9[] a(byte[] bArr) {
        int i = 0;
        if (bArr == null) {
            return new C0159c9[0];
        }
        Map<String, byte[]> model = this.a.toModel(bArr);
        C0159c9[] c0159c9Arr = new C0159c9[model.size()];
        for (Object obj : model.entrySet()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            Map.Entry entry = (Map.Entry) obj;
            C0159c9 c0159c9 = new C0159c9();
            c0159c9.a = ((String) entry.getKey()).getBytes(Charsets.UTF_8);
            c0159c9.b = (byte[]) entry.getValue();
            c0159c9Arr[i] = c0159c9;
            i = i2;
        }
        return c0159c9Arr;
    }
}
