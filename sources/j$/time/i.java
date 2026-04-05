package j$.time;

import io.appmetrica.analytics.coreutils.internal.StringUtils;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import j$.time.temporal.ChronoUnit;
import j$.time.temporal.Temporal;
import j$.time.temporal.TemporalAccessor;
import j$.time.temporal.TemporalUnit;
import java.io.DataOutput;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInput;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Objects;
import org.telegram.messenger.MediaController;

/* JADX INFO: loaded from: classes7.dex */
public final class i implements Temporal, j$.time.temporal.l, Comparable, Serializable {
    public static final i e;
    public static final i f;
    public static final i g;
    private static final i[] h = new i[24];
    private static final long serialVersionUID = 6414437269572265201L;
    private final byte a;
    private final byte b;
    private final byte c;
    private final int d;

    static {
        int i = 0;
        while (true) {
            i[] iVarArr = h;
            if (i < iVarArr.length) {
                iVarArr[i] = new i(i, 0, 0, 0);
                i++;
            } else {
                i iVar = iVarArr[0];
                g = iVar;
                i iVar2 = iVarArr[12];
                e = iVar;
                f = new i(23, 59, 59, 999999999);
                return;
            }
        }
    }

    public static i f0(int i) {
        j$.time.temporal.a.HOUR_OF_DAY.f0(i);
        return h[i];
    }

    public static i g0(int i, int i2, int i3, int i4) {
        j$.time.temporal.a.HOUR_OF_DAY.f0(i);
        j$.time.temporal.a.MINUTE_OF_HOUR.f0(i2);
        j$.time.temporal.a.SECOND_OF_MINUTE.f0(i3);
        j$.time.temporal.a.NANO_OF_SECOND.f0(i4);
        return B(i, i2, i3, i4);
    }

    public static i i0(long j) {
        j$.time.temporal.a.SECOND_OF_DAY.f0(j);
        int i = (int) (j / 3600);
        long j2 = j - ((long) (i * 3600));
        int i2 = (int) (j2 / 60);
        return B(i, i2, (int) (j2 - ((long) (i2 * 60))), 0);
    }

    public static i h0(long j) {
        j$.time.temporal.a.NANO_OF_DAY.f0(j);
        int i = (int) (j / 3600000000000L);
        long j2 = j - (((long) i) * 3600000000000L);
        int i2 = (int) (j2 / 60000000000L);
        long j3 = j2 - (((long) i2) * 60000000000L);
        int i3 = (int) (j3 / 1000000000);
        return B(i, i2, i3, (int) (j3 - (((long) i3) * 1000000000)));
    }

    public static i K(TemporalAccessor temporalAccessor) {
        Objects.requireNonNull(temporalAccessor, "temporal");
        i iVar = (i) temporalAccessor.c(j$.time.temporal.q.c());
        if (iVar != null) {
            return iVar;
        }
        throw new DateTimeException("Unable to obtain LocalTime from TemporalAccessor: " + temporalAccessor + " of type " + temporalAccessor.getClass().getName());
    }

    private static i B(int i, int i2, int i3, int i4) {
        if ((i2 | i3 | i4) == 0) {
            return h[i];
        }
        return new i(i, i2, i3, i4);
    }

    private i(int i, int i2, int i3, int i4) {
        this.a = (byte) i;
        this.b = (byte) i2;
        this.c = (byte) i3;
        this.d = i4;
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final boolean g(j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            return ((j$.time.temporal.a) pVar).g0();
        }
        return pVar != null && pVar.a0(this);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final int j(j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            return W(pVar);
        }
        return super.j(pVar);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long h(j$.time.temporal.p pVar) {
        if (pVar instanceof j$.time.temporal.a) {
            if (pVar == j$.time.temporal.a.NANO_OF_DAY) {
                return p0();
            }
            if (pVar == j$.time.temporal.a.MICRO_OF_DAY) {
                return p0() / 1000;
            }
            return W(pVar);
        }
        return pVar.s(this);
    }

    private int W(j$.time.temporal.p pVar) {
        int i = h.a[((j$.time.temporal.a) pVar).ordinal()];
        byte b = this.b;
        int i2 = this.d;
        byte b2 = this.a;
        switch (i) {
            case 1:
                return i2;
            case 2:
                throw new j$.time.temporal.s("Invalid field 'NanoOfDay' for get() method, use getLong() instead");
            case 3:
                return i2 / 1000;
            case 4:
                throw new j$.time.temporal.s("Invalid field 'MicroOfDay' for get() method, use getLong() instead");
            case 5:
                return i2 / MediaController.VIDEO_BITRATE_480;
            case 6:
                return (int) (p0() / 1000000);
            case 7:
                return this.c;
            case 8:
                return q0();
            case 9:
                return b;
            case 10:
                return (b2 * 60) + b;
            case 11:
                return b2 % 12;
            case 12:
                int i3 = b2 % 12;
                if (i3 % 12 == 0) {
                    return 12;
                }
                return i3;
            case 13:
                return b2;
            case 14:
                if (b2 == 0) {
                    return 24;
                }
                return b2;
            case 15:
                return b2 / 12;
            default:
                throw new j$.time.temporal.s(b.a("Unsupported field: ", pVar));
        }
    }

    public final int X() {
        return this.a;
    }

    public final int e0() {
        return this.c;
    }

    public final int a0() {
        return this.d;
    }

    @Override // j$.time.temporal.Temporal
    /* JADX INFO: renamed from: e */
    public final Temporal m(LocalDate localDate) {
        return (i) localDate.d(this);
    }

    @Override // j$.time.temporal.Temporal
    /* JADX INFO: renamed from: r0, reason: merged with bridge method [inline-methods] */
    public final i a(long j, j$.time.temporal.p pVar) {
        if (!(pVar instanceof j$.time.temporal.a)) {
            return (i) pVar.q(this, j);
        }
        j$.time.temporal.a aVar = (j$.time.temporal.a) pVar;
        aVar.f0(j);
        int i = h.a[aVar.ordinal()];
        byte b = this.b;
        byte b2 = this.c;
        int i2 = this.d;
        byte b3 = this.a;
        switch (i) {
            case 1:
                return s0((int) j);
            case 2:
                return h0(j);
            case 3:
                return s0(((int) j) * 1000);
            case 4:
                return h0(j * 1000);
            case 5:
                return s0(((int) j) * MediaController.VIDEO_BITRATE_480);
            case 6:
                return h0(j * 1000000);
            case 7:
                int i3 = (int) j;
                if (b2 == i3) {
                    return this;
                }
                j$.time.temporal.a.SECOND_OF_MINUTE.f0(i3);
                return B(b3, b, i3, i2);
            case 8:
                return n0(j - ((long) q0()));
            case 9:
                int i4 = (int) j;
                if (b == i4) {
                    return this;
                }
                j$.time.temporal.a.MINUTE_OF_HOUR.f0(i4);
                return B(b3, i4, b2, i2);
            case 10:
                return l0(j - ((long) ((b3 * 60) + b)));
            case 11:
                return k0(j - ((long) (b3 % 12)));
            case 12:
                if (j == 12) {
                    j = 0;
                }
                return k0(j - ((long) (b3 % 12)));
            case 13:
                int i5 = (int) j;
                if (b3 == i5) {
                    return this;
                }
                j$.time.temporal.a.HOUR_OF_DAY.f0(i5);
                return B(i5, b, b2, i2);
            case 14:
                if (j == 24) {
                    j = 0;
                }
                int i6 = (int) j;
                if (b3 == i6) {
                    return this;
                }
                j$.time.temporal.a.HOUR_OF_DAY.f0(i6);
                return B(i6, b, b2, i2);
            case 15:
                return k0((j - ((long) (b3 / 12))) * 12);
            default:
                throw new j$.time.temporal.s(b.a("Unsupported field: ", pVar));
        }
    }

    public final i s0(int i) {
        if (this.d == i) {
            return this;
        }
        j$.time.temporal.a.NANO_OF_SECOND.f0(i);
        return B(this.a, this.b, this.c, i);
    }

    @Override // j$.time.temporal.Temporal
    /* JADX INFO: renamed from: j0, reason: merged with bridge method [inline-methods] */
    public final i b(long j, TemporalUnit temporalUnit) {
        if (temporalUnit instanceof ChronoUnit) {
            switch (h.b[((ChronoUnit) temporalUnit).ordinal()]) {
                case 1:
                    return m0(j);
                case 2:
                    return m0((j % 86400000000L) * 1000);
                case 3:
                    return m0((j % 86400000) * 1000000);
                case 4:
                    return n0(j);
                case 5:
                    return l0(j);
                case 6:
                    return k0(j);
                case 7:
                    return k0((j % 2) * 12);
                default:
                    throw new j$.time.temporal.s("Unsupported unit: " + temporalUnit);
            }
        }
        return (i) temporalUnit.q(this, j);
    }

    public final i k0(long j) {
        if (j == 0) {
            return this;
        }
        return B(((((int) (j % 24)) + this.a) + 24) % 24, this.b, this.c, this.d);
    }

    public final i l0(long j) {
        if (j == 0) {
            return this;
        }
        int i = (this.a * 60) + this.b;
        int i2 = ((((int) (j % 1440)) + i) + 1440) % 1440;
        return i == i2 ? this : B(i2 / 60, i2 % 60, this.c, this.d);
    }

    public final i n0(long j) {
        if (j == 0) {
            return this;
        }
        int i = (this.b * 60) + (this.a * 3600) + this.c;
        int i2 = ((((int) (j % 86400)) + i) + 86400) % 86400;
        return i == i2 ? this : B(i2 / 3600, (i2 / 60) % 60, i2 % 60, this.d);
    }

    public final i m0(long j) {
        if (j == 0) {
            return this;
        }
        long jP0 = p0();
        long j2 = (((j % 86400000000000L) + jP0) + 86400000000000L) % 86400000000000L;
        return jP0 == j2 ? this : B((int) (j2 / 3600000000000L), (int) ((j2 / 60000000000L) % 60), (int) ((j2 / 1000000000) % 60), (int) (j2 % 1000000000));
    }

    @Override // j$.time.temporal.Temporal
    public final Temporal f(long j, TemporalUnit temporalUnit) {
        return j == Long.MIN_VALUE ? b(Long.MAX_VALUE, temporalUnit).b(1L, temporalUnit) : b(-j, temporalUnit);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final Object c(j$.time.temporal.r rVar) {
        if (rVar == j$.time.temporal.q.a() || rVar == j$.time.temporal.q.g() || rVar == j$.time.temporal.q.f() || rVar == j$.time.temporal.q.d()) {
            return null;
        }
        if (rVar == j$.time.temporal.q.c()) {
            return this;
        }
        if (rVar == j$.time.temporal.q.b()) {
            return null;
        }
        if (rVar == j$.time.temporal.q.e()) {
            return ChronoUnit.NANOS;
        }
        return rVar.l(this);
    }

    @Override // j$.time.temporal.l
    public final Temporal d(Temporal temporal) {
        return temporal.a(p0(), j$.time.temporal.a.NANO_OF_DAY);
    }

    @Override // j$.time.temporal.Temporal
    public final long n(Temporal temporal, TemporalUnit temporalUnit) {
        i iVarK = K(temporal);
        if (temporalUnit instanceof ChronoUnit) {
            long jP0 = iVarK.p0() - p0();
            switch (h.b[((ChronoUnit) temporalUnit).ordinal()]) {
                case 1:
                    return jP0;
                case 2:
                    return jP0 / 1000;
                case 3:
                    return jP0 / 1000000;
                case 4:
                    return jP0 / 1000000000;
                case 5:
                    return jP0 / 60000000000L;
                case 6:
                    return jP0 / 3600000000000L;
                case 7:
                    return jP0 / 43200000000000L;
                default:
                    throw new j$.time.temporal.s("Unsupported unit: " + temporalUnit);
            }
        }
        return temporalUnit.s(this, iVarK);
    }

    public final int q0() {
        return (this.b * 60) + (this.a * 3600) + this.c;
    }

    public final long p0() {
        return (((long) this.c) * 1000000000) + (((long) this.b) * 60000000000L) + (((long) this.a) * 3600000000000L) + ((long) this.d);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public final int compareTo(i iVar) {
        int iCompare = Integer.compare(this.a, iVar.a);
        if (iCompare != 0) {
            return iCompare;
        }
        int iCompare2 = Integer.compare(this.b, iVar.b);
        if (iCompare2 != 0) {
            return iCompare2;
        }
        int iCompare3 = Integer.compare(this.c, iVar.c);
        return iCompare3 == 0 ? Integer.compare(this.d, iVar.d) : iCompare3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.a == iVar.a && this.b == iVar.b && this.c == iVar.c && this.d == iVar.d;
    }

    public final int hashCode() {
        long jP0 = p0();
        return (int) (jP0 ^ (jP0 >>> 32));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(18);
        byte b = this.a;
        sb.append(b < 10 ? CommonUrlParts.Values.FALSE_INTEGER : "");
        sb.append((int) b);
        String str = StringUtils.PROCESS_POSTFIX_DELIMITER;
        byte b2 = this.b;
        sb.append(b2 < 10 ? ":0" : StringUtils.PROCESS_POSTFIX_DELIMITER);
        sb.append((int) b2);
        byte b3 = this.c;
        int i = this.d;
        if (b3 > 0 || i > 0) {
            if (b3 < 10) {
                str = ":0";
            }
            sb.append(str);
            sb.append((int) b3);
            if (i > 0) {
                sb.append('.');
                if (i % MediaController.VIDEO_BITRATE_480 == 0) {
                    sb.append(Integer.toString((i / MediaController.VIDEO_BITRATE_480) + 1000).substring(1));
                } else if (i % 1000 == 0) {
                    sb.append(Integer.toString((i / 1000) + MediaController.VIDEO_BITRATE_480).substring(1));
                } else {
                    sb.append(Integer.toString(i + 1000000000).substring(1));
                }
            }
        }
        return sb.toString();
    }

    private Object writeReplace() {
        return new q((byte) 4, this);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    final void t0(DataOutput dataOutput) throws IOException {
        byte b = this.c;
        byte b2 = this.a;
        byte b3 = this.b;
        int i = this.d;
        if (i != 0) {
            dataOutput.writeByte(b2);
            dataOutput.writeByte(b3);
            dataOutput.writeByte(b);
            dataOutput.writeInt(i);
            return;
        }
        if (b != 0) {
            dataOutput.writeByte(b2);
            dataOutput.writeByte(b3);
            dataOutput.writeByte(~b);
        } else if (b3 == 0) {
            dataOutput.writeByte(~b2);
        } else {
            dataOutput.writeByte(b2);
            dataOutput.writeByte(~b3);
        }
    }

    static i o0(ObjectInput objectInput) throws IOException {
        int i;
        int i2;
        int i3 = objectInput.readByte();
        int i4 = 0;
        if (i3 < 0) {
            i3 = ~i3;
            i = 0;
            i2 = 0;
        } else {
            byte b = objectInput.readByte();
            if (b < 0) {
                int i5 = ~b;
                i2 = 0;
                i4 = i5;
                i = 0;
            } else {
                byte b2 = objectInput.readByte();
                if (b2 < 0) {
                    i = ~b2;
                } else {
                    i4 = objectInput.readInt();
                    i = b2;
                }
                i2 = i4;
                i4 = b;
            }
        }
        return g0(i3, i4, i, i2);
    }
}
