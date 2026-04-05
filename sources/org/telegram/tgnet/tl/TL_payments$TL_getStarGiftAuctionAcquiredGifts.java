package org.telegram.tgnet.tl;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

/* JADX INFO: loaded from: classes3.dex */
public class TL_payments$TL_getStarGiftAuctionAcquiredGifts extends TLMethod {
    public long gift_id;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1805831148);
        outputSerializedData.writeInt64(this.gift_id);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TL_payments$TL_StarGiftAuctionAcquiredGifts deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_payments$TL_StarGiftAuctionAcquiredGifts.TLdeserialize(inputSerializedData, i, z);
    }
}
