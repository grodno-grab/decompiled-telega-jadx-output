package j$.time.format;

import j$.time.DateTimeException;
import j$.time.ZoneId;
import j$.time.ZoneOffset;
import java.text.ParsePosition;
import java.util.AbstractMap;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
class t implements InterfaceC0796f {
    private static volatile AbstractMap.SimpleImmutableEntry c;
    private static volatile AbstractMap.SimpleImmutableEntry d;
    private final j$.time.temporal.r a;
    private final String b;

    t(j$.time.temporal.r rVar, String str) {
        this.a = rVar;
        this.b = str;
    }

    @Override // j$.time.format.InterfaceC0796f
    public boolean q(z zVar, StringBuilder sb) {
        ZoneId zoneId = (ZoneId) zVar.f(this.a);
        if (zoneId == null) {
            return false;
        }
        sb.append(zoneId.getId());
        return true;
    }

    protected n a(w wVar) {
        Set setA = j$.time.zone.i.a();
        int size = setA.size();
        AbstractMap.SimpleImmutableEntry simpleImmutableEntry = wVar.k() ? c : d;
        if (simpleImmutableEntry == null || ((Integer) simpleImmutableEntry.getKey()).intValue() != size) {
            synchronized (this) {
                try {
                    simpleImmutableEntry = wVar.k() ? c : d;
                    if (simpleImmutableEntry == null || ((Integer) simpleImmutableEntry.getKey()).intValue() != size) {
                        simpleImmutableEntry = new AbstractMap.SimpleImmutableEntry(Integer.valueOf(size), n.g(setA, wVar));
                        if (wVar.k()) {
                            c = simpleImmutableEntry;
                        } else {
                            d = simpleImmutableEntry;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return (n) simpleImmutableEntry.getValue();
    }

    @Override // j$.time.format.InterfaceC0796f
    public final int s(w wVar, CharSequence charSequence, int i) {
        int i2;
        int length = charSequence.length();
        if (i > length) {
            throw new IndexOutOfBoundsException();
        }
        if (i == length) {
            return ~i;
        }
        char cCharAt = charSequence.charAt(i);
        if (cCharAt == '+' || cCharAt == '-') {
            return b(wVar, charSequence, i, i, k.e);
        }
        int i3 = i + 2;
        if (length >= i3) {
            char cCharAt2 = charSequence.charAt(i + 1);
            if (wVar.b(cCharAt, 'U') && wVar.b(cCharAt2, 'T')) {
                int i4 = i + 3;
                if (length >= i4 && wVar.b(charSequence.charAt(i3), 'C')) {
                    return b(wVar, charSequence, i, i4, k.f);
                }
                return b(wVar, charSequence, i, i3, k.f);
            }
            if (wVar.b(cCharAt, 'G') && length >= (i2 = i + 3) && wVar.b(cCharAt2, 'M') && wVar.b(charSequence.charAt(i3), 'T')) {
                int i5 = i + 4;
                if (length >= i5 && wVar.b(charSequence.charAt(i2), '0')) {
                    wVar.n(ZoneId.of("GMT0"));
                    return i5;
                }
                return b(wVar, charSequence, i, i2, k.f);
            }
        }
        n nVarA = a(wVar);
        ParsePosition parsePosition = new ParsePosition(i);
        String strD = nVarA.d(charSequence, parsePosition);
        if (strD == null) {
            if (!wVar.b(cCharAt, 'Z')) {
                return ~i;
            }
            wVar.n(ZoneOffset.UTC);
            return i + 1;
        }
        wVar.n(ZoneId.of(strD));
        return parsePosition.getIndex();
    }

    private static int b(w wVar, CharSequence charSequence, int i, int i2, k kVar) {
        String upperCase = charSequence.subSequence(i, i2).toString().toUpperCase();
        if (i2 >= charSequence.length()) {
            wVar.n(ZoneId.of(upperCase));
            return i2;
        }
        if (charSequence.charAt(i2) == '0' || wVar.b(charSequence.charAt(i2), 'Z')) {
            wVar.n(ZoneId.of(upperCase));
            return i2;
        }
        w wVarD = wVar.d();
        int iS = kVar.s(wVarD, charSequence, i2);
        try {
            if (iS < 0) {
                if (kVar == k.e) {
                    return ~i;
                }
                wVar.n(ZoneId.of(upperCase));
                return i2;
            }
            wVar.n(ZoneId.K(upperCase, ZoneOffset.h0((int) wVarD.j(j$.time.temporal.a.OFFSET_SECONDS).longValue())));
            return iS;
        } catch (DateTimeException unused) {
            return ~i;
        }
    }

    public final String toString() {
        return this.b;
    }
}
