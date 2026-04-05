package org.telegram.tgnet.tl;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

/* JADX INFO: loaded from: classes3.dex */
public class TL_payments$TL_getStarGiftAuctionState extends TLMethod {
    public TL_stars$InputStarGiftAuction auction;
    public int version;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1553986774);
        this.auction.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.version);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TL_payments$TL_StarGiftAuctionState deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_payments$TL_StarGiftAuctionState.TLdeserialize(inputSerializedData, i, z);
    }
}
