package org.telegram.tgnet.tl;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* JADX INFO: loaded from: classes3.dex */
public class TL_stories$TL_mediaAreaStarGift extends TL_stories$MediaArea {
    public String slug;

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.coordinates = TL_stories$MediaAreaCoordinates.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.slug = inputSerializedData.readString(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1468491885);
        this.coordinates.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.slug);
    }
}
