package io.appmetrica.analytics.impl;

import android.content.Context;
import java.io.File;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.qe, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0520qe implements I6 {
    public final File a;
    public final Jg b;

    public C0520qe(File file, Jg jg) {
        this.a = file;
        this.b = jg;
    }

    @Override // io.appmetrica.analytics.impl.I6
    public final File a(Context context, String str) {
        return new File(this.a, this.b.a(str));
    }
}
