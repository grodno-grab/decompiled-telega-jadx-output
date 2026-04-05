package j$.time.format;

import io.appmetrica.analytics.coreutils.internal.StringUtils;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import j$.time.DayOfWeek;
import j$.time.temporal.TemporalUnit;
import java.util.Calendar;
import java.util.Locale;
import java.util.Objects;

/* JADX INFO: loaded from: classes7.dex */
final class s extends j {
    private char g;
    private int h;

    s(char c, int i, int i2, int i3, int i4) {
        super(null, i2, i3, G.NOT_NEGATIVE, i4);
        this.g = c;
        this.h = i;
    }

    @Override // j$.time.format.j
    final j e() {
        if (this.e == -1) {
            return this;
        }
        return new s(this.g, this.h, this.b, this.c, -1);
    }

    @Override // j$.time.format.j
    final j f(int i) {
        int i2 = this.e + i;
        return new s(this.g, this.h, this.b, this.c, i2);
    }

    @Override // j$.time.format.j, j$.time.format.InterfaceC0796f
    public final boolean q(z zVar, StringBuilder sb) {
        return g(zVar.c()).q(zVar, sb);
    }

    @Override // j$.time.format.j, j$.time.format.InterfaceC0796f
    public final int s(w wVar, CharSequence charSequence, int i) {
        return g(wVar.i()).s(wVar, charSequence, i);
    }

    private j g(Locale locale) {
        j$.time.temporal.p pVarI;
        TemporalUnit temporalUnit = j$.time.temporal.v.h;
        Objects.requireNonNull(locale, CommonUrlParts.LOCALE);
        j$.time.temporal.v vVarG = j$.time.temporal.v.g(DayOfWeek.SUNDAY.B(r7.getFirstDayOfWeek() - 1), Calendar.getInstance(new Locale(locale.getLanguage(), locale.getCountry())).getMinimalDaysInFirstWeek());
        char c = this.g;
        if (c == 'W') {
            pVarI = vVarG.i();
        } else {
            if (c == 'Y') {
                j$.time.temporal.p pVarH = vVarG.h();
                int i = this.h;
                if (i == 2) {
                    return new p(pVarH, p.h, this.e);
                }
                return new j(pVarH, i, 19, i < 4 ? G.NORMAL : G.EXCEEDS_PAD, this.e);
            }
            if (c == 'c' || c == 'e') {
                pVarI = vVarG.d();
            } else if (c == 'w') {
                pVarI = vVarG.j();
            } else {
                throw new IllegalStateException("unreachable");
            }
        }
        return new j(pVarI, this.b, this.c, G.NOT_NEGATIVE, this.e);
    }

    @Override // j$.time.format.j
    public final String toString() {
        StringBuilder sb = new StringBuilder(30);
        sb.append("Localized(");
        int i = this.h;
        char c = this.g;
        if (c != 'Y') {
            if (c == 'W') {
                sb.append("WeekOfMonth");
            } else if (c == 'c' || c == 'e') {
                sb.append("DayOfWeek");
            } else if (c == 'w') {
                sb.append("WeekOfWeekBasedYear");
            }
            sb.append(StringUtils.COMMA);
            sb.append(i);
        } else if (i == 1) {
            sb.append("WeekBasedYear");
        } else if (i == 2) {
            sb.append("ReducedValue(WeekBasedYear,2,2,2000-01-01)");
        } else {
            sb.append("WeekBasedYear,");
            sb.append(i);
            sb.append(",19,");
            sb.append(i < 4 ? G.NORMAL : G.EXCEEDS_PAD);
        }
        sb.append(")");
        return sb.toString();
    }
}
