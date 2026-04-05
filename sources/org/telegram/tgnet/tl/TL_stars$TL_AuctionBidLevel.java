package org.telegram.tgnet.tl;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* JADX INFO: loaded from: classes3.dex */
public class TL_stars$TL_AuctionBidLevel extends TLObject {
    public long amount;
    public int date;
    public int pos;

    public static TL_stars$TL_AuctionBidLevel TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return (TL_stars$TL_AuctionBidLevel) TLObject.TLdeserialize(TL_stars$TL_AuctionBidLevel.class, 822231244 != i ? null : new TL_stars$TL_AuctionBidLevel(), inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(822231244);
        outputSerializedData.writeInt32(this.pos);
        outputSerializedData.writeInt64(this.amount);
        outputSerializedData.writeInt32(this.date);
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.pos = inputSerializedData.readInt32(z);
        this.amount = inputSerializedData.readInt64(z);
        this.date = inputSerializedData.readInt32(z);
    }
}
