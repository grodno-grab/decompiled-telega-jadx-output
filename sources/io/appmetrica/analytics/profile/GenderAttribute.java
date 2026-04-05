package io.appmetrica.analytics.profile;

import io.appmetrica.analytics.impl.Bi;
import io.appmetrica.analytics.impl.C0106a8;
import io.appmetrica.analytics.impl.C0559s4;
import io.appmetrica.analytics.impl.C0586t6;
import io.appmetrica.analytics.impl.C0726yl;
import io.appmetrica.analytics.impl.InterfaceC0225eo;
import io.appmetrica.analytics.impl.Xk;
import io.appmetrica.analytics.impl.Ym;
import io.appmetrica.analytics.impl.Z7;

/* JADX INFO: loaded from: classes4.dex */
public class GenderAttribute {
    private final C0586t6 a = new C0586t6("appmetrica_gender", new C0106a8(), new C0726yl());

    public enum Gender {
        MALE("M"),
        FEMALE("F"),
        OTHER("O");

        private final String a;

        Gender(String str) {
            this.a = str;
        }

        public String getStringValue() {
            return this.a;
        }
    }

    GenderAttribute() {
    }

    public UserProfileUpdate<? extends InterfaceC0225eo> withValue(Gender gender) {
        String str = this.a.c;
        String stringValue = gender.getStringValue();
        Z7 z7 = new Z7();
        C0586t6 c0586t6 = this.a;
        return new UserProfileUpdate<>(new Ym(str, stringValue, z7, c0586t6.a, new C0559s4(c0586t6.b)));
    }

    public UserProfileUpdate<? extends InterfaceC0225eo> withValueIfUndefined(Gender gender) {
        String str = this.a.c;
        String stringValue = gender.getStringValue();
        Z7 z7 = new Z7();
        C0586t6 c0586t6 = this.a;
        return new UserProfileUpdate<>(new Ym(str, stringValue, z7, c0586t6.a, new Xk(c0586t6.b)));
    }

    public UserProfileUpdate<? extends InterfaceC0225eo> withValueReset() {
        C0586t6 c0586t6 = this.a;
        return new UserProfileUpdate<>(new Bi(0, c0586t6.c, c0586t6.a, c0586t6.b));
    }
}
