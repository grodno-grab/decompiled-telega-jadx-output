package org.telegram.tgnet.tl;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* JADX INFO: loaded from: classes3.dex */
public class TL_stars$StarGiftUpgradePrice extends TLObject {
    public int date;
    public long upgrade_stars;

    public static TL_stars$StarGiftUpgradePrice TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return (TL_stars$StarGiftUpgradePrice) TLObject.TLdeserialize(TL_stars$StarGiftUpgradePrice.class, -1712704739 != i ? null : new TL_stars$StarGiftUpgradePrice(), inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1712704739);
        outputSerializedData.writeInt32(this.date);
        outputSerializedData.writeInt64(this.upgrade_stars);
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.date = inputSerializedData.readInt32(z);
        this.upgrade_stars = inputSerializedData.readInt64(z);
    }
}
