package org.telegram.tgnet.tl;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* JADX INFO: loaded from: classes3.dex */
public class TL_stats$TL_statsDateRangeDays extends TLObject {
    public int max_date;
    public int min_date;

    public static TL_stats$TL_statsDateRangeDays TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return (TL_stats$TL_statsDateRangeDays) TLObject.TLdeserialize(TL_stats$TL_statsDateRangeDays.class, -1237848657 != i ? null : new TL_stats$TL_statsDateRangeDays(), inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.min_date = inputSerializedData.readInt32(z);
        this.max_date = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1237848657);
        outputSerializedData.writeInt32(this.min_date);
        outputSerializedData.writeInt32(this.max_date);
    }
}
