package org.telegram.tgnet.tl;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* JADX INFO: loaded from: classes3.dex */
public abstract class TL_stars$StarGifts extends TLObject {
    public static TL_stars$StarGifts TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tL_stars$TL_starGifts;
        if (i != -1551326360) {
            tL_stars$TL_starGifts = i != 785918357 ? null : new TL_stars$TL_starGifts();
        } else {
            tL_stars$TL_starGifts = new TL_stars$StarGifts() { // from class: org.telegram.tgnet.tl.TL_stars$TL_starGiftsNotModified
                @Override // org.telegram.tgnet.TLObject
                public void readParams(InputSerializedData inputSerializedData2, boolean z2) {
                }

                @Override // org.telegram.tgnet.TLObject
                public void serializeToStream(OutputSerializedData outputSerializedData) {
                    outputSerializedData.writeInt32(-1551326360);
                }
            };
        }
        return (TL_stars$StarGifts) TLObject.TLdeserialize(TL_stars$StarGifts.class, tL_stars$TL_starGifts, inputSerializedData, i, z);
    }
}
