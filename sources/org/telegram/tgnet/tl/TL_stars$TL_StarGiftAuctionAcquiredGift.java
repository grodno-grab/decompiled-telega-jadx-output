package org.telegram.tgnet.tl;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* JADX INFO: loaded from: classes3.dex */
public class TL_stars$TL_StarGiftAuctionAcquiredGift extends TLObject {
    public long bid_amount;
    public int date;
    public int flags;
    public int gift_num;
    public TLRPC.TL_textWithEntities message;
    public boolean name_hidden;
    public TLRPC.Peer peer;
    public int pos;
    public int round;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1118831432);
        int flag = TLObject.setFlag(this.flags, 1, this.name_hidden);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.message != null);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.date);
        outputSerializedData.writeInt64(this.bid_amount);
        outputSerializedData.writeInt32(this.round);
        outputSerializedData.writeInt32(this.pos);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.message.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeInt32(this.gift_num);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int int32 = inputSerializedData.readInt32(z);
        this.flags = int32;
        this.name_hidden = TLObject.hasFlag(int32, 1);
        this.peer = TLRPC.Peer.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.date = inputSerializedData.readInt32(z);
        this.bid_amount = inputSerializedData.readInt64(z);
        this.round = inputSerializedData.readInt32(z);
        this.pos = inputSerializedData.readInt32(z);
        if (TLObject.hasFlag(this.flags, 2)) {
            this.message = TLRPC.TL_textWithEntities.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.gift_num = inputSerializedData.readInt32(z);
        }
    }

    public static TL_stars$TL_StarGiftAuctionAcquiredGift TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return (TL_stars$TL_StarGiftAuctionAcquiredGift) TLObject.TLdeserialize(TL_stars$TL_StarGiftAuctionAcquiredGift.class, 1118831432 != i ? null : new TL_stars$TL_StarGiftAuctionAcquiredGift(), inputSerializedData, i, z);
    }
}
