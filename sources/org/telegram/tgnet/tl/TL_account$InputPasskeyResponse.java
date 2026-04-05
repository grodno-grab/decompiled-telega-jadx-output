package org.telegram.tgnet.tl;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* JADX INFO: loaded from: classes3.dex */
public abstract class TL_account$InputPasskeyResponse extends TLObject {
    public static TL_account$InputPasskeyResponse TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tL_account$inputPasskeyResponseLogin;
        if (i != -1021329078) {
            tL_account$inputPasskeyResponseLogin = i != 1046713180 ? null : new TL_account$inputPasskeyResponseRegister();
        } else {
            tL_account$inputPasskeyResponseLogin = new TL_account$inputPasskeyResponseLogin();
        }
        return (TL_account$InputPasskeyResponse) TLObject.TLdeserialize(TL_account$InputPasskeyResponse.class, tL_account$inputPasskeyResponseLogin, inputSerializedData, i, z);
    }
}
