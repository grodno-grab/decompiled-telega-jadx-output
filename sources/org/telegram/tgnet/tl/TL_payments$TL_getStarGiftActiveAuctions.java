package org.telegram.tgnet.tl;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

/* JADX INFO: loaded from: classes3.dex */
public class TL_payments$TL_getStarGiftActiveAuctions extends TLMethod {
    public long hash;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1513074355);
        outputSerializedData.writeInt64(this.hash);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TL_payments$StarGiftActiveAuctions deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_payments$StarGiftActiveAuctions.TLdeserialize(inputSerializedData, i, z);
    }
}
