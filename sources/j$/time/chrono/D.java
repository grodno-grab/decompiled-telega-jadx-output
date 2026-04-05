package j$.time.chrono;

import j$.time.LocalDate;
import j$.time.ZoneId;
import j$.time.ZoneOffset;
import java.io.Externalizable;
import java.io.IOException;
import java.io.InvalidClassException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.io.StreamCorruptedException;

/* JADX INFO: loaded from: classes7.dex */
final class D implements Externalizable {
    private static final long serialVersionUID = -6103370247208168577L;
    private byte a;
    private Object b;

    public D() {
    }

    D(byte b, Object obj) {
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
                objectOutput.writeUTF(((AbstractC0782a) obj).getId());
                return;
            case 2:
                ((C0787f) obj).writeExternal(objectOutput);
                return;
            case 3:
                ((j) obj).writeExternal(objectOutput);
                return;
            case 4:
                w wVar = (w) obj;
                wVar.getClass();
                objectOutput.writeInt(wVar.j(j$.time.temporal.a.YEAR));
                objectOutput.writeByte(wVar.j(j$.time.temporal.a.MONTH_OF_YEAR));
                objectOutput.writeByte(wVar.j(j$.time.temporal.a.DAY_OF_MONTH));
                return;
            case 5:
                ((x) obj).D(objectOutput);
                return;
            case 6:
                ((p) obj).writeExternal(objectOutput);
                return;
            case 7:
                B b2 = (B) obj;
                b2.getClass();
                objectOutput.writeInt(b2.j(j$.time.temporal.a.YEAR));
                objectOutput.writeByte(b2.j(j$.time.temporal.a.MONTH_OF_YEAR));
                objectOutput.writeByte(b2.j(j$.time.temporal.a.DAY_OF_MONTH));
                return;
            case 8:
                H h = (H) obj;
                h.getClass();
                objectOutput.writeInt(h.j(j$.time.temporal.a.YEAR));
                objectOutput.writeByte(h.j(j$.time.temporal.a.MONTH_OF_YEAR));
                objectOutput.writeByte(h.j(j$.time.temporal.a.DAY_OF_MONTH));
                return;
            case 9:
                ((C0788g) obj).writeExternal(objectOutput);
                return;
            default:
                throw new InvalidClassException("Unknown serialized type");
        }
    }

    @Override // java.io.Externalizable
    public final void readExternal(ObjectInput objectInput) throws IOException {
        Object objS;
        byte b = objectInput.readByte();
        this.a = b;
        switch (b) {
            case 1:
                int i = AbstractC0782a.c;
                objS = AbstractC0782a.s(objectInput.readUTF());
                break;
            case 2:
                objS = ((InterfaceC0783b) objectInput.readObject()).M((j$.time.i) objectInput.readObject());
                break;
            case 3:
                objS = ((ChronoLocalDateTime) objectInput.readObject()).I((ZoneOffset) objectInput.readObject()).J((ZoneId) objectInput.readObject());
                break;
            case 4:
                LocalDate localDate = w.d;
                int i2 = objectInput.readInt();
                byte b2 = objectInput.readByte();
                byte b3 = objectInput.readByte();
                u.d.getClass();
                objS = new w(LocalDate.of(i2, b2, b3));
                break;
            case 5:
                x xVar = x.d;
                objS = x.x(objectInput.readByte());
                break;
            case 6:
                n nVar = (n) objectInput.readObject();
                int i3 = objectInput.readInt();
                byte b4 = objectInput.readByte();
                byte b5 = objectInput.readByte();
                nVar.getClass();
                objS = p.e0(nVar, i3, b4, b5);
                break;
            case 7:
                int i4 = objectInput.readInt();
                byte b6 = objectInput.readByte();
                byte b7 = objectInput.readByte();
                z.d.getClass();
                objS = new B(LocalDate.of(i4 + 1911, b6, b7));
                break;
            case 8:
                int i5 = objectInput.readInt();
                byte b8 = objectInput.readByte();
                byte b9 = objectInput.readByte();
                F.d.getClass();
                objS = new H(LocalDate.of(i5 - 543, b8, b9));
                break;
            case 9:
                int i6 = C0788g.e;
                objS = new C0788g(AbstractC0782a.s(objectInput.readUTF()), objectInput.readInt(), objectInput.readInt(), objectInput.readInt());
                break;
            default:
                throw new StreamCorruptedException("Unknown serialized type");
        }
        this.b = objS;
    }

    private Object readResolve() {
        return this.b;
    }
}
