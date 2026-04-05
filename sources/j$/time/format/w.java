package j$.time.format;

import j$.time.ZoneId;
import j$.time.temporal.TemporalAccessor;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Objects;

/* JADX INFO: loaded from: classes7.dex */
final class w {
    private DateTimeFormatter a;
    private boolean b = true;
    private boolean c = true;
    private final ArrayList d;
    private ArrayList e;

    w(DateTimeFormatter dateTimeFormatter) {
        ArrayList arrayList = new ArrayList();
        this.d = arrayList;
        this.e = null;
        this.a = dateTimeFormatter;
        arrayList.add(new E());
    }

    final w d() {
        w wVar = new w(this.a);
        wVar.b = this.b;
        wVar.c = this.c;
        return wVar;
    }

    final Locale i() {
        return this.a.c();
    }

    final D g() {
        return this.a.b();
    }

    final j$.time.chrono.k h() {
        j$.time.chrono.k kVar = e().c;
        if (kVar != null) {
            return kVar;
        }
        j$.time.chrono.k kVarA = this.a.a();
        return kVarA == null ? j$.time.chrono.r.d : kVarA;
    }

    final boolean b(char c, char c2) {
        if (this.b) {
            return c == c2;
        }
        return c(c, c2);
    }

    final boolean k() {
        return this.b;
    }

    final void m(boolean z) {
        this.b = z;
    }

    final boolean s(CharSequence charSequence, int i, CharSequence charSequence2, int i2, int i3) {
        if (i + i3 > charSequence.length() || i2 + i3 > charSequence2.length()) {
            return false;
        }
        if (this.b) {
            for (int i4 = 0; i4 < i3; i4++) {
                if (charSequence.charAt(i + i4) != charSequence2.charAt(i2 + i4)) {
                    return false;
                }
            }
            return true;
        }
        for (int i5 = 0; i5 < i3; i5++) {
            char cCharAt = charSequence.charAt(i + i5);
            char cCharAt2 = charSequence2.charAt(i2 + i5);
            if (cCharAt != cCharAt2 && Character.toUpperCase(cCharAt) != Character.toUpperCase(cCharAt2) && Character.toLowerCase(cCharAt) != Character.toLowerCase(cCharAt2)) {
                return false;
            }
        }
        return true;
    }

    static boolean c(char c, char c2) {
        return c == c2 || Character.toUpperCase(c) == Character.toUpperCase(c2) || Character.toLowerCase(c) == Character.toLowerCase(c2);
    }

    final boolean l() {
        return this.c;
    }

    final void q(boolean z) {
        this.c = z;
    }

    final void r() {
        ArrayList arrayList = this.d;
        E e = e();
        e.getClass();
        E e2 = new E();
        e2.a.putAll(e.a);
        e2.b = e.b;
        e2.c = e.c;
        e2.d = e.d;
        arrayList.add(e2);
    }

    final void f(boolean z) {
        ArrayList arrayList = this.d;
        if (z) {
            arrayList.remove(arrayList.size() - 2);
        } else {
            arrayList.remove(arrayList.size() - 1);
        }
    }

    private E e() {
        return (E) this.d.get(r0.size() - 1);
    }

    final TemporalAccessor t(F f) {
        E e = e();
        e.c = h();
        ZoneId zoneId = e.b;
        if (zoneId == null) {
            this.a.getClass();
            zoneId = null;
        }
        e.b = zoneId;
        e.s(f);
        return e;
    }

    final Long j(j$.time.temporal.a aVar) {
        return (Long) e().a.get(aVar);
    }

    final int o(j$.time.temporal.p pVar, long j, int i, int i2) {
        Objects.requireNonNull(pVar, "field");
        Long l = (Long) e().a.put(pVar, Long.valueOf(j));
        return (l == null || l.longValue() == j) ? i2 : ~i;
    }

    final void a(o oVar) {
        if (this.e == null) {
            this.e = new ArrayList();
        }
        this.e.add(oVar);
    }

    final void n(ZoneId zoneId) {
        Objects.requireNonNull(zoneId, "zone");
        e().b = zoneId;
    }

    final void p() {
        e().d = true;
    }

    public final String toString() {
        return e().toString();
    }
}
