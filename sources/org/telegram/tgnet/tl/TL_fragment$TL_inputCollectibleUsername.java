package org.telegram.tgnet.tl;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* JADX INFO: loaded from: classes3.dex */
public class TL_fragment$TL_inputCollectibleUsername extends TL_fragment$InputCollectible {
    public String username;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-476815191);
        outputSerializedData.writeString(this.username);
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.username = inputSerializedData.readString(z);
    }
}
