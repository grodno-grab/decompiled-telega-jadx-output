package io.appmetrica.analytics.profile;

import io.appmetrica.analytics.impl.C0106a8;
import io.appmetrica.analytics.impl.C0410m4;
import io.appmetrica.analytics.impl.C0559s4;
import io.appmetrica.analytics.impl.C0586t6;
import io.appmetrica.analytics.impl.Gb;
import io.appmetrica.analytics.impl.InterfaceC0225eo;
import io.appmetrica.analytics.impl.Wm;
import io.appmetrica.analytics.impl.Xm;
import io.appmetrica.analytics.impl.Yk;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public class FirstPartyDataTelegramLoginSha256Attribute {
    private final C0586t6 a = new C0586t6("appmetrica_1pd_telegram_sha256", new C0106a8(), new Gb(new C0410m4(100)));
    private final Yk b;

    FirstPartyDataTelegramLoginSha256Attribute(Yk yk) {
        this.b = yk;
    }

    public UserProfileUpdate<? extends InterfaceC0225eo> withTelegramLoginValues(String... strArr) {
        return withTelegramLoginValues(Arrays.asList(strArr));
    }

    public UserProfileUpdate<? extends InterfaceC0225eo> withTelegramLoginValues(Iterable<String> iterable) {
        String str = this.a.c;
        ArrayList arrayListA = this.b.a(iterable);
        Xm xm = new Xm(200, "First party data telegram logins attribute", PublicLogger.getAnonymousInstance());
        C0586t6 c0586t6 = this.a;
        return new UserProfileUpdate<>(new Wm(str, arrayListA, 10, xm, c0586t6.a, new C0559s4(c0586t6.b)));
    }
}
