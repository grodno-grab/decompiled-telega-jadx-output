package org.telegram.tgnet.tl;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* JADX INFO: loaded from: classes3.dex */
public abstract class TL_account$ReactionNotificationsFrom extends TLObject {
    public static TL_account$ReactionNotificationsFrom TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tL_account$TL_reactionNotificationsFromContacts;
        if (i == -1161583078) {
            tL_account$TL_reactionNotificationsFromContacts = new TL_account$TL_reactionNotificationsFromContacts();
        } else {
            tL_account$TL_reactionNotificationsFromContacts = i != 1268654752 ? null : new TL_account$TL_reactionNotificationsFromAll();
        }
        return (TL_account$ReactionNotificationsFrom) TLObject.TLdeserialize(TL_account$ReactionNotificationsFrom.class, tL_account$TL_reactionNotificationsFromContacts, inputSerializedData, i, z);
    }
}
