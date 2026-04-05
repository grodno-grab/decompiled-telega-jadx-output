package org.telegram.tgnet.tl;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* JADX INFO: loaded from: classes3.dex */
public class TL_stars$TL_StarGiftActiveAuctionState extends TLObject {
    public TL_stars$StarGift gift;
    public TL_stars$StarGiftAuctionState state;
    public TL_stars$TL_StarGiftAuctionUserState user_state;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-753154979);
        this.gift.serializeToStream(outputSerializedData);
        this.state.serializeToStream(outputSerializedData);
        this.user_state.serializeToStream(outputSerializedData);
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.gift = TL_stars$StarGift.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.state = TL_stars$StarGiftAuctionState.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.user_state = TL_stars$TL_StarGiftAuctionUserState.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    public static TL_stars$TL_StarGiftActiveAuctionState TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return (TL_stars$TL_StarGiftActiveAuctionState) TLObject.TLdeserialize(TL_stars$TL_StarGiftActiveAuctionState.class, -753154979 != i ? null : new TL_stars$TL_StarGiftActiveAuctionState(), inputSerializedData, i, z);
    }
}
