package io.appmetrica.analytics.profile;

import io.appmetrica.analytics.impl.Bi;
import io.appmetrica.analytics.impl.C0559s4;
import io.appmetrica.analytics.impl.C0586t6;
import io.appmetrica.analytics.impl.InterfaceC0225eo;
import io.appmetrica.analytics.impl.InterfaceC0332j2;
import io.appmetrica.analytics.impl.Ln;
import io.appmetrica.analytics.impl.Xk;
import io.appmetrica.analytics.impl.Xm;
import io.appmetrica.analytics.impl.Ym;
import io.appmetrica.analytics.impl.so;

/* JADX INFO: loaded from: classes4.dex */
public class StringAttribute {
    private final Ln a;
    private final C0586t6 b;

    StringAttribute(String str, Xm xm, so soVar, InterfaceC0332j2 interfaceC0332j2) {
        this.b = new C0586t6(str, soVar, interfaceC0332j2);
        this.a = xm;
    }

    public UserProfileUpdate<? extends InterfaceC0225eo> withValue(String str) {
        C0586t6 c0586t6 = this.b;
        return new UserProfileUpdate<>(new Ym(c0586t6.c, str, this.a, c0586t6.a, new C0559s4(c0586t6.b)));
    }

    public UserProfileUpdate<? extends InterfaceC0225eo> withValueIfUndefined(String str) {
        C0586t6 c0586t6 = this.b;
        return new UserProfileUpdate<>(new Ym(c0586t6.c, str, this.a, c0586t6.a, new Xk(c0586t6.b)));
    }

    public UserProfileUpdate<? extends InterfaceC0225eo> withValueReset() {
        C0586t6 c0586t6 = this.b;
        return new UserProfileUpdate<>(new Bi(0, c0586t6.c, c0586t6.a, c0586t6.b));
    }
}
