package org.telegram.tgnet.tl;

import org.telegram.messenger.DialogObject;
import org.telegram.messenger.UserObject;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* JADX INFO: loaded from: classes3.dex */
public abstract class TL_stars$PaidReactionPrivacy extends TLObject {
    public TLRPC.InputPeer peer;

    public static TL_stars$PaidReactionPrivacy TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tL_stars$paidReactionPrivacyPeer;
        if (i == -596837136) {
            tL_stars$paidReactionPrivacyPeer = new TL_stars$paidReactionPrivacyPeer();
        } else if (i != 520887001) {
            tL_stars$paidReactionPrivacyPeer = i != 543872158 ? null : new TL_stars$paidReactionPrivacyDefault();
        } else {
            tL_stars$paidReactionPrivacyPeer = new TL_stars$paidReactionPrivacyAnonymous();
        }
        return (TL_stars$PaidReactionPrivacy) TLObject.TLdeserialize(TL_stars$PaidReactionPrivacy.class, tL_stars$paidReactionPrivacyPeer, inputSerializedData, i, z);
    }

    public long getDialogId() {
        if (this instanceof TL_stars$paidReactionPrivacyDefault) {
            return 0L;
        }
        if (this instanceof TL_stars$paidReactionPrivacyAnonymous) {
            return UserObject.ANONYMOUS;
        }
        if (this instanceof TL_stars$paidReactionPrivacyPeer) {
            return DialogObject.getPeerDialogId(this.peer);
        }
        return 0L;
    }
}
