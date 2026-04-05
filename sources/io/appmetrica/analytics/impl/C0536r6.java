package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.StringUtils;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.StringsKt;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.r6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0536r6 implements Cf {
    public static final C0512q6 b = new C0512q6();
    public final Cf a;

    /* JADX WARN: Multi-variable type inference failed */
    public C0536r6() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // io.appmetrica.analytics.impl.Cf
    public final String a() {
        return this.a.a();
    }

    public final boolean b() {
        try {
            String strA = this.a.a();
            if (strA != null && strA.length() > 0) {
                return !StringsKt.contains$default((CharSequence) strA, (CharSequence) StringUtils.PROCESS_POSTFIX_DELIMITER, false, 2, (Object) null);
            }
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }

    public C0536r6(Cf cf) {
        this.a = cf;
    }

    public final boolean a(String str) {
        try {
            String strA = this.a.a();
            if (strA == null || strA.length() <= 0) {
                return false;
            }
            StringBuilder sb = new StringBuilder(StringUtils.PROCESS_POSTFIX_DELIMITER);
            sb.append(str);
            return StringsKt.endsWith$default(strA, sb.toString(), false, 2, (Object) null);
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C0536r6(Cf cf, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            b.getClass();
            cf = C0512q6.a();
        }
        this(cf);
    }
}
