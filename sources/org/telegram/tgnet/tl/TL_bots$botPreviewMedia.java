package org.telegram.tgnet.tl;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* JADX INFO: loaded from: classes3.dex */
public class TL_bots$botPreviewMedia extends TLObject {
    public int date;
    public TLRPC.MessageMedia media;

    public static TL_bots$botPreviewMedia TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return (TL_bots$botPreviewMedia) TLObject.TLdeserialize(TL_bots$botPreviewMedia.class, 602479523 != i ? null : new TL_bots$botPreviewMedia(), inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.date = inputSerializedData.readInt32(z);
        this.media = TLRPC.MessageMedia.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(602479523);
        outputSerializedData.writeInt32(this.date);
        this.media.serializeToStream(outputSerializedData);
    }
}
