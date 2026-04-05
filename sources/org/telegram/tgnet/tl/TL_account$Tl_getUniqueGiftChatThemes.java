package org.telegram.tgnet.tl;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;

/* JADX INFO: loaded from: classes3.dex */
public class TL_account$Tl_getUniqueGiftChatThemes extends TLMethod {
    public long hash;
    public int limit;
    public String offset;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-466818615);
        outputSerializedData.writeString(this.offset);
        outputSerializedData.writeInt32(this.limit);
        outputSerializedData.writeInt64(this.hash);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TL_account$ChatThemes deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_account$ChatThemes.TLdeserialize(inputSerializedData, i, z);
    }
}
