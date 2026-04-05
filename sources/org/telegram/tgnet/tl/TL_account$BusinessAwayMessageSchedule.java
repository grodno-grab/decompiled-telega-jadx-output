package org.telegram.tgnet.tl;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* JADX INFO: loaded from: classes3.dex */
public abstract class TL_account$BusinessAwayMessageSchedule extends TLObject {
    public static TL_account$BusinessAwayMessageSchedule TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tL_account$TL_businessAwayMessageScheduleOutsideWorkHours;
        if (i == -1007487743) {
            tL_account$TL_businessAwayMessageScheduleOutsideWorkHours = new TL_account$TL_businessAwayMessageScheduleOutsideWorkHours();
        } else if (i == -910564679) {
            tL_account$TL_businessAwayMessageScheduleOutsideWorkHours = new TL_account$TL_businessAwayMessageScheduleAlways();
        } else {
            tL_account$TL_businessAwayMessageScheduleOutsideWorkHours = i != -867328308 ? null : new TL_account$TL_businessAwayMessageScheduleCustom();
        }
        return (TL_account$BusinessAwayMessageSchedule) TLObject.TLdeserialize(TL_account$BusinessAwayMessageSchedule.class, tL_account$TL_businessAwayMessageScheduleOutsideWorkHours, inputSerializedData, i, z);
    }
}
