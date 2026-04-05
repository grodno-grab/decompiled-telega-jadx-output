package j$.time.chrono;

import j$.time.DateTimeException;
import j$.time.temporal.ChronoUnit;
import j$.time.temporal.Temporal;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutput;
import java.io.Serializable;

/* JADX INFO: renamed from: j$.time.chrono.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
final class C0788g implements j$.time.temporal.o, Serializable {
    public static final /* synthetic */ int e = 0;
    private static final long serialVersionUID = 57387258289L;
    private final k a;
    final int b;
    final int c;
    final int d;

    static {
        j$.time.c.c(new Object[]{ChronoUnit.YEARS, ChronoUnit.MONTHS, ChronoUnit.DAYS});
    }

    C0788g(k kVar, int i, int i2, int i3) {
        this.a = kVar;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    public final String toString() {
        k kVar = this.a;
        int i = this.d;
        int i2 = this.c;
        int i3 = this.b;
        if (i3 != 0 || i2 != 0 || i != 0) {
            StringBuilder sb = new StringBuilder();
            sb.append(((AbstractC0782a) kVar).getId());
            sb.append(" P");
            if (i3 != 0) {
                sb.append(i3);
                sb.append('Y');
            }
            if (i2 != 0) {
                sb.append(i2);
                sb.append('M');
            }
            if (i != 0) {
                sb.append(i);
                sb.append('D');
            }
            return sb.toString();
        }
        return ((AbstractC0782a) kVar).getId() + " P0D";
    }

    @Override // j$.time.temporal.o
    public final Temporal q(Temporal temporal) {
        k kVar = (k) temporal.c(j$.time.temporal.q.a());
        k kVar2 = this.a;
        if (kVar == null || ((AbstractC0782a) kVar2).equals(kVar)) {
            int i = this.b;
            int i2 = this.c;
            if (i2 != 0) {
                j$.time.temporal.t tVarY = kVar2.Y(j$.time.temporal.a.MONTH_OF_YEAR);
                long jD = (tVarY.g() && tVarY.h()) ? (tVarY.d() - tVarY.e()) + 1 : -1L;
                if (jD > 0) {
                    temporal = temporal.b((((long) i) * jD) + ((long) i2), ChronoUnit.MONTHS);
                } else {
                    if (i != 0) {
                        temporal = temporal.b(i, ChronoUnit.YEARS);
                    }
                    temporal = temporal.b(i2, ChronoUnit.MONTHS);
                }
            } else if (i != 0) {
                temporal = temporal.b(i, ChronoUnit.YEARS);
            }
            int i3 = this.d;
            return i3 != 0 ? temporal.b(i3, ChronoUnit.DAYS) : temporal;
        }
        throw new DateTimeException("Chronology mismatch, expected: " + kVar2.getId() + ", actual: " + kVar.getId());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0788g)) {
            return false;
        }
        C0788g c0788g = (C0788g) obj;
        if (this.b == c0788g.b && this.c == c0788g.c && this.d == c0788g.d) {
            if (((AbstractC0782a) this.a).equals(c0788g.a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((AbstractC0782a) this.a).hashCode() ^ (Integer.rotateLeft(this.d, 16) + (Integer.rotateLeft(this.c, 8) + this.b));
    }

    protected Object writeReplace() {
        return new D((byte) 9, this);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    final void writeExternal(ObjectOutput objectOutput) throws IOException {
        objectOutput.writeUTF(this.a.getId());
        objectOutput.writeInt(this.b);
        objectOutput.writeInt(this.c);
        objectOutput.writeInt(this.d);
    }
}
