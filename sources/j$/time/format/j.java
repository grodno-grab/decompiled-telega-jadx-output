package j$.time.format;

import io.appmetrica.analytics.coreutils.internal.StringUtils;
import j$.time.DateTimeException;

/* JADX INFO: loaded from: classes7.dex */
class j implements InterfaceC0796f {
    static final long[] f = {0, 10, 100, 1000, 10000, 100000, 1000000, 10000000, 100000000, 1000000000, 10000000000L};
    final j$.time.temporal.p a;
    final int b;
    final int c;
    private final G d;
    final int e;

    long b(z zVar, long j) {
        return j;
    }

    j(j$.time.temporal.p pVar, int i, int i2, G g) {
        this.a = pVar;
        this.b = i;
        this.c = i2;
        this.d = g;
        this.e = 0;
    }

    protected j(j$.time.temporal.p pVar, int i, int i2, G g, int i3) {
        this.a = pVar;
        this.b = i;
        this.c = i2;
        this.d = g;
        this.e = i3;
    }

    j e() {
        if (this.e == -1) {
            return this;
        }
        return new j(this.a, this.b, this.c, this.d, -1);
    }

    j f(int i) {
        int i2 = this.e + i;
        return new j(this.a, this.b, this.c, this.d, i2);
    }

    @Override // j$.time.format.InterfaceC0796f
    public boolean q(z zVar, StringBuilder sb) {
        j$.time.temporal.p pVar = this.a;
        Long lE = zVar.e(pVar);
        if (lE == null) {
            return false;
        }
        long jB = b(zVar, lE.longValue());
        D dB = zVar.b();
        String string = jB == Long.MIN_VALUE ? "9223372036854775808" : Long.toString(Math.abs(jB));
        int length = string.length();
        int i = this.c;
        if (length > i) {
            throw new DateTimeException("Field " + pVar + " cannot be printed as the value " + jB + " exceeds the maximum print width of " + i);
        }
        dB.getClass();
        int i2 = this.b;
        G g = this.d;
        if (jB >= 0) {
            int i3 = AbstractC0793c.a[g.ordinal()];
            if (i3 != 1) {
                if (i3 == 2) {
                    sb.append('+');
                }
            } else if (i2 < 19 && jB >= f[i2]) {
                sb.append('+');
            }
        } else {
            int i4 = AbstractC0793c.a[g.ordinal()];
            if (i4 == 1 || i4 == 2 || i4 == 3) {
                sb.append('-');
            } else if (i4 == 4) {
                throw new DateTimeException("Field " + pVar + " cannot be printed as the value " + jB + " cannot be negative according to the SignStyle");
            }
        }
        for (int i5 = 0; i5 < i2 - string.length(); i5++) {
            sb.append('0');
        }
        sb.append(string);
        return true;
    }

    boolean c(w wVar) {
        int i = this.e;
        return i == -1 || (i > 0 && this.b == this.c && this.d == G.NOT_NEGATIVE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x014d, code lost:
    
        return ~(r4 - 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x014e, code lost:
    
        if (r0 <= r8) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x0151, code lost:
    
        return ~r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x0152, code lost:
    
        if (r1 == null) goto L110;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x015a, code lost:
    
        if (r1.bitLength() <= 63) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x015c, code lost:
    
        r1 = r1.divide(java.math.BigInteger.TEN);
        r5 = r5 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0170, code lost:
    
        return d(r21, r1.longValue(), r4, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0179, code lost:
    
        return d(r21, r2, r4, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0101, code lost:
    
        r5 = r13;
        r1 = r16;
        r9 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x010c, code lost:
    
        if (r0 == false) goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x010e, code lost:
    
        if (r1 == null) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0116, code lost:
    
        if (r1.equals(java.math.BigInteger.ZERO) == false) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x011c, code lost:
    
        if (r21.l() == false) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0121, code lost:
    
        return ~(r4 - 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0122, code lost:
    
        r1 = r1.negate();
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0126, code lost:
    
        r2 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x012d, code lost:
    
        if (r9 != 0) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0133, code lost:
    
        if (r21.l() == false) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0137, code lost:
    
        return ~(r4 - 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0138, code lost:
    
        r2 = -r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x013c, code lost:
    
        if (r7 != j$.time.format.G.EXCEEDS_PAD) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0142, code lost:
    
        if (r21.l() == false) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0144, code lost:
    
        r0 = r5 - r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0146, code lost:
    
        if (r2 == false) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0148, code lost:
    
        if (r0 > r8) goto L84;
     */
    @Override // j$.time.format.InterfaceC0796f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int s(j$.time.format.w r21, java.lang.CharSequence r22, int r23) {
        /*
            Method dump skipped, instruction units count: 378
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: j$.time.format.j.s(j$.time.format.w, java.lang.CharSequence, int):int");
    }

    int d(w wVar, long j, int i, int i2) {
        return wVar.o(this.a, j, i, i2);
    }

    public String toString() {
        int i = this.c;
        j$.time.temporal.p pVar = this.a;
        G g = this.d;
        int i2 = this.b;
        if (i2 == 1 && i == 19 && g == G.NORMAL) {
            return "Value(" + pVar + ")";
        }
        if (i2 == i && g == G.NOT_NEGATIVE) {
            return "Value(" + pVar + StringUtils.COMMA + i2 + ")";
        }
        return "Value(" + pVar + StringUtils.COMMA + i2 + StringUtils.COMMA + i + StringUtils.COMMA + g + ")";
    }
}
