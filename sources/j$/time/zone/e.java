package j$.time.zone;

import j$.time.DayOfWeek;
import j$.time.LocalDate;
import j$.time.LocalDateTime;
import j$.time.ZoneOffset;
import j$.time.chrono.r;
import j$.time.k;
import j$.time.temporal.m;
import java.io.InvalidObjectException;
import java.io.ObjectInput;
import java.io.ObjectInputStream;
import java.io.ObjectOutput;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes7.dex */
public final class e implements Serializable {
    private static final long serialVersionUID = 6889046316657758795L;
    private final k a;
    private final byte b;
    private final DayOfWeek c;
    private final j$.time.i d;
    private final boolean e;
    private final d f;
    private final ZoneOffset g;
    private final ZoneOffset h;
    private final ZoneOffset i;

    e(k kVar, int i, DayOfWeek dayOfWeek, j$.time.i iVar, boolean z, d dVar, ZoneOffset zoneOffset, ZoneOffset zoneOffset2, ZoneOffset zoneOffset3) {
        this.a = kVar;
        this.b = (byte) i;
        this.c = dayOfWeek;
        this.d = iVar;
        this.e = z;
        this.f = dVar;
        this.g = zoneOffset;
        this.h = zoneOffset2;
        this.i = zoneOffset3;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new a((byte) 3, this);
    }

    final void writeExternal(ObjectOutput objectOutput) {
        j$.time.i iVar = this.d;
        boolean z = this.e;
        int iQ0 = z ? 86400 : iVar.q0();
        int totalSeconds = this.g.getTotalSeconds();
        ZoneOffset zoneOffset = this.h;
        int totalSeconds2 = zoneOffset.getTotalSeconds() - totalSeconds;
        ZoneOffset zoneOffset2 = this.i;
        int totalSeconds3 = zoneOffset2.getTotalSeconds() - totalSeconds;
        int iX = iQ0 % 3600 == 0 ? z ? 24 : iVar.X() : 31;
        int i = totalSeconds % 900 == 0 ? (totalSeconds / 900) + 128 : 255;
        int i2 = (totalSeconds2 == 0 || totalSeconds2 == 1800 || totalSeconds2 == 3600) ? totalSeconds2 / 1800 : 3;
        int i3 = (totalSeconds3 == 0 || totalSeconds3 == 1800 || totalSeconds3 == 3600) ? totalSeconds3 / 1800 : 3;
        DayOfWeek dayOfWeek = this.c;
        objectOutput.writeInt((this.a.q() << 28) + ((this.b + 32) << 22) + ((dayOfWeek == null ? 0 : dayOfWeek.q()) << 19) + (iX << 14) + (this.f.ordinal() << 12) + (i << 4) + (i2 << 2) + i3);
        if (iX == 31) {
            objectOutput.writeInt(iQ0);
        }
        if (i == 255) {
            objectOutput.writeInt(totalSeconds);
        }
        if (i2 == 3) {
            objectOutput.writeInt(zoneOffset.getTotalSeconds());
        }
        if (i3 == 3) {
            objectOutput.writeInt(zoneOffset2.getTotalSeconds());
        }
    }

    static e b(ObjectInput objectInput) {
        int i = objectInput.readInt();
        k kVarW = k.W(i >>> 28);
        int i2 = ((264241152 & i) >>> 22) - 32;
        int i3 = (3670016 & i) >>> 19;
        DayOfWeek dayOfWeekS = i3 == 0 ? null : DayOfWeek.s(i3);
        int i4 = (507904 & i) >>> 14;
        d dVar = d.values()[(i & 12288) >>> 12];
        int i5 = (i & 4080) >>> 4;
        int i6 = (i & 12) >>> 2;
        int i7 = i & 3;
        j$.time.i iVarI0 = i4 == 31 ? j$.time.i.i0(objectInput.readInt()) : j$.time.i.f0(i4 % 24);
        ZoneOffset zoneOffsetH0 = ZoneOffset.h0(i5 == 255 ? objectInput.readInt() : (i5 - 128) * 900);
        ZoneOffset zoneOffsetH02 = i6 == 3 ? ZoneOffset.h0(objectInput.readInt()) : ZoneOffset.h0((i6 * 1800) + zoneOffsetH0.getTotalSeconds());
        ZoneOffset zoneOffsetH03 = i7 == 3 ? ZoneOffset.h0(objectInput.readInt()) : ZoneOffset.h0((i7 * 1800) + zoneOffsetH0.getTotalSeconds());
        boolean z = i4 == 24;
        Objects.requireNonNull(kVarW, "month");
        Objects.requireNonNull(iVarI0, "time");
        Objects.requireNonNull(dVar, "timeDefnition");
        if (i2 < -28 || i2 > 31 || i2 == 0) {
            throw new IllegalArgumentException("Day of month indicator must be between -28 and 31 inclusive excluding zero");
        }
        if (z && !iVarI0.equals(j$.time.i.g)) {
            throw new IllegalArgumentException("Time must be midnight when end of day flag is true");
        }
        if (iVarI0.a0() != 0) {
            throw new IllegalArgumentException("Time's nano-of-second must be zero");
        }
        return new e(kVarW, i2, dayOfWeekS, iVarI0, z, dVar, zoneOffsetH0, zoneOffsetH02, zoneOffsetH03);
    }

    public final b a(int i) {
        LocalDate localDateL0;
        k kVar = this.a;
        DayOfWeek dayOfWeek = this.c;
        byte b = this.b;
        if (b < 0) {
            localDateL0 = LocalDate.l0(i, kVar, kVar.B(r.d.D(i)) + 1 + b);
            if (dayOfWeek != null) {
                localDateL0 = localDateL0.e(new m(dayOfWeek.q(), 1));
            }
        } else {
            localDateL0 = LocalDate.l0(i, kVar, b);
            if (dayOfWeek != null) {
                localDateL0 = localDateL0.e(new m(dayOfWeek.q(), 0));
            }
        }
        if (this.e) {
            localDateL0 = localDateL0.plusDays(1L);
        }
        LocalDateTime localDateTimeG0 = LocalDateTime.g0(localDateL0, this.d);
        int i2 = c.a[this.f.ordinal()];
        ZoneOffset zoneOffset = this.h;
        if (i2 == 1) {
            localDateTimeG0 = localDateTimeG0.k0(zoneOffset.getTotalSeconds() - ZoneOffset.UTC.getTotalSeconds());
        } else if (i2 == 2) {
            localDateTimeG0 = localDateTimeG0.k0(zoneOffset.getTotalSeconds() - this.g.getTotalSeconds());
        }
        return new b(localDateTimeG0, zoneOffset, this.i);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.a == eVar.a && this.b == eVar.b && this.c == eVar.c && this.f == eVar.f && this.d.equals(eVar.d) && this.e == eVar.e && this.g.equals(eVar.g) && this.h.equals(eVar.h) && this.i.equals(eVar.i);
    }

    public final int hashCode() {
        int iQ0 = ((this.d.q0() + (this.e ? 1 : 0)) << 15) + (this.a.ordinal() << 11) + ((this.b + 32) << 5);
        DayOfWeek dayOfWeek = this.c;
        return ((this.g.hashCode() ^ (this.f.ordinal() + (iQ0 + ((dayOfWeek == null ? 7 : dayOfWeek.ordinal()) << 2)))) ^ this.h.hashCode()) ^ this.i.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TransitionRule[");
        ZoneOffset zoneOffset = this.h;
        ZoneOffset zoneOffset2 = this.i;
        sb.append(zoneOffset.compareTo(zoneOffset2) > 0 ? "Gap " : "Overlap ");
        sb.append(zoneOffset);
        sb.append(" to ");
        sb.append(zoneOffset2);
        sb.append(", ");
        k kVar = this.a;
        byte b = this.b;
        DayOfWeek dayOfWeek = this.c;
        if (dayOfWeek == null) {
            sb.append(kVar.name());
            sb.append(' ');
            sb.append((int) b);
        } else if (b == -1) {
            sb.append(dayOfWeek.name());
            sb.append(" on or before last day of ");
            sb.append(kVar.name());
        } else if (b < 0) {
            sb.append(dayOfWeek.name());
            sb.append(" on or before last day minus ");
            sb.append((-b) - 1);
            sb.append(" of ");
            sb.append(kVar.name());
        } else {
            sb.append(dayOfWeek.name());
            sb.append(" on or after ");
            sb.append(kVar.name());
            sb.append(' ');
            sb.append((int) b);
        }
        sb.append(" at ");
        sb.append(this.e ? "24:00" : this.d.toString());
        sb.append(" ");
        sb.append(this.f);
        sb.append(", standard offset ");
        sb.append(this.g);
        sb.append(']');
        return sb.toString();
    }
}
