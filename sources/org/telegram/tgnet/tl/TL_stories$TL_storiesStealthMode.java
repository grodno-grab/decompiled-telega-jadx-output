package org.telegram.tgnet.tl;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* JADX INFO: loaded from: classes3.dex */
public class TL_stories$TL_storiesStealthMode extends TLObject {
    public int active_until_date;
    public int cooldown_until_date;
    public int flags;

    public static TL_stories$TL_storiesStealthMode TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return (TL_stories$TL_storiesStealthMode) TLObject.TLdeserialize(TL_stories$TL_storiesStealthMode.class, 1898850301 != i ? null : new TL_stories$TL_storiesStealthMode(), inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int int32 = inputSerializedData.readInt32(z);
        this.flags = int32;
        if ((int32 & 1) != 0) {
            this.active_until_date = inputSerializedData.readInt32(z);
        }
        if ((this.flags & 2) != 0) {
            this.cooldown_until_date = inputSerializedData.readInt32(z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1898850301);
        outputSerializedData.writeInt32(this.flags);
        if ((this.flags & 1) != 0) {
            outputSerializedData.writeInt32(this.active_until_date);
        }
        if ((this.flags & 2) != 0) {
            outputSerializedData.writeInt32(this.cooldown_until_date);
        }
    }
}
