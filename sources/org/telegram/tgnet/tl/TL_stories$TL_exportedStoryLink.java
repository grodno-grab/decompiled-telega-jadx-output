package org.telegram.tgnet.tl;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* JADX INFO: loaded from: classes3.dex */
public class TL_stories$TL_exportedStoryLink extends TLObject {
    public String link;

    public static TL_stories$TL_exportedStoryLink TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return (TL_stories$TL_exportedStoryLink) TLObject.TLdeserialize(TL_stories$TL_exportedStoryLink.class, 1070138683 != i ? null : new TL_stories$TL_exportedStoryLink(), inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.link = inputSerializedData.readString(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1070138683);
        outputSerializedData.writeString(this.link);
    }
}
