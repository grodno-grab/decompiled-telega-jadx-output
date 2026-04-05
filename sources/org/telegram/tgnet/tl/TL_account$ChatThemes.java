package org.telegram.tgnet.tl;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* JADX INFO: loaded from: classes3.dex */
public abstract class TL_account$ChatThemes extends TLObject {
    public static TL_account$ChatThemes TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return (TL_account$ChatThemes) TLObject.TLdeserialize(TL_account$ChatThemes.class, fromConstructor(i), inputSerializedData, i, z);
    }

    private static TL_account$ChatThemes fromConstructor(int i) {
        if (i == -1106673293) {
            return new TL_account$Tl_chatThemes();
        }
        if (i != -535699004) {
            return null;
        }
        return new TL_account$ChatThemes() { // from class: org.telegram.tgnet.tl.TL_account$TL_chatThemesNotModified
            @Override // org.telegram.tgnet.TLObject
            public void readParams(InputSerializedData inputSerializedData, boolean z) {
            }

            @Override // org.telegram.tgnet.TLObject
            public void serializeToStream(OutputSerializedData outputSerializedData) {
                outputSerializedData.writeInt32(-535699004);
            }
        };
    }
}
