package org.telegram.tgnet.tl;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* JADX INFO: loaded from: classes3.dex */
public abstract class TL_stars$StarGiftAuctionRound extends TLObject {
    public int current_window;
    public int duration;
    public int extend_top;
    public int num;

    public static TL_stars$StarGiftAuctionRound TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TL_stars$StarGiftAuctionRound tL_stars$StarGiftAuctionRound;
        if (i != 178266597) {
            tL_stars$StarGiftAuctionRound = i != 984483112 ? null : new TL_stars$StarGiftAuctionRound() { // from class: org.telegram.tgnet.tl.TL_stars$TL_starGiftAuctionRound
                @Override // org.telegram.tgnet.TLObject
                public void readParams(InputSerializedData inputSerializedData2, boolean z2) {
                    this.num = inputSerializedData2.readInt32(z2);
                    this.duration = inputSerializedData2.readInt32(z2);
                }

                @Override // org.telegram.tgnet.TLObject
                public void serializeToStream(OutputSerializedData outputSerializedData) {
                    outputSerializedData.writeInt32(984483112);
                    outputSerializedData.writeInt32(this.num);
                    outputSerializedData.writeInt32(this.duration);
                }
            };
        } else {
            tL_stars$StarGiftAuctionRound = new TL_stars$StarGiftAuctionRound() { // from class: org.telegram.tgnet.tl.TL_stars$TL_starGiftAuctionRoundExtendable
                @Override // org.telegram.tgnet.TLObject
                public void readParams(InputSerializedData inputSerializedData2, boolean z2) {
                    this.num = inputSerializedData2.readInt32(z2);
                    this.duration = inputSerializedData2.readInt32(z2);
                    this.extend_top = inputSerializedData2.readInt32(z2);
                    this.current_window = inputSerializedData2.readInt32(z2);
                }

                @Override // org.telegram.tgnet.TLObject
                public void serializeToStream(OutputSerializedData outputSerializedData) {
                    outputSerializedData.writeInt32(178266597);
                    outputSerializedData.writeInt32(this.num);
                    outputSerializedData.writeInt32(this.duration);
                    outputSerializedData.writeInt32(this.extend_top);
                    outputSerializedData.writeInt32(this.current_window);
                }
            };
        }
        return (TL_stars$StarGiftAuctionRound) TLObject.TLdeserialize(TL_stars$StarGiftAuctionRound.class, tL_stars$StarGiftAuctionRound, inputSerializedData, i, z);
    }
}
