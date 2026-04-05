package org.telegram.tgnet.tl;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* JADX INFO: loaded from: classes3.dex */
public abstract class TL_stars$InputSavedStarGift extends TLObject {
    public static TL_stars$InputSavedStarGift TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tL_stars$TL_inputSavedStarGiftChat;
        if (i == -251549057) {
            tL_stars$TL_inputSavedStarGiftChat = new TL_stars$TL_inputSavedStarGiftChat();
        } else if (i != 545636920) {
            tL_stars$TL_inputSavedStarGiftChat = i != 1764202389 ? null : new TL_stars$TL_inputSavedStarGiftUser();
        } else {
            tL_stars$TL_inputSavedStarGiftChat = new TL_stars$TL_inputSavedStarGiftSlug();
        }
        return (TL_stars$InputSavedStarGift) TLObject.TLdeserialize(TL_stars$InputSavedStarGift.class, tL_stars$TL_inputSavedStarGiftChat, inputSerializedData, i, z);
    }
}
