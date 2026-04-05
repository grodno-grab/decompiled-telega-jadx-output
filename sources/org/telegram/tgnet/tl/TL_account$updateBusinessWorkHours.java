package org.telegram.tgnet.tl;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* JADX INFO: loaded from: classes3.dex */
public class TL_account$updateBusinessWorkHours extends TLObject {
    public TL_account$TL_businessWorkHours business_work_hours;
    public int flags;

    @Override // org.telegram.tgnet.TLObject
    public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.Bool.TLdeserialize(inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1258348646);
        outputSerializedData.writeInt32(this.flags);
        if ((this.flags & 1) != 0) {
            this.business_work_hours.serializeToStream(outputSerializedData);
        }
    }
}
