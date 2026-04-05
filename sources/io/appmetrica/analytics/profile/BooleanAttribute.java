package io.appmetrica.analytics.profile;

import io.appmetrica.analytics.impl.Bi;
import io.appmetrica.analytics.impl.C0559s4;
import io.appmetrica.analytics.impl.C0586t6;
import io.appmetrica.analytics.impl.InterfaceC0225eo;
import io.appmetrica.analytics.impl.InterfaceC0332j2;
import io.appmetrica.analytics.impl.X2;
import io.appmetrica.analytics.impl.Xk;
import io.appmetrica.analytics.impl.so;

/* JADX INFO: loaded from: classes4.dex */
public class BooleanAttribute {
    private final C0586t6 a;

    BooleanAttribute(String str, so soVar, InterfaceC0332j2 interfaceC0332j2) {
        this.a = new C0586t6(str, soVar, interfaceC0332j2);
    }

    public UserProfileUpdate<? extends InterfaceC0225eo> withValue(boolean z) {
        C0586t6 c0586t6 = this.a;
        return new UserProfileUpdate<>(new X2(c0586t6.c, z, c0586t6.a, new C0559s4(c0586t6.b)));
    }

    public UserProfileUpdate<? extends InterfaceC0225eo> withValueIfUndefined(boolean z) {
        C0586t6 c0586t6 = this.a;
        return new UserProfileUpdate<>(new X2(c0586t6.c, z, c0586t6.a, new Xk(c0586t6.b)));
    }

    public UserProfileUpdate<? extends InterfaceC0225eo> withValueReset() {
        C0586t6 c0586t6 = this.a;
        return new UserProfileUpdate<>(new Bi(3, c0586t6.c, c0586t6.a, c0586t6.b));
    }
}
