package org.telegram.tgnet.tl;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* JADX INFO: loaded from: classes3.dex */
public abstract class TL_account$ResetPasswordResult extends TLObject {
    public static TL_account$ResetPasswordResult TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tL_account$resetPasswordFailedWait;
        if (i == -478701471) {
            tL_account$resetPasswordFailedWait = new TL_account$resetPasswordFailedWait();
        } else if (i != -383330754) {
            tL_account$resetPasswordFailedWait = i != -370148227 ? null : new TL_account$resetPasswordRequestedWait();
        } else {
            tL_account$resetPasswordFailedWait = new TL_account$ResetPasswordResult() { // from class: org.telegram.tgnet.tl.TL_account$resetPasswordOk
                @Override // org.telegram.tgnet.TLObject
                public void serializeToStream(OutputSerializedData outputSerializedData) {
                    outputSerializedData.writeInt32(-383330754);
                }
            };
        }
        return (TL_account$ResetPasswordResult) TLObject.TLdeserialize(TL_account$ResetPasswordResult.class, tL_account$resetPasswordFailedWait, inputSerializedData, i, z);
    }
}
