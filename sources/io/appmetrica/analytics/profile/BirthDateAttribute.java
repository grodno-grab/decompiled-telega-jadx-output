package io.appmetrica.analytics.profile;

import io.appmetrica.analytics.impl.Bi;
import io.appmetrica.analytics.impl.C0106a8;
import io.appmetrica.analytics.impl.C0559s4;
import io.appmetrica.analytics.impl.C0586t6;
import io.appmetrica.analytics.impl.C0726yl;
import io.appmetrica.analytics.impl.InterfaceC0225eo;
import io.appmetrica.analytics.impl.J2;
import io.appmetrica.analytics.impl.Xk;
import io.appmetrica.analytics.impl.Ym;
import io.appmetrica.analytics.impl.Z7;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public class BirthDateAttribute {
    private final C0586t6 a = new C0586t6("appmetrica_birth_date", new C0106a8(), new C0726yl());

    BirthDateAttribute() {
    }

    final UserProfileUpdate a(Calendar calendar, String str, J2 j2) {
        return new UserProfileUpdate(new Ym(this.a.c, new SimpleDateFormat(str).format(calendar.getTime()), new Z7(), new C0106a8(), j2));
    }

    public UserProfileUpdate<? extends InterfaceC0225eo> withAge(int i) {
        int i2 = Calendar.getInstance(Locale.US).get(1) - i;
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.set(1, i2);
        return a(gregorianCalendar, "yyyy", new C0559s4(this.a.b));
    }

    public UserProfileUpdate<? extends InterfaceC0225eo> withAgeIfUndefined(int i) {
        int i2 = Calendar.getInstance(Locale.US).get(1) - i;
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.set(1, i2);
        return a(gregorianCalendar, "yyyy", new Xk(this.a.b));
    }

    public UserProfileUpdate<? extends InterfaceC0225eo> withBirthDate(Calendar calendar) {
        return a(calendar, "yyyy-MM-dd", new C0559s4(this.a.b));
    }

    public UserProfileUpdate<? extends InterfaceC0225eo> withBirthDateIfUndefined(Calendar calendar) {
        return a(calendar, "yyyy-MM-dd", new Xk(this.a.b));
    }

    public UserProfileUpdate<? extends InterfaceC0225eo> withValueReset() {
        return new UserProfileUpdate<>(new Bi(0, this.a.c, new C0106a8(), new C0726yl()));
    }

    public UserProfileUpdate<? extends InterfaceC0225eo> withBirthDate(int i) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.set(1, i);
        return a(gregorianCalendar, "yyyy", new C0559s4(this.a.b));
    }

    public UserProfileUpdate<? extends InterfaceC0225eo> withBirthDateIfUndefined(int i) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.set(1, i);
        return a(gregorianCalendar, "yyyy", new Xk(this.a.b));
    }

    public UserProfileUpdate<? extends InterfaceC0225eo> withBirthDate(int i, int i2) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.set(1, i);
        gregorianCalendar.set(2, i2 - 1);
        gregorianCalendar.set(5, 1);
        return a(gregorianCalendar, "yyyy-MM", new C0559s4(this.a.b));
    }

    public UserProfileUpdate<? extends InterfaceC0225eo> withBirthDateIfUndefined(int i, int i2) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.set(1, i);
        gregorianCalendar.set(2, i2 - 1);
        gregorianCalendar.set(5, 1);
        return a(gregorianCalendar, "yyyy-MM", new Xk(this.a.b));
    }

    public UserProfileUpdate<? extends InterfaceC0225eo> withBirthDate(int i, int i2, int i3) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.set(1, i);
        gregorianCalendar.set(2, i2 - 1);
        gregorianCalendar.set(5, i3);
        return a(gregorianCalendar, "yyyy-MM-dd", new C0559s4(this.a.b));
    }

    public UserProfileUpdate<? extends InterfaceC0225eo> withBirthDateIfUndefined(int i, int i2, int i3) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        gregorianCalendar.set(1, i);
        gregorianCalendar.set(2, i2 - 1);
        gregorianCalendar.set(5, i3);
        return a(gregorianCalendar, "yyyy-MM-dd", new Xk(this.a.b));
    }
}
