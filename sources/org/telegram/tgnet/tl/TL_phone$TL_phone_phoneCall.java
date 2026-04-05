package org.telegram.tgnet.tl;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC$TL_attachMenuBots$$ExternalSyntheticLambda1;
import org.telegram.tgnet.Vector;

/* JADX INFO: loaded from: classes3.dex */
public class TL_phone$TL_phone_phoneCall extends TLObject {
    public TL_phone$PhoneCall phone_call;
    public ArrayList users = new ArrayList();

    public static TL_phone$TL_phone_phoneCall TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return (TL_phone$TL_phone_phoneCall) TLObject.TLdeserialize(TL_phone$TL_phone_phoneCall.class, -326966976 != i ? null : new TL_phone$TL_phone_phoneCall(), inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.phone_call = TL_phone$PhoneCall.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.users = Vector.deserialize(inputSerializedData, new TLRPC$TL_attachMenuBots$$ExternalSyntheticLambda1(), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-326966976);
        this.phone_call.serializeToStream(outputSerializedData);
        Vector.serialize(outputSerializedData, this.users);
    }
}
