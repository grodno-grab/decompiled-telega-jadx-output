package org.telegram.tgnet.tl;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

/* JADX INFO: loaded from: classes3.dex */
public class TL_account$initPasskeyLogin extends TLMethod {
    public String api_hash;
    public int api_id;

    @Override // org.telegram.tgnet.TLMethod
    public TL_account$passkeyLoginOptions deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_account$passkeyLoginOptions.TLdeserialize(inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1368051895);
        outputSerializedData.writeInt32(this.api_id);
        outputSerializedData.writeString(this.api_hash);
    }
}
