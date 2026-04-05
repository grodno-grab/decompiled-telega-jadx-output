package org.telegram.tgnet.tl;

import org.telegram.messenger.utils.tlutils.AmountUtils$Currency;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;

/* JADX INFO: loaded from: classes3.dex */
public class TL_stars$TL_starsAmount extends TL_stars$StarsAmount {
    @Override // org.telegram.tgnet.tl.TL_stars$StarsAmount
    public AmountUtils$Currency getCurrency() {
        return AmountUtils$Currency.STARS;
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.amount = inputSerializedData.readInt64(z);
        this.nanos = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1145654109);
        outputSerializedData.writeInt64(this.amount);
        outputSerializedData.writeInt32(this.nanos);
    }
}
