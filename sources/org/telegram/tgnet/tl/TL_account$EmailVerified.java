package org.telegram.tgnet.tl;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* JADX INFO: loaded from: classes3.dex */
public abstract class TL_account$EmailVerified extends TLObject {
    public static TL_account$EmailVerified TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tL_account$TL_emailVerifiedLogin;
        if (i != -507835039) {
            tL_account$TL_emailVerifiedLogin = i != 731303195 ? null : new TL_account$EmailVerified() { // from class: org.telegram.tgnet.tl.TL_account$TL_emailVerified
                public String email;

                @Override // org.telegram.tgnet.TLObject
                public void readParams(InputSerializedData inputSerializedData2, boolean z2) {
                    this.email = inputSerializedData2.readString(z2);
                }

                @Override // org.telegram.tgnet.TLObject
                public void serializeToStream(OutputSerializedData outputSerializedData) {
                    outputSerializedData.writeInt32(731303195);
                    outputSerializedData.writeString(this.email);
                }
            };
        } else {
            tL_account$TL_emailVerifiedLogin = new TL_account$TL_emailVerifiedLogin();
        }
        return (TL_account$EmailVerified) TLObject.TLdeserialize(TL_account$EmailVerified.class, tL_account$TL_emailVerifiedLogin, inputSerializedData, i, z);
    }
}
