package org.telegram.tgnet.tl;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

/* JADX INFO: loaded from: classes3.dex */
public class TL_account$getChatThemes extends TLMethod {
    public long hash;

    @Override // org.telegram.tgnet.TLMethod
    public TL_account$Themes deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_account$Themes.TLdeserialize(inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-700916087);
        outputSerializedData.writeInt64(this.hash);
    }
}
