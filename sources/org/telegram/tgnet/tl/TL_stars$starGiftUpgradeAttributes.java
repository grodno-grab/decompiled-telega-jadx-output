package org.telegram.tgnet.tl;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* JADX INFO: loaded from: classes3.dex */
public class TL_stars$starGiftUpgradeAttributes extends TLObject {
    public ArrayList attributes = new ArrayList();

    public static TL_stars$starGiftUpgradeAttributes TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return (TL_stars$starGiftUpgradeAttributes) TLObject.TLdeserialize(TL_stars$starGiftUpgradeAttributes.class, 1187439471 != i ? null : new TL_stars$starGiftUpgradeAttributes(), inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1187439471);
        Vector.serialize(outputSerializedData, this.attributes);
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.attributes = Vector.deserialize(inputSerializedData, (Vector.TLDeserializer) new TL_stars$TL_starGiftUnique$$ExternalSyntheticLambda0(), false);
    }
}
