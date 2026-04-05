package j$.time.format;

import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
final class r implements InterfaceC0796f {
    private final j$.time.temporal.p a;
    private final TextStyle b;
    private final C c;
    private volatile j d;

    r(j$.time.temporal.p pVar, TextStyle textStyle, C c) {
        this.a = pVar;
        this.b = textStyle;
        this.c = c;
    }

    @Override // j$.time.format.InterfaceC0796f
    public final boolean q(z zVar, StringBuilder sb) {
        String strE;
        Long lE = zVar.e(this.a);
        if (lE == null) {
            return false;
        }
        j$.time.chrono.k kVar = (j$.time.chrono.k) zVar.d().c(j$.time.temporal.q.a());
        if (kVar == null || kVar == j$.time.chrono.r.d) {
            strE = this.c.e(this.a, lE.longValue(), this.b, zVar.c());
        } else {
            strE = this.c.d(kVar, this.a, lE.longValue(), this.b, zVar.c());
        }
        if (strE != null) {
            sb.append(strE);
            return true;
        }
        if (this.d == null) {
            this.d = new j(this.a, 1, 19, G.NORMAL);
        }
        return this.d.q(zVar, sb);
    }

    @Override // j$.time.format.InterfaceC0796f
    public final int s(w wVar, CharSequence charSequence, int i) {
        Iterator itG;
        int length = charSequence.length();
        if (i < 0 || i > length) {
            throw new IndexOutOfBoundsException();
        }
        TextStyle textStyle = wVar.l() ? this.b : null;
        j$.time.chrono.k kVarH = wVar.h();
        C c = this.c;
        j$.time.temporal.p pVar = this.a;
        if (kVarH == null || kVarH == j$.time.chrono.r.d) {
            itG = c.g(pVar, textStyle, wVar.i());
        } else {
            itG = c.f(kVarH, pVar, textStyle, wVar.i());
        }
        if (itG != null) {
            while (itG.hasNext()) {
                Map.Entry entry = (Map.Entry) itG.next();
                String str = (String) entry.getKey();
                if (wVar.s(str, 0, charSequence, i, str.length())) {
                    return wVar.o(this.a, ((Long) entry.getValue()).longValue(), i, str.length() + i);
                }
            }
            if (pVar == j$.time.temporal.a.ERA && !wVar.l()) {
                Iterator it = kVarH.C().iterator();
                while (it.hasNext()) {
                    String string = ((j$.time.chrono.l) it.next()).toString();
                    if (wVar.s(string, 0, charSequence, i, string.length())) {
                        return wVar.o(this.a, r1.q(), i, string.length() + i);
                    }
                }
            }
            if (wVar.l()) {
                return ~i;
            }
        }
        if (this.d == null) {
            this.d = new j(this.a, 1, 19, G.NORMAL);
        }
        return this.d.s(wVar, charSequence, i);
    }

    public final String toString() {
        TextStyle textStyle = TextStyle.FULL;
        j$.time.temporal.p pVar = this.a;
        TextStyle textStyle2 = this.b;
        if (textStyle2 == textStyle) {
            return "Text(" + pVar + ")";
        }
        return "Text(" + pVar + StringUtils.COMMA + textStyle2 + ")";
    }
}
