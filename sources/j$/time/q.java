package j$.time;

import java.io.Externalizable;
import java.io.IOException;
import java.io.InvalidClassException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.io.Serializable;
import java.io.StreamCorruptedException;

/* JADX INFO: loaded from: classes7.dex */
final class q implements Externalizable {
    private static final long serialVersionUID = -7683839454370182990L;
    private byte a;
    private Object b;

    public q() {
    }

    q(byte b, Object obj) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.io.Externalizable
    public final void writeExternal(ObjectOutput objectOutput) throws IOException {
        byte b = this.a;
        Object obj = this.b;
        objectOutput.writeByte(b);
        switch (b) {
            case 1:
                ((Duration) obj).writeExternal(objectOutput);
                return;
            case 2:
                ((Instant) obj).e0(objectOutput);
                return;
            case 3:
                ((LocalDate) obj).y0(objectOutput);
                return;
            case 4:
                ((i) obj).t0(objectOutput);
                return;
            case 5:
                ((LocalDateTime) obj).q0(objectOutput);
                return;
            case 6:
                ((ZonedDateTime) obj).i0(objectOutput);
                return;
            case 7:
                ((v) obj).e0(objectOutput);
                return;
            case 8:
                ((ZoneOffset) obj).k0(objectOutput);
                return;
            case 9:
                ((p) obj).writeExternal(objectOutput);
                return;
            case 10:
                ((OffsetDateTime) obj).writeExternal(objectOutput);
                return;
            case 11:
                ((s) obj).X(objectOutput);
                return;
            case 12:
                ((YearMonth) obj).e0(objectOutput);
                return;
            case 13:
                ((m) obj).B(objectOutput);
                return;
            case 14:
                ((Period) obj).writeExternal(objectOutput);
                return;
            default:
                throw new InvalidClassException("Unknown serialized type");
        }
    }

    @Override // java.io.Externalizable
    public final void readExternal(ObjectInput objectInput) throws IOException {
        byte b = objectInput.readByte();
        this.a = b;
        this.b = b(b, objectInput);
    }

    static Serializable a(ObjectInput objectInput) {
        return b(objectInput.readByte(), objectInput);
    }

    private static Serializable b(byte b, ObjectInput objectInput) throws StreamCorruptedException {
        switch (b) {
            case 1:
                Duration duration = Duration.c;
                return Duration.K(objectInput.readLong(), objectInput.readInt());
            case 2:
                Instant instant = Instant.c;
                return Instant.W(objectInput.readLong(), objectInput.readInt());
            case 3:
                LocalDate localDate = LocalDate.d;
                return LocalDate.of(objectInput.readInt(), objectInput.readByte(), objectInput.readByte());
            case 4:
                return i.o0(objectInput);
            case 5:
                LocalDateTime localDateTime = LocalDateTime.c;
                LocalDate localDate2 = LocalDate.d;
                return LocalDateTime.g0(LocalDate.of(objectInput.readInt(), objectInput.readByte(), objectInput.readByte()), i.o0(objectInput));
            case 6:
                return ZonedDateTime.a0(objectInput);
            case 7:
                int i = v.d;
                return ZoneId.B(objectInput.readUTF(), false);
            case 8:
                return ZoneOffset.j0(objectInput);
            case 9:
                return p.K(objectInput);
            case 10:
                return OffsetDateTime.W(objectInput);
            case 11:
                int i2 = s.b;
                return s.s(objectInput.readInt());
            case 12:
                int i3 = YearMonth.c;
                return YearMonth.of(objectInput.readInt(), objectInput.readByte());
            case 13:
                return m.s(objectInput);
            case 14:
                return Period.d(objectInput);
            default:
                throw new StreamCorruptedException("Unknown serialized type");
        }
    }

    private Object readResolve() {
        return this.b;
    }
}
