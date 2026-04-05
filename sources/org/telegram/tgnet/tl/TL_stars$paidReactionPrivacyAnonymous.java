package org.telegram.tgnet.tl;

import org.telegram.tgnet.OutputSerializedData;

/* JADX INFO: loaded from: classes3.dex */
public class TL_stars$paidReactionPrivacyAnonymous extends TL_stars$PaidReactionPrivacy {
    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(520887001);
    }
}
