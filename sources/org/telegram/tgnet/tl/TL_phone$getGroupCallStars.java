package org.telegram.tgnet.tl;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;

/* JADX INFO: loaded from: classes3.dex */
public class TL_phone$getGroupCallStars extends TLMethod {
    public TLRPC.InputGroupCall call;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1868784386);
        this.call.serializeToStream(outputSerializedData);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TL_phone$groupCallStars deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_phone$groupCallStars.TLdeserialize(inputSerializedData, i, z);
    }
}
