package org.telegram.tgnet.tl;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* JADX INFO: loaded from: classes3.dex */
public final class TL_stars$TL_inputSavedStarGiftUser extends TL_stars$InputSavedStarGift {
    public int msg_id;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1764202389);
        outputSerializedData.writeInt32(this.msg_id);
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.msg_id = inputSerializedData.readInt32(z);
    }
}
