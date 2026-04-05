package org.telegram.tgnet.tl;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* JADX INFO: loaded from: classes3.dex */
public class TL_account$sentEmailCode extends TLObject {
    public String email_pattern;
    public int length;

    public static TL_account$sentEmailCode TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return (TL_account$sentEmailCode) TLObject.TLdeserialize(TL_account$sentEmailCode.class, -2128640689 != i ? null : new TL_account$sentEmailCode(), inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.email_pattern = inputSerializedData.readString(z);
        this.length = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-2128640689);
        outputSerializedData.writeString(this.email_pattern);
        outputSerializedData.writeInt32(this.length);
    }
}
