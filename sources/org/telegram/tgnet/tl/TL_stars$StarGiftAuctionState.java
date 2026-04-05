package org.telegram.tgnet.tl;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* JADX INFO: loaded from: classes3.dex */
public abstract class TL_stars$StarGiftAuctionState extends TLObject {
    private static TL_stars$StarGiftAuctionState fromConstructor(int i) {
        if (i == -1758614593) {
            return new TL_stars$TL_starGiftAuctionStateFinished();
        }
        if (i == -30197422) {
            return new TL_stars$StarGiftAuctionState() { // from class: org.telegram.tgnet.tl.TL_stars$TL_starGiftAuctionStateNotModified
                @Override // org.telegram.tgnet.TLObject
                public void readParams(InputSerializedData inputSerializedData, boolean z) {
                }

                @Override // org.telegram.tgnet.TLObject
                public void serializeToStream(OutputSerializedData outputSerializedData) {
                    outputSerializedData.writeInt32(-30197422);
                }
            };
        }
        if (i != 1998212710) {
            return null;
        }
        return new TL_stars$TL_starGiftAuctionState();
    }

    public static TL_stars$StarGiftAuctionState TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return (TL_stars$StarGiftAuctionState) TLObject.TLdeserialize(TL_stars$StarGiftAuctionState.class, fromConstructor(i), inputSerializedData, i, z);
    }
}
