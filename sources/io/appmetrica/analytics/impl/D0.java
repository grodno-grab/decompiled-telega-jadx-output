package io.appmetrica.analytics.impl;

import android.content.Context;
import android.os.Handler;
import io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor;
import io.appmetrica.analytics.coreutils.internal.time.SystemTimeProvider;

/* JADX INFO: loaded from: classes4.dex */
public abstract class D0 {
    public static B6 a(Handler handler, C0 c0) {
        return new B6(handler, c0);
    }

    public static Bf a(Context context, B6 b6) {
        return new Bf(context, b6);
    }

    public static C0673wi a(Bf bf, Context context, ICommonExecutor iCommonExecutor) {
        C0481p0 c0481p0 = new C0481p0(context, iCommonExecutor);
        return new C0673wi(c0481p0, new Sn(new C0392lb()), new F4(bf), new Yj(context, c0481p0));
    }

    public static Ol a(Context context, C0673wi c0673wi, Ve ve, Handler handler) {
        return new Ol(c0673wi, new Wl(context, ve), handler);
    }

    public static C0346jg a(C0673wi c0673wi, Ve ve, Handler handler) {
        return new C0346jg(c0673wi, ve, handler, ve.s());
    }

    public static C0348ji a(Context context, Bf bf, C0673wi c0673wi, Handler handler, Ol ol) {
        return new C0348ji(context, bf, c0673wi, handler, ol);
    }

    public static C0163cd a(Context context) {
        return new C0163cd(C0128b4.l().c.a(), C0128b4.l().b(context), "client_modules", new SystemTimeProvider());
    }
}
