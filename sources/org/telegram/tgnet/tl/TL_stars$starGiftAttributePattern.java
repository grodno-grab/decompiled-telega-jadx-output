package org.telegram.tgnet.tl;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;

/* JADX INFO: loaded from: classes3.dex */
public class TL_stars$starGiftAttributePattern extends TL_stars$StarGiftAttribute {
    public TLRPC.Document document;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(330104601);
        outputSerializedData.writeString(this.name);
        this.document.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.rarity_permille);
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.name = inputSerializedData.readString(z);
        this.document = TLRPC.Document.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.rarity_permille = inputSerializedData.readInt32(z);
    }
}
