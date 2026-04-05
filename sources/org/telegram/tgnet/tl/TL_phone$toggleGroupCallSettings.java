package org.telegram.tgnet.tl;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* JADX INFO: loaded from: classes3.dex */
public class TL_phone$toggleGroupCallSettings extends TLMethod {
    public TLRPC.InputGroupCall call;
    public Boolean join_muted;
    public Boolean messages_enabled;
    public boolean reset_invite_hash;
    public Long send_paid_messages_stars;

    @Override // org.telegram.tgnet.TLMethod
    public TLRPC.Updates deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.Updates.TLdeserialize(inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1757179150);
        int flag = TLObject.setFlag(TLObject.setFlag(TLObject.setFlag(TLObject.setFlag(0, 1, this.join_muted != null), 2, this.reset_invite_hash), 4, this.messages_enabled != null), 8, this.send_paid_messages_stars != null);
        outputSerializedData.writeInt32(flag);
        this.call.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(flag, 1)) {
            outputSerializedData.writeBool(this.join_muted.booleanValue());
        }
        if (TLObject.hasFlag(flag, 4)) {
            outputSerializedData.writeBool(this.messages_enabled.booleanValue());
        }
        if (TLObject.hasFlag(flag, 8)) {
            outputSerializedData.writeInt64(this.send_paid_messages_stars.longValue());
        }
    }
}
