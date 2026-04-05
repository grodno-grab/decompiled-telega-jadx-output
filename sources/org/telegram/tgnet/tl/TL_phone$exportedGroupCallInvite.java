package org.telegram.tgnet.tl;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* JADX INFO: loaded from: classes3.dex */
public class TL_phone$exportedGroupCallInvite extends TLObject {
    public String link;

    public static TL_phone$exportedGroupCallInvite TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return (TL_phone$exportedGroupCallInvite) TLObject.TLdeserialize(TL_phone$exportedGroupCallInvite.class, 541839704 != i ? null : new TL_phone$exportedGroupCallInvite(), inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.link = inputSerializedData.readString(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(541839704);
        outputSerializedData.writeString(this.link);
    }
}
