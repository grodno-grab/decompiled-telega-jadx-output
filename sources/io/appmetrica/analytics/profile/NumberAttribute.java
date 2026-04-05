package io.appmetrica.analytics.profile;

import io.appmetrica.analytics.impl.Bi;
import io.appmetrica.analytics.impl.C0241fe;
import io.appmetrica.analytics.impl.C0410m4;
import io.appmetrica.analytics.impl.C0517qb;
import io.appmetrica.analytics.impl.C0559s4;
import io.appmetrica.analytics.impl.C0586t6;
import io.appmetrica.analytics.impl.Gb;
import io.appmetrica.analytics.impl.InterfaceC0225eo;
import io.appmetrica.analytics.impl.Xk;

/* JADX INFO: loaded from: classes4.dex */
public final class NumberAttribute {
    private final C0586t6 a;

    NumberAttribute(String str, C0517qb c0517qb, Gb gb) {
        this.a = new C0586t6(str, c0517qb, gb);
    }

    public UserProfileUpdate<? extends InterfaceC0225eo> withValue(double d) {
        return new UserProfileUpdate<>(new C0241fe(this.a.c, d, new C0517qb(), new C0559s4(new Gb(new C0410m4(100)))));
    }

    public UserProfileUpdate<? extends InterfaceC0225eo> withValueIfUndefined(double d) {
        return new UserProfileUpdate<>(new C0241fe(this.a.c, d, new C0517qb(), new Xk(new Gb(new C0410m4(100)))));
    }

    public UserProfileUpdate<? extends InterfaceC0225eo> withValueReset() {
        return new UserProfileUpdate<>(new Bi(1, this.a.c, new C0517qb(), new Gb(new C0410m4(100))));
    }
}
