package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.control.Toggle;
import io.appmetrica.analytics.coreutils.internal.toggle.ConjunctiveCompositeThreadSafeToggle;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes4.dex */
public final class Kn {
    public final E3 a;
    public final Do b;
    public final ConjunctiveCompositeThreadSafeToggle c;

    public Kn(Toggle toggle) {
        E3 e3 = new E3(C0441na.k().y());
        this.a = e3;
        Do r1 = new Do();
        this.b = r1;
        this.c = new ConjunctiveCompositeThreadSafeToggle(CollectionsKt.listOf((Object[]) new Toggle[]{e3, r1, toggle == null ? new vo() : toggle}), "loc-def");
    }
}
