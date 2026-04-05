package org.telegram.tgnet.tl;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* JADX INFO: loaded from: classes3.dex */
public class TL_account$passkeyRegistrationOptions extends TLObject {
    public TLRPC.TL_dataJSON options;

    public static TL_account$passkeyRegistrationOptions TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return (TL_account$passkeyRegistrationOptions) TLObject.TLdeserialize(TL_account$passkeyRegistrationOptions.class, i != -513057567 ? null : new TL_account$passkeyRegistrationOptions(), inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.options = TLRPC.TL_dataJSON.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-513057567);
        this.options.serializeToStream(outputSerializedData);
    }
}
