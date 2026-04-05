package org.telegram.tgnet.tl;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* JADX INFO: loaded from: classes3.dex */
public class TL_stars$starGiftUpgradePreview extends TLObject {
    public ArrayList sample_attributes = new ArrayList();
    public ArrayList prices = new ArrayList();
    public ArrayList next_prices = new ArrayList();

    public static TL_stars$starGiftUpgradePreview TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return (TL_stars$starGiftUpgradePreview) TLObject.TLdeserialize(TL_stars$starGiftUpgradePreview.class, 1038213101 != i ? null : new TL_stars$starGiftUpgradePreview(), inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1038213101);
        Vector.serialize(outputSerializedData, this.sample_attributes);
        Vector.serialize(outputSerializedData, this.prices);
        Vector.serialize(outputSerializedData, this.next_prices);
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.sample_attributes = Vector.deserialize(inputSerializedData, new TL_stars$TL_starGiftUnique$$ExternalSyntheticLambda0(), z);
        this.prices = Vector.deserialize(inputSerializedData, new Vector.TLDeserializer() { // from class: org.telegram.tgnet.tl.TL_stars$starGiftUpgradePreview$$ExternalSyntheticLambda0
            @Override // org.telegram.tgnet.Vector.TLDeserializer
            public final TLObject deserialize(InputSerializedData inputSerializedData2, int i, boolean z2) {
                return TL_stars$StarGiftUpgradePrice.TLdeserialize(inputSerializedData2, i, z2);
            }
        }, z);
        this.next_prices = Vector.deserialize(inputSerializedData, new Vector.TLDeserializer() { // from class: org.telegram.tgnet.tl.TL_stars$starGiftUpgradePreview$$ExternalSyntheticLambda0
            @Override // org.telegram.tgnet.Vector.TLDeserializer
            public final TLObject deserialize(InputSerializedData inputSerializedData2, int i, boolean z2) {
                return TL_stars$StarGiftUpgradePrice.TLdeserialize(inputSerializedData2, i, z2);
            }
        }, z);
    }
}
