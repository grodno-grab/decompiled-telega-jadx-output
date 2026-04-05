package org.telegram.tgnet.tl;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLRPC;

/* JADX INFO: loaded from: classes3.dex */
public class TL_account$inputPasskeyResponseLogin extends TL_account$InputPasskeyResponse {
    public byte[] authenticator_data;
    public TLRPC.TL_dataJSON client_data;
    public byte[] signature;
    public String user_handle;

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.client_data = TLRPC.TL_dataJSON.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.authenticator_data = inputSerializedData.readByteArray(z);
        this.signature = inputSerializedData.readByteArray(z);
        this.user_handle = inputSerializedData.readString(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1021329078);
        this.client_data.serializeToStream(outputSerializedData);
        outputSerializedData.writeByteArray(this.authenticator_data);
        outputSerializedData.writeByteArray(this.signature);
        outputSerializedData.writeString(this.user_handle);
    }
}
