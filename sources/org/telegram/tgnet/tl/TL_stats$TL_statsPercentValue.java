package org.telegram.tgnet.tl;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* JADX INFO: loaded from: classes3.dex */
public class TL_stats$TL_statsPercentValue extends TLObject {
    public double part;
    public double total;

    public static TL_stats$TL_statsPercentValue TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return (TL_stats$TL_statsPercentValue) TLObject.TLdeserialize(TL_stats$TL_statsPercentValue.class, -875679776 != i ? null : new TL_stats$TL_statsPercentValue(), inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.part = inputSerializedData.readDouble(z);
        this.total = inputSerializedData.readDouble(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-875679776);
        outputSerializedData.writeDouble(this.part);
        outputSerializedData.writeDouble(this.total);
    }
}
