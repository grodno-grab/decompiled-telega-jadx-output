package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class Zh implements Runnable {
    public final /* synthetic */ List a;
    public final /* synthetic */ C0271gi b;

    public Zh(C0271gi c0271gi, List list) {
        this.b = c0271gi;
        this.a = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0271gi c0271gi = this.b;
        C0271gi.a(c0271gi.a, c0271gi.d, c0271gi.e).reportAnr(CollectionUtils.getMapFromList(this.a));
    }
}
