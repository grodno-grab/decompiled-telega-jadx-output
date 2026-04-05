package org.telegram.tgnet.tl;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* JADX INFO: loaded from: classes3.dex */
public class TL_account$paidMessagesRevenue extends TLObject {
    public long stars_amount;

    public static TL_account$paidMessagesRevenue TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return (TL_account$paidMessagesRevenue) TLObject.TLdeserialize(TL_account$paidMessagesRevenue.class, i != 504403720 ? null : new TL_account$paidMessagesRevenue(), inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.stars_amount = inputSerializedData.readInt64(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(504403720);
        outputSerializedData.writeInt64(this.stars_amount);
    }
}
