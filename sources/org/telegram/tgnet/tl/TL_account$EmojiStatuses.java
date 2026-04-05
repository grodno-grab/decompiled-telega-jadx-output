package org.telegram.tgnet.tl;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* JADX INFO: loaded from: classes3.dex */
public abstract class TL_account$EmojiStatuses extends TLObject {
    public long hash;
    public ArrayList statuses = new ArrayList();

    public static TL_account$EmojiStatuses TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tL_account$TL_emojiStatuses;
        if (i != -1866176559) {
            tL_account$TL_emojiStatuses = i != -796072379 ? null : new TL_account$EmojiStatuses() { // from class: org.telegram.tgnet.tl.TL_account$TL_emojiStatusesNotModified
                @Override // org.telegram.tgnet.TLObject
                public void serializeToStream(OutputSerializedData outputSerializedData) {
                    outputSerializedData.writeInt32(-796072379);
                }
            };
        } else {
            tL_account$TL_emojiStatuses = new TL_account$TL_emojiStatuses();
        }
        return (TL_account$EmojiStatuses) TLObject.TLdeserialize(TL_account$EmojiStatuses.class, tL_account$TL_emojiStatuses, inputSerializedData, i, z);
    }
}
