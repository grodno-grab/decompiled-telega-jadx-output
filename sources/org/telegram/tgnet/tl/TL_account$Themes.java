package org.telegram.tgnet.tl;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* JADX INFO: loaded from: classes3.dex */
public abstract class TL_account$Themes extends TLObject {
    public static TL_account$Themes TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tL_account$TL_themes;
        if (i == -1707242387) {
            tL_account$TL_themes = new TL_account$TL_themes();
        } else {
            tL_account$TL_themes = i != -199313886 ? null : new TL_account$Themes() { // from class: org.telegram.tgnet.tl.TL_account$TL_themesNotModified
                @Override // org.telegram.tgnet.TLObject
                public void serializeToStream(OutputSerializedData outputSerializedData) {
                    outputSerializedData.writeInt32(-199313886);
                }
            };
        }
        return (TL_account$Themes) TLObject.TLdeserialize(TL_account$Themes.class, tL_account$TL_themes, inputSerializedData, i, z);
    }
}
