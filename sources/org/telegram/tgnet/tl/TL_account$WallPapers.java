package org.telegram.tgnet.tl;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* JADX INFO: loaded from: classes3.dex */
public abstract class TL_account$WallPapers extends TLObject {
    public static TL_account$WallPapers TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tL_account$TL_wallPapers;
        if (i != -842824308) {
            tL_account$TL_wallPapers = i != 471437699 ? null : new TL_account$WallPapers() { // from class: org.telegram.tgnet.tl.TL_account$TL_wallPapersNotModified
                @Override // org.telegram.tgnet.TLObject
                public void serializeToStream(OutputSerializedData outputSerializedData) {
                    outputSerializedData.writeInt32(471437699);
                }
            };
        } else {
            tL_account$TL_wallPapers = new TL_account$TL_wallPapers();
        }
        return (TL_account$WallPapers) TLObject.TLdeserialize(TL_account$WallPapers.class, tL_account$TL_wallPapers, inputSerializedData, i, z);
    }
}
