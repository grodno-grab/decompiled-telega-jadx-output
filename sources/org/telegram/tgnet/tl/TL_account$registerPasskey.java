package org.telegram.tgnet.tl;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

/* JADX INFO: loaded from: classes3.dex */
public class TL_account$registerPasskey extends TLMethod {
    public TL_account$inputPasskeyCredentialPublicKey credential;

    @Override // org.telegram.tgnet.TLMethod
    public TL_account$Passkey deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_account$Passkey.TLdeserialize(inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1437867990);
        this.credential.serializeToStream(outputSerializedData);
    }
}
