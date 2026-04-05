package org.telegram.tgnet.tl;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* JADX INFO: loaded from: classes3.dex */
public class TL_stories$canSendStoryCount extends TLObject {
    public int count_remains;

    public static TL_stories$canSendStoryCount TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return (TL_stories$canSendStoryCount) TLObject.TLdeserialize(TL_stories$canSendStoryCount.class, -1014513586 != i ? null : new TL_stories$canSendStoryCount(), inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1014513586);
        outputSerializedData.writeInt32(this.count_remains);
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.count_remains = inputSerializedData.readInt32(z);
    }
}
