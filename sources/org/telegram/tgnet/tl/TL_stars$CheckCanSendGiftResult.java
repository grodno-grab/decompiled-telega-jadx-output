package org.telegram.tgnet.tl;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* JADX INFO: loaded from: classes3.dex */
public abstract class TL_stars$CheckCanSendGiftResult extends TLObject {
    public static TL_stars$CheckCanSendGiftResult TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tL_stars$checkCanSendGiftResultFail;
        if (i != -706379148) {
            tL_stars$checkCanSendGiftResultFail = i != 927967149 ? null : new TL_stars$CheckCanSendGiftResult() { // from class: org.telegram.tgnet.tl.TL_stars$checkCanSendGiftResultOk
                @Override // org.telegram.tgnet.TLObject
                public void serializeToStream(OutputSerializedData outputSerializedData) {
                    outputSerializedData.writeInt32(927967149);
                }
            };
        } else {
            tL_stars$checkCanSendGiftResultFail = new TL_stars$checkCanSendGiftResultFail();
        }
        return (TL_stars$CheckCanSendGiftResult) TLObject.TLdeserialize(TL_stars$CheckCanSendGiftResult.class, tL_stars$checkCanSendGiftResultFail, inputSerializedData, i, z);
    }
}
