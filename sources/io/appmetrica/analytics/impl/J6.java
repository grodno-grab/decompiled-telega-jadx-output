package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.annotations.DoNotInline;
import java.io.File;

/* JADX INFO: loaded from: classes4.dex */
@DoNotInline
public final class J6 implements I6 {
    private final Jg a;

    public J6(Jg jg) {
        this.a = jg;
    }

    @Override // io.appmetrica.analytics.impl.I6
    public File a(Context context, String str) {
        return new File(context.getNoBackupFilesDir(), this.a.a(str));
    }
}
