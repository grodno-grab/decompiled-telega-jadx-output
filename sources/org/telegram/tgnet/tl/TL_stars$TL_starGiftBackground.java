package org.telegram.tgnet.tl;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* JADX INFO: loaded from: classes3.dex */
public class TL_stars$TL_starGiftBackground extends TLObject {
    public int center_color;
    public int edge_color;
    public int text_color;

    public static TL_stars$TL_starGiftBackground TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return (TL_stars$TL_starGiftBackground) TLObject.TLdeserialize(TL_stars$TL_starGiftBackground.class, -1342872680 != i ? null : new TL_stars$TL_starGiftBackground(), inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1342872680);
        outputSerializedData.writeInt32(this.center_color);
        outputSerializedData.writeInt32(this.edge_color);
        outputSerializedData.writeInt32(this.text_color);
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.center_color = inputSerializedData.readInt32(z);
        this.edge_color = inputSerializedData.readInt32(z);
        this.text_color = inputSerializedData.readInt32(z);
    }
}
