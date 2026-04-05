package io.appmetrica.analytics.impl;

import android.os.FileObserver;
import android.text.TextUtils;
import io.appmetrica.analytics.coreapi.internal.backport.Consumer;
import java.io.File;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.e6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class FileObserverC0207e6 extends FileObserver {
    public final Consumer a;
    public final File b;
    public final C0108aa c;

    public FileObserverC0207e6(File file, C0259g6 c0259g6, C0108aa c0108aa) {
        super(file.getAbsolutePath(), 8);
        this.a = c0259g6;
        this.b = file;
        this.c = c0108aa;
    }

    @Override // android.os.FileObserver
    public final void onEvent(int i, String str) {
        if (i != 8 || TextUtils.isEmpty(str)) {
            return;
        }
        Consumer consumer = this.a;
        C0108aa c0108aa = this.c;
        File file = this.b;
        c0108aa.getClass();
        consumer.consume(new File(file, str));
    }
}
