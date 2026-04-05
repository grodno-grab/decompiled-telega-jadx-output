package j$.time.chrono;

import j$.time.DateTimeException;
import j$.time.LocalDate;
import java.io.DataOutput;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes7.dex */
public final class x implements l, Serializable {
    public static final x d;
    private static final x[] e;
    private static final long serialVersionUID = 1466499369062886794L;
    private final transient int a;
    private final transient LocalDate b;
    private final transient String c;

    static {
        x xVar = new x(-1, LocalDate.of(1868, 1, 1), "Meiji");
        d = xVar;
        e = new x[]{xVar, new x(0, LocalDate.of(1912, 7, 30), "Taisho"), new x(1, LocalDate.of(1926, 12, 25), "Showa"), new x(2, LocalDate.of(1989, 1, 8), "Heisei"), new x(3, LocalDate.of(2019, 5, 1), "Reiwa")};
    }

    static x s() {
        return e[r0.length - 1];
    }

    static long B() {
        int year = 1000000000 - s().b.getYear();
        x[] xVarArr = e;
        int year2 = xVarArr[0].b.getYear();
        for (int i = 1; i < xVarArr.length; i++) {
            x xVar = xVarArr[i];
            year = Math.min(year, (xVar.b.getYear() - year2) + 1);
            year2 = xVar.b.getYear();
        }
        return year;
    }

    static long z() {
        long jF = j$.time.temporal.a.DAY_OF_YEAR.B().f();
        for (x xVar : e) {
            jF = Math.min(jF, (xVar.b.L() - xVar.b.a0()) + 1);
            if (xVar.w() != null) {
                jF = Math.min(jF, xVar.w().b.a0() - 1);
            }
        }
        return jF;
    }

    private x(int i, LocalDate localDate, String str) {
        this.a = i;
        this.b = localDate;
        this.c = str;
    }

    final LocalDate t() {
        return this.b;
    }

    public static x x(int i) {
        int i2 = i + 1;
        if (i2 >= 0) {
            x[] xVarArr = e;
            if (i2 < xVarArr.length) {
                return xVarArr[i2];
            }
        }
        throw new DateTimeException("Invalid era: " + i);
    }

    public static x[] C() {
        x[] xVarArr = e;
        return (x[]) Arrays.copyOf(xVarArr, xVarArr.length);
    }

    static x r(LocalDate localDate) {
        if (localDate.g0(w.d)) {
            throw new DateTimeException("JapaneseDate before Meiji 6 are not supported");
        }
        x[] xVarArr = e;
        for (int length = xVarArr.length - 1; length >= 0; length--) {
            x xVar = xVarArr[length];
            if (localDate.compareTo(xVar.b) >= 0) {
                return xVar;
            }
        }
        return null;
    }

    @Override // j$.time.chrono.l
    public final int q() {
        return this.a;
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final j$.time.temporal.t l(j$.time.temporal.p pVar) {
        j$.time.temporal.a aVar = j$.time.temporal.a.ERA;
        if (pVar == aVar) {
            return u.d.Y(aVar);
        }
        return super.l(pVar);
    }

    final x w() {
        if (this == s()) {
            return null;
        }
        return x(this.a + 1);
    }

    public final String toString() {
        return this.c;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new D((byte) 5, this);
    }

    final void D(DataOutput dataOutput) throws IOException {
        dataOutput.writeByte(this.a);
    }
}
