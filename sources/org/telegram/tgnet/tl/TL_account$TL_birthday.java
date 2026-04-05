package org.telegram.tgnet.tl;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* JADX INFO: loaded from: classes3.dex */
public class TL_account$TL_birthday extends TLObject {
    public int day;
    public int flags;
    public int month;
    public int year;

    public static TL_account$TL_birthday TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return (TL_account$TL_birthday) TLObject.TLdeserialize(TL_account$TL_birthday.class, i != 1821253126 ? null : new TL_account$TL_birthday(), inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.day = inputSerializedData.readInt32(z);
        this.month = inputSerializedData.readInt32(z);
        if ((this.flags & 1) != 0) {
            this.year = inputSerializedData.readInt32(z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1821253126);
        outputSerializedData.writeInt32(this.flags);
        outputSerializedData.writeInt32(this.day);
        outputSerializedData.writeInt32(this.month);
        if ((this.flags & 1) != 0) {
            outputSerializedData.writeInt32(this.year);
        }
    }
}
