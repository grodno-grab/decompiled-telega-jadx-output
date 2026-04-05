package io.appmetrica.analytics.impl;

import java.util.Collection;
import kotlin.collections.CollectionsKt;
import org.json.JSONArray;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0604u implements InterfaceC0654w {
    public final String a = "yandex";

    public final String a() {
        try {
            return new JSONArray((Collection) CollectionsKt.plus((Collection) CollectionsKt.listOf(this.a), (Iterable) C0128b4.l().m().d)).toString();
        } catch (Throwable unused) {
            return null;
        }
    }
}
