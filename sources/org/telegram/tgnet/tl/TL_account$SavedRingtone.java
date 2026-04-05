package org.telegram.tgnet.tl;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* JADX INFO: loaded from: classes3.dex */
public abstract class TL_account$SavedRingtone extends TLObject {
    public static TL_account$SavedRingtone TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tL_account$TL_savedRingtoneConverted;
        if (i != -1222230163) {
            tL_account$TL_savedRingtoneConverted = i != 523271863 ? null : new TL_account$TL_savedRingtoneConverted();
        } else {
            tL_account$TL_savedRingtoneConverted = new TL_account$SavedRingtone() { // from class: org.telegram.tgnet.tl.TL_account$TL_savedRingtone
                @Override // org.telegram.tgnet.TLObject
                public void serializeToStream(OutputSerializedData outputSerializedData) {
                    outputSerializedData.writeInt32(-1222230163);
                }
            };
        }
        return (TL_account$SavedRingtone) TLObject.TLdeserialize(TL_account$SavedRingtone.class, tL_account$TL_savedRingtoneConverted, inputSerializedData, i, z);
    }
}
