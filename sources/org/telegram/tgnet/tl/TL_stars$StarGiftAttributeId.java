package org.telegram.tgnet.tl;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* JADX INFO: loaded from: classes3.dex */
public abstract class TL_stars$StarGiftAttributeId extends TLObject {
    public int backdrop_id;
    public long document_id;

    public static TL_stars$StarGiftAttributeId TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tL_stars$starGiftAttributeIdBackdrop;
        if (i == 520210263) {
            tL_stars$starGiftAttributeIdBackdrop = new TL_stars$starGiftAttributeIdBackdrop();
        } else if (i == 1219145276) {
            tL_stars$starGiftAttributeIdBackdrop = new TL_stars$starGiftAttributeIdModel();
        } else {
            tL_stars$starGiftAttributeIdBackdrop = i != 1242965043 ? null : new TL_stars$starGiftAttributeIdPattern();
        }
        return (TL_stars$StarGiftAttributeId) TLObject.TLdeserialize(TL_stars$StarGiftAttributeId.class, tL_stars$starGiftAttributeIdBackdrop, inputSerializedData, i, z);
    }
}
