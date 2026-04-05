package j$.time.format;

import io.appmetrica.analytics.coreutils.internal.StringUtils;
import j$.time.DateTimeException;
import j$.time.LocalDate;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes7.dex */
final class p extends j {
    static final LocalDate h = LocalDate.of(2000, 1, 1);
    private final LocalDate g;

    /* synthetic */ p(j$.time.temporal.p pVar, LocalDate localDate, int i) {
        this(pVar, 2, 2, localDate, i);
    }

    p(j$.time.temporal.p pVar, LocalDate localDate) {
        this(pVar, 2, 2, localDate, 0);
        if (localDate == null) {
            long j = 0;
            if (!pVar.B().i(j)) {
                throw new IllegalArgumentException("The base value must be within the range of the field");
            }
            if (j + j.f[2] > 2147483647L) {
                throw new DateTimeException("Unable to add printer-parser as the range exceeds the capacity of an int");
            }
        }
    }

    private p(j$.time.temporal.p pVar, int i, int i2, LocalDate localDate, int i3) {
        super(pVar, i, i2, G.NOT_NEGATIVE, i3);
        this.g = localDate;
    }

    @Override // j$.time.format.j
    final long b(z zVar, long j) {
        long jAbs = Math.abs(j);
        LocalDate localDate = this.g;
        long j2 = localDate != null ? j$.time.chrono.k.F(zVar.d()).t(localDate).j(this.a) : 0;
        long[] jArr = j.f;
        if (j >= j2) {
            long j3 = jArr[this.b];
            if (j < j2 + j3) {
                return jAbs % j3;
            }
        }
        return jAbs % jArr[this.c];
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [j$.time.format.o] */
    @Override // j$.time.format.j
    final int d(final w wVar, final long j, final int i, final int i2) {
        int iJ;
        LocalDate localDate = this.g;
        if (localDate != null) {
            iJ = wVar.h().t(localDate).j(this.a);
            wVar.a(new Consumer() { // from class: j$.time.format.o
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    this.a.d(wVar, j, i, i2);
                }
            });
        } else {
            iJ = 0;
        }
        int i3 = i2 - i;
        int i4 = this.b;
        if (i3 == i4 && j >= 0) {
            long j2 = j.f[i4];
            long j3 = iJ;
            long j4 = j3 - (j3 % j2);
            j = iJ > 0 ? j4 + j : j4 - j;
            if (j < j3) {
                j += j2;
            }
        }
        return wVar.o(this.a, j, i, i2);
    }

    @Override // j$.time.format.j
    final j e() {
        if (this.e == -1) {
            return this;
        }
        return new p(this.a, this.b, this.c, this.g, -1);
    }

    @Override // j$.time.format.j
    final j f(int i) {
        int i2 = this.e + i;
        return new p(this.a, this.b, this.c, this.g, i2);
    }

    @Override // j$.time.format.j
    final boolean c(w wVar) {
        if (wVar.l()) {
            return super.c(wVar);
        }
        return false;
    }

    @Override // j$.time.format.j
    public final String toString() {
        LocalDate localDate = this.g;
        return "ReducedValue(" + this.a + StringUtils.COMMA + this.b + StringUtils.COMMA + this.c + StringUtils.COMMA + (localDate != null ? localDate : 0) + ")";
    }
}
