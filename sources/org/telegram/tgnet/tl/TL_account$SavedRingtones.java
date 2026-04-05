package org.telegram.tgnet.tl;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* JADX INFO: loaded from: classes3.dex */
public abstract class TL_account$SavedRingtones extends TLObject {
    public static TL_account$SavedRingtones TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tL_account$TL_savedRingtones;
        if (i != -1041683259) {
            tL_account$TL_savedRingtones = i != -67704655 ? null : new TL_account$SavedRingtones() { // from class: org.telegram.tgnet.tl.TL_account$TL_savedRingtonesNotModified
                @Override // org.telegram.tgnet.TLObject
                public void serializeToStream(OutputSerializedData outputSerializedData) {
                    outputSerializedData.writeInt32(-67704655);
                }
            };
        } else {
            tL_account$TL_savedRingtones = new TL_account$TL_savedRingtones();
        }
        return (TL_account$SavedRingtones) TLObject.TLdeserialize(TL_account$SavedRingtones.class, tL_account$TL_savedRingtones, inputSerializedData, i, z);
    }
}
