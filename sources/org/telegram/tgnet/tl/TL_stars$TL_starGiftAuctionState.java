package org.telegram.tgnet.tl;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* JADX INFO: loaded from: classes3.dex */
public class TL_stars$TL_starGiftAuctionState extends TL_stars$StarGiftAuctionState {
    public int current_round;
    public int end_date;
    public int gifts_left;
    public int last_gift_num;
    public long min_bid_amount;
    public int next_round_at;
    public int start_date;
    public int total_rounds;
    public int version;
    public ArrayList bid_levels = new ArrayList();
    public ArrayList top_bidders = new ArrayList();
    public ArrayList rounds = new ArrayList();

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1998212710);
        outputSerializedData.writeInt32(this.version);
        outputSerializedData.writeInt32(this.start_date);
        outputSerializedData.writeInt32(this.end_date);
        outputSerializedData.writeInt64(this.min_bid_amount);
        Vector.serialize(outputSerializedData, this.bid_levels);
        Vector.serializeLong(outputSerializedData, this.top_bidders);
        outputSerializedData.writeInt32(this.next_round_at);
        outputSerializedData.writeInt32(this.last_gift_num);
        outputSerializedData.writeInt32(this.gifts_left);
        outputSerializedData.writeInt32(this.current_round);
        outputSerializedData.writeInt32(this.total_rounds);
        Vector.serialize(outputSerializedData, this.rounds);
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.version = inputSerializedData.readInt32(z);
        this.start_date = inputSerializedData.readInt32(z);
        this.end_date = inputSerializedData.readInt32(z);
        this.min_bid_amount = inputSerializedData.readInt64(z);
        this.bid_levels = Vector.deserialize(inputSerializedData, new Vector.TLDeserializer() { // from class: org.telegram.tgnet.tl.TL_stars$TL_starGiftAuctionState$$ExternalSyntheticLambda0
            @Override // org.telegram.tgnet.Vector.TLDeserializer
            public final TLObject deserialize(InputSerializedData inputSerializedData2, int i, boolean z2) {
                return TL_stars$TL_AuctionBidLevel.TLdeserialize(inputSerializedData2, i, z2);
            }
        }, z);
        this.top_bidders = Vector.deserializeLong(inputSerializedData, z);
        this.next_round_at = inputSerializedData.readInt32(z);
        this.last_gift_num = inputSerializedData.readInt32(z);
        this.gifts_left = inputSerializedData.readInt32(z);
        this.current_round = inputSerializedData.readInt32(z);
        this.total_rounds = inputSerializedData.readInt32(z);
        this.rounds = Vector.deserialize(inputSerializedData, new Vector.TLDeserializer() { // from class: org.telegram.tgnet.tl.TL_stars$TL_starGiftAuctionState$$ExternalSyntheticLambda1
            @Override // org.telegram.tgnet.Vector.TLDeserializer
            public final TLObject deserialize(InputSerializedData inputSerializedData2, int i, boolean z2) {
                return TL_stars$StarGiftAuctionRound.TLdeserialize(inputSerializedData2, i, z2);
            }
        }, z);
    }
}
