package org.telegram.tgnet.tl;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* JADX INFO: loaded from: classes3.dex */
public class TL_account$inputPasskeyCredentialPublicKey extends TLObject {
    public String id;
    public String raw_id;
    public TL_account$InputPasskeyResponse response;

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.id = inputSerializedData.readString(z);
        this.raw_id = inputSerializedData.readString(z);
        this.response = TL_account$InputPasskeyResponse.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1009235855);
        outputSerializedData.writeString(this.id);
        outputSerializedData.writeString(this.raw_id);
        this.response.serializeToStream(outputSerializedData);
    }
}
