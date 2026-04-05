package org.telegram.tgnet.tl;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* JADX INFO: loaded from: classes3.dex */
public abstract class TL_payments$StarGiftActiveAuctions extends TLObject {
    private static TL_payments$StarGiftActiveAuctions fromConstructor(int i) {
        if (i == -1359565892) {
            return new TL_payments$TL_starGiftActiveAuctions();
        }
        if (i != -617358640) {
            return null;
        }
        return new TL_payments$StarGiftActiveAuctions() { // from class: org.telegram.tgnet.tl.TL_payments$TL_starGiftActiveAuctionsNotModified
            @Override // org.telegram.tgnet.TLObject
            public void readParams(InputSerializedData inputSerializedData, boolean z) {
            }

            @Override // org.telegram.tgnet.TLObject
            public void serializeToStream(OutputSerializedData outputSerializedData) {
                outputSerializedData.writeInt32(-617358640);
            }
        };
    }

    public static TL_payments$StarGiftActiveAuctions TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return (TL_payments$StarGiftActiveAuctions) TLObject.TLdeserialize(TL_payments$StarGiftActiveAuctions.class, fromConstructor(i), inputSerializedData, i, z);
    }
}
