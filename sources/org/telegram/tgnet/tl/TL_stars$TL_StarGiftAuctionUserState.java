package org.telegram.tgnet.tl;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* JADX INFO: loaded from: classes3.dex */
public class TL_stars$TL_StarGiftAuctionUserState extends TLObject {
    public int acquired_count;
    public long bid_amount;
    public int bid_date;
    public int flags;
    public long min_bid_amount;
    public TLRPC.Peer peer;
    public boolean returned;

    public static TL_stars$TL_StarGiftAuctionUserState TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return (TL_stars$TL_StarGiftAuctionUserState) TLObject.TLdeserialize(TL_stars$TL_StarGiftAuctionUserState.class, 787403204 != i ? null : new TL_stars$TL_StarGiftAuctionUserState(), inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(787403204);
        int flag = TLObject.setFlag(this.flags, 2, this.returned);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeInt64(this.bid_amount);
            outputSerializedData.writeInt32(this.bid_date);
            outputSerializedData.writeInt64(this.min_bid_amount);
            this.peer.serializeToStream(outputSerializedData);
        }
        outputSerializedData.writeInt32(this.acquired_count);
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int int32 = inputSerializedData.readInt32(z);
        this.flags = int32;
        this.returned = TLObject.hasFlag(int32, 2);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.bid_amount = inputSerializedData.readInt64(z);
            this.bid_date = inputSerializedData.readInt32(z);
            this.min_bid_amount = inputSerializedData.readInt64(z);
            this.peer = TLRPC.Peer.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        this.acquired_count = inputSerializedData.readInt32(z);
    }
}
