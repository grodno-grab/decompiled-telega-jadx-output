package org.telegram.tgnet.tl;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* JADX INFO: loaded from: classes3.dex */
public final class TL_stars$starGiftWithdrawalUrl extends TLObject {
    public String url;

    public static TL_stars$starGiftWithdrawalUrl TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return (TL_stars$starGiftWithdrawalUrl) TLObject.TLdeserialize(TL_stars$starGiftWithdrawalUrl.class, -2069218660 != i ? null : new TL_stars$starGiftWithdrawalUrl(), inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.url = inputSerializedData.readString(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-2069218660);
        outputSerializedData.writeString(this.url);
    }
}
