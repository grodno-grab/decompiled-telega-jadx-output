package org.telegram.tgnet.tl;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* JADX INFO: loaded from: classes3.dex */
public abstract class TL_stories$PrepaidGiveaway extends TLObject {
    public int boosts;
    public int date;
    public long id;
    public int quantity;

    public static TL_stories$PrepaidGiveaway TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tL_stories$TL_prepaidStarsGiveaway;
        if (i != -1700956192) {
            tL_stories$TL_prepaidStarsGiveaway = i != -1303143084 ? null : new TL_stories$TL_prepaidGiveaway();
        } else {
            tL_stories$TL_prepaidStarsGiveaway = new TL_stories$TL_prepaidStarsGiveaway();
        }
        return (TL_stories$PrepaidGiveaway) TLObject.TLdeserialize(TL_stories$PrepaidGiveaway.class, tL_stories$TL_prepaidStarsGiveaway, inputSerializedData, i, z);
    }
}
