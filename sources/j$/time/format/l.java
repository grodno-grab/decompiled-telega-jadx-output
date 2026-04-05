package j$.time.format;

import io.appmetrica.analytics.coreutils.internal.StringUtils;
import j$.time.DateTimeException;

/* JADX INFO: loaded from: classes7.dex */
final class l implements InterfaceC0796f {
    private final InterfaceC0796f a;
    private final int b;
    private final char c;

    l(InterfaceC0796f interfaceC0796f, int i, char c) {
        this.a = interfaceC0796f;
        this.b = i;
        this.c = c;
    }

    @Override // j$.time.format.InterfaceC0796f
    public final boolean q(z zVar, StringBuilder sb) {
        int length = sb.length();
        if (!this.a.q(zVar, sb)) {
            return false;
        }
        int length2 = sb.length() - length;
        int i = this.b;
        if (length2 <= i) {
            for (int i2 = 0; i2 < i - length2; i2++) {
                sb.insert(length, this.c);
            }
            return true;
        }
        throw new DateTimeException("Cannot print as output of " + length2 + " characters exceeds pad width of " + i);
    }

    @Override // j$.time.format.InterfaceC0796f
    public final int s(w wVar, CharSequence charSequence, int i) {
        boolean zL = wVar.l();
        if (i > charSequence.length()) {
            throw new IndexOutOfBoundsException();
        }
        if (i == charSequence.length()) {
            return ~i;
        }
        int length = this.b + i;
        if (length > charSequence.length()) {
            if (zL) {
                return ~i;
            }
            length = charSequence.length();
        }
        int i2 = i;
        while (i2 < length && wVar.b(charSequence.charAt(i2), this.c)) {
            i2++;
        }
        int iS = this.a.s(wVar, charSequence.subSequence(0, length), i2);
        return (iS == length || !zL) ? iS : ~(i + i2);
    }

    public final String toString() {
        String str;
        char c = this.c;
        if (c == ' ') {
            str = ")";
        } else {
            str = ",'" + c + "')";
        }
        return "Pad(" + this.a + StringUtils.COMMA + this.b + str;
    }
}
