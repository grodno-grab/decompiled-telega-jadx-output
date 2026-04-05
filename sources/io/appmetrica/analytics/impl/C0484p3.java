package io.appmetrica.analytics.impl;

import android.content.ContentValues;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.p3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0484p3 implements InterfaceC0710y5 {
    @Override // io.appmetrica.analytics.impl.InterfaceC0710y5, kotlin.jvm.functions.Function1
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Map<String, String> invoke(ContentValues contentValues) {
        String asString = contentValues.getAsString("clids");
        HashMap mapC = AbstractC0264gb.c(asString);
        if (Fm.a(mapC)) {
            return mapC;
        }
        AbstractC0246fj.a("Passed clids (" + asString + ") are invalid.", new Object[0]);
        return null;
    }
}
