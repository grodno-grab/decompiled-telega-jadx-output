package org.telegram.tgnet.tl;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* JADX INFO: loaded from: classes3.dex */
public class TL_account$passkeyLoginOptions extends TLObject {
    public TLRPC.TL_dataJSON options;

    public static TL_account$passkeyLoginOptions TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return (TL_account$passkeyLoginOptions) TLObject.TLdeserialize(TL_account$passkeyLoginOptions.class, i != -503089271 ? null : new TL_account$passkeyLoginOptions(), inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.options = TLRPC.TL_dataJSON.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-503089271);
        this.options.serializeToStream(outputSerializedData);
    }
}
