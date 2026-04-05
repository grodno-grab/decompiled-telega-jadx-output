package j$.time;

import j$.time.temporal.ChronoUnit;
import j$.time.temporal.Temporal;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInput;
import java.io.ObjectInputStream;
import java.io.ObjectOutput;
import java.io.Serializable;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes7.dex */
public final class Period implements j$.time.temporal.o, Serializable {
    public static final Period d = new Period(0, 0, 0);
    private static final long serialVersionUID = -3587258372562876L;
    private final int a;
    private final int b;
    private final int c;

    static {
        Pattern.compile("([-+]?)P(?:([-+]?[0-9]+)Y)?(?:([-+]?[0-9]+)M)?(?:([-+]?[0-9]+)W)?(?:([-+]?[0-9]+)D)?", 2);
        c.c(new Object[]{ChronoUnit.YEARS, ChronoUnit.MONTHS, ChronoUnit.DAYS});
    }

    public static Period between(LocalDate localDate, LocalDate localDate2) {
        return localDate.t0(localDate2);
    }

    public static Period b(int i, int i2, int i3) {
        if ((i | i2 | i3) == 0) {
            return d;
        }
        return new Period(i, i2, i3);
    }

    public static Period c(int i) {
        if (i == 0) {
            return d;
        }
        return new Period(0, 0, i);
    }

    private Period(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public int getYears() {
        return this.a;
    }

    public final int a() {
        return this.c;
    }

    public final long e() {
        return (((long) this.a) * 12) + ((long) this.b);
    }

    @Override // j$.time.temporal.o
    public final Temporal q(Temporal temporal) {
        j$.time.chrono.k kVar = (j$.time.chrono.k) temporal.c(j$.time.temporal.q.a());
        if (kVar == null || j$.time.chrono.r.d.equals(kVar)) {
            if (this.b == 0) {
                int i = this.a;
                if (i != 0) {
                    temporal = temporal.b(i, ChronoUnit.YEARS);
                }
            } else {
                long jE = e();
                if (jE != 0) {
                    temporal = temporal.b(jE, ChronoUnit.MONTHS);
                }
            }
            int i2 = this.c;
            return i2 != 0 ? temporal.b(i2, ChronoUnit.DAYS) : temporal;
        }
        throw new DateTimeException("Chronology mismatch, expected: ISO, actual: " + kVar.getId());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Period)) {
            return false;
        }
        Period period = (Period) obj;
        return this.a == period.a && this.b == period.b && this.c == period.c;
    }

    public final int hashCode() {
        return Integer.rotateLeft(this.c, 16) + Integer.rotateLeft(this.b, 8) + this.a;
    }

    public final String toString() {
        if (this == d) {
            return "P0D";
        }
        StringBuilder sb = new StringBuilder("P");
        int i = this.a;
        if (i != 0) {
            sb.append(i);
            sb.append('Y');
        }
        int i2 = this.b;
        if (i2 != 0) {
            sb.append(i2);
            sb.append('M');
        }
        int i3 = this.c;
        if (i3 != 0) {
            sb.append(i3);
            sb.append('D');
        }
        return sb.toString();
    }

    private Object writeReplace() {
        return new q((byte) 14, this);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    final void writeExternal(ObjectOutput objectOutput) {
        objectOutput.writeInt(this.a);
        objectOutput.writeInt(this.b);
        objectOutput.writeInt(this.c);
    }

    static Period d(ObjectInput objectInput) throws IOException {
        int i = objectInput.readInt();
        int i2 = objectInput.readInt();
        int i3 = objectInput.readInt();
        if ((i | i2 | i3) == 0) {
            return d;
        }
        return new Period(i, i2, i3);
    }
}
