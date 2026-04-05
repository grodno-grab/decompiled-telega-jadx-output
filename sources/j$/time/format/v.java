package j$.time.format;

import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Objects;

/* JADX INFO: loaded from: classes7.dex */
public final class v {
    private static final C0791a h = new C0791a();
    private static final HashMap i;
    private v a;
    private final v b;
    private final ArrayList c;
    private final boolean d;
    private int e;
    private char f;
    private int g;

    static {
        HashMap map = new HashMap();
        i = map;
        map.put('G', j$.time.temporal.a.ERA);
        map.put('y', j$.time.temporal.a.YEAR_OF_ERA);
        map.put('u', j$.time.temporal.a.YEAR);
        j$.time.temporal.p pVar = j$.time.temporal.i.a;
        map.put('Q', pVar);
        map.put('q', pVar);
        j$.time.temporal.a aVar = j$.time.temporal.a.MONTH_OF_YEAR;
        map.put('M', aVar);
        map.put('L', aVar);
        map.put('D', j$.time.temporal.a.DAY_OF_YEAR);
        map.put('d', j$.time.temporal.a.DAY_OF_MONTH);
        map.put('F', j$.time.temporal.a.ALIGNED_DAY_OF_WEEK_IN_MONTH);
        j$.time.temporal.a aVar2 = j$.time.temporal.a.DAY_OF_WEEK;
        map.put('E', aVar2);
        map.put('c', aVar2);
        map.put('e', aVar2);
        map.put('a', j$.time.temporal.a.AMPM_OF_DAY);
        map.put('H', j$.time.temporal.a.HOUR_OF_DAY);
        map.put('k', j$.time.temporal.a.CLOCK_HOUR_OF_DAY);
        map.put('K', j$.time.temporal.a.HOUR_OF_AMPM);
        map.put('h', j$.time.temporal.a.CLOCK_HOUR_OF_AMPM);
        map.put('m', j$.time.temporal.a.MINUTE_OF_HOUR);
        map.put('s', j$.time.temporal.a.SECOND_OF_MINUTE);
        j$.time.temporal.a aVar3 = j$.time.temporal.a.NANO_OF_SECOND;
        map.put('S', aVar3);
        map.put('A', j$.time.temporal.a.MILLI_OF_DAY);
        map.put('n', aVar3);
        map.put('N', j$.time.temporal.a.NANO_OF_DAY);
        map.put('g', j$.time.temporal.k.a);
    }

    public v() {
        this.a = this;
        this.c = new ArrayList();
        this.g = -1;
        this.b = null;
        this.d = false;
    }

    private v(v vVar) {
        this.a = this;
        this.c = new ArrayList();
        this.g = -1;
        this.b = vVar;
        this.d = true;
    }

    public final void v() {
        d(q.SENSITIVE);
    }

    public final void u() {
        d(q.INSENSITIVE);
    }

    public final void x() {
        d(q.STRICT);
    }

    public final void w() {
        d(q.LENIENT);
    }

    public final void n(j$.time.temporal.p pVar) {
        m(new j(pVar, 1, 19, G.NORMAL));
    }

    public final void o(j$.time.temporal.p pVar, int i2) {
        Objects.requireNonNull(pVar, "field");
        if (i2 < 1 || i2 > 19) {
            throw new IllegalArgumentException("The width must be from 1 to 19 inclusive but was " + i2);
        }
        m(new j(pVar, i2, i2, G.NOT_NEGATIVE));
    }

    public final void p(j$.time.temporal.p pVar, int i2, int i3, G g) {
        if (i2 == i3 && g == G.NOT_NEGATIVE) {
            o(pVar, i3);
            return;
        }
        Objects.requireNonNull(pVar, "field");
        Objects.requireNonNull(g, "signStyle");
        if (i2 < 1 || i2 > 19) {
            throw new IllegalArgumentException("The minimum width must be from 1 to 19 inclusive but was " + i2);
        }
        if (i3 < 1 || i3 > 19) {
            throw new IllegalArgumentException("The maximum width must be from 1 to 19 inclusive but was " + i3);
        }
        if (i3 < i2) {
            throw new IllegalArgumentException("The maximum width must exceed or equal the minimum width but " + i3 + " < " + i2);
        }
        m(new j(pVar, i2, i3, g));
    }

    private void m(j jVar) {
        j jVarE;
        v vVar = this.a;
        int i2 = vVar.g;
        if (i2 >= 0) {
            j jVar2 = (j) vVar.c.get(i2);
            int i3 = jVar.b;
            int i4 = jVar.c;
            if (i3 == i4 && jVar.d == G.NOT_NEGATIVE) {
                jVarE = jVar2.f(i4);
                d(jVar.e());
                this.a.g = i2;
            } else {
                jVarE = jVar2.e();
                this.a.g = d(jVar);
            }
            this.a.c.set(i2, jVarE);
            return;
        }
        vVar.g = d(jVar);
    }

    public final void b(j$.time.temporal.a aVar, int i2, int i3, boolean z) {
        if (i2 == i3 && !z) {
            m(new C0797g(aVar, i2, i3, z));
        } else {
            d(new C0797g(aVar, i2, i3, z));
        }
    }

    public final void l(j$.time.temporal.p pVar, TextStyle textStyle) {
        Objects.requireNonNull(pVar, "field");
        Objects.requireNonNull(textStyle, "textStyle");
        d(new r(pVar, textStyle, C.c()));
    }

    public final void k(j$.time.temporal.a aVar, HashMap map) {
        Objects.requireNonNull(aVar, "field");
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        TextStyle textStyle = TextStyle.FULL;
        d(new r(aVar, textStyle, new C0792b(new B(Collections.singletonMap(textStyle, linkedHashMap)))));
    }

    public final void c() {
        d(new C0798h());
    }

    public final void i() {
        d(k.e);
    }

    public final void h(String str, String str2) {
        d(new k(str, str2));
    }

    public final void g(TextStyle textStyle) {
        Objects.requireNonNull(textStyle, "style");
        if (textStyle != TextStyle.FULL && textStyle != TextStyle.SHORT) {
            throw new IllegalArgumentException("Style must be either full or short");
        }
        d(new i(textStyle, 0));
    }

    public final void q() {
        d(new t(h, "ZoneRegionId()"));
    }

    public final void r(TextStyle textStyle) {
        d(new u(textStyle, false));
    }

    public final void e(char c) {
        d(new C0794d(c));
    }

    public final void f(String str) {
        Objects.requireNonNull(str, "literal");
        if (str.isEmpty()) {
            return;
        }
        if (str.length() == 1) {
            d(new C0794d(str.charAt(0)));
        } else {
            d(new i(str, 1));
        }
    }

    public final void a(DateTimeFormatter dateTimeFormatter) {
        Objects.requireNonNull(dateTimeFormatter, "formatter");
        d(dateTimeFormatter.f());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01ad A[FALL_THROUGH] */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x044c  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x0465 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void j(java.lang.String r17) {
        /*
            Method dump skipped, instruction units count: 1246
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j$.time.format.v.j(java.lang.String):void");
    }

    public final void t() {
        v vVar = this.a;
        vVar.g = -1;
        this.a = new v(vVar);
    }

    public final void s() {
        v vVar = this.a;
        if (vVar.b == null) {
            throw new IllegalStateException("Cannot call optionalEnd() as there was no previous call to optionalStart()");
        }
        if (vVar.c.size() > 0) {
            v vVar2 = this.a;
            C0795e c0795e = new C0795e(vVar2.c, vVar2.d);
            this.a = this.a.b;
            d(c0795e);
            return;
        }
        this.a = this.a.b;
    }

    private int d(InterfaceC0796f interfaceC0796f) {
        Objects.requireNonNull(interfaceC0796f, "pp");
        v vVar = this.a;
        int i2 = vVar.e;
        if (i2 > 0) {
            l lVar = new l(interfaceC0796f, i2, vVar.f);
            vVar.e = 0;
            vVar.f = (char) 0;
            interfaceC0796f = lVar;
        }
        vVar.c.add(interfaceC0796f);
        this.a.g = -1;
        return r5.c.size() - 1;
    }

    public final DateTimeFormatter z(Locale locale) {
        return A(locale, F.SMART, null);
    }

    final DateTimeFormatter y(F f, j$.time.chrono.r rVar) {
        return A(Locale.getDefault(), f, rVar);
    }

    private DateTimeFormatter A(Locale locale, F f, j$.time.chrono.r rVar) {
        Objects.requireNonNull(locale, CommonUrlParts.LOCALE);
        while (this.a.b != null) {
            s();
        }
        C0795e c0795e = new C0795e(this.c, false);
        D d = D.a;
        return new DateTimeFormatter(c0795e, locale, f, rVar);
    }
}
