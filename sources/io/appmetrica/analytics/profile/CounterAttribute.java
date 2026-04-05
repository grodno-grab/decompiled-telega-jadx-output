package io.appmetrica.analytics.profile;

import io.appmetrica.analytics.impl.C0517qb;
import io.appmetrica.analytics.impl.C0586t6;
import io.appmetrica.analytics.impl.Gb;
import io.appmetrica.analytics.impl.InterfaceC0225eo;
import io.appmetrica.analytics.impl.Q5;

/* JADX INFO: loaded from: classes4.dex */
public final class CounterAttribute {
    private final C0586t6 a;

    CounterAttribute(String str, C0517qb c0517qb, Gb gb) {
        this.a = new C0586t6(str, c0517qb, gb);
    }

    public UserProfileUpdate<? extends InterfaceC0225eo> withDelta(double d) {
        return new UserProfileUpdate<>(new Q5(this.a.c, d));
    }
}
