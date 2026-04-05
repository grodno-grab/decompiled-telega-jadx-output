package org.telegram.tgnet.tl;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* JADX INFO: loaded from: classes3.dex */
public class TL_bots$botVerification extends TLObject {
    public long bot_id;
    public String description;
    public long icon;

    public static TL_bots$botVerification TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return (TL_bots$botVerification) TLObject.TLdeserialize(TL_bots$botVerification.class, -113453988 != i ? null : new TL_bots$botVerification(), inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.bot_id = inputSerializedData.readInt64(z);
        this.icon = inputSerializedData.readInt64(z);
        this.description = inputSerializedData.readString(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-113453988);
        outputSerializedData.writeInt64(this.bot_id);
        outputSerializedData.writeInt64(this.icon);
        outputSerializedData.writeString(this.description);
    }
}
