package org.telegram.tgnet.tl;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* JADX INFO: loaded from: classes3.dex */
public abstract class TL_account$SavedMusicIds extends TLObject {
    public ArrayList ids = new ArrayList();

    public static TL_account$SavedMusicIds TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TL_account$SavedMusicIds tL_account$SavedMusicIds;
        if (i != -1718786506) {
            tL_account$SavedMusicIds = i != 1338514798 ? null : new TL_account$SavedMusicIds() { // from class: org.telegram.tgnet.tl.TL_account$TL_savedMusicIdsNotModified
                @Override // org.telegram.tgnet.TLObject
                public void serializeToStream(OutputSerializedData outputSerializedData) {
                    outputSerializedData.writeInt32(1338514798);
                }
            };
        } else {
            tL_account$SavedMusicIds = new TL_account$SavedMusicIds() { // from class: org.telegram.tgnet.tl.TL_account$TL_savedMusicIds
                @Override // org.telegram.tgnet.TLObject
                public void readParams(InputSerializedData inputSerializedData2, boolean z2) {
                    this.ids = Vector.deserializeLong(inputSerializedData2, z2);
                }

                @Override // org.telegram.tgnet.TLObject
                public void serializeToStream(OutputSerializedData outputSerializedData) {
                    outputSerializedData.writeInt32(-1718786506);
                    Vector.serializeLong(outputSerializedData, this.ids);
                }
            };
        }
        return (TL_account$SavedMusicIds) TLObject.TLdeserialize(TL_account$SavedMusicIds.class, tL_account$SavedMusicIds, inputSerializedData, i, z);
    }
}
