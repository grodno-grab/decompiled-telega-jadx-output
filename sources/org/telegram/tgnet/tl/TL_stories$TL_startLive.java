package org.telegram.tgnet.tl;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* JADX INFO: loaded from: classes3.dex */
public class TL_stories$TL_startLive extends TLMethod {
    public String caption;
    public int flags;
    public Boolean messages_enabled;
    public boolean noforwards;
    public TLRPC.InputPeer peer;
    public boolean pinned;
    public long random_id;
    public boolean rtmp_stream;
    public Long send_paid_messages_stars;
    public ArrayList entities = new ArrayList();
    public ArrayList privacy_rules = new ArrayList();

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-798372642);
        int flag = TLObject.setFlag(this.flags, 4, this.pinned);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 16, this.noforwards);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 32, this.rtmp_stream);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 64, this.messages_enabled != null);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, 128, this.send_paid_messages_stars != null);
        this.flags = flag5;
        outputSerializedData.writeInt32(flag5);
        this.peer.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeString(this.caption);
        }
        if (TLObject.hasFlag(this.flags, 2)) {
            Vector.serialize(outputSerializedData, this.entities);
        }
        Vector.serialize(outputSerializedData, this.privacy_rules);
        outputSerializedData.writeInt64(this.random_id);
        Boolean bool = this.messages_enabled;
        if (bool != null) {
            outputSerializedData.writeBool(bool.booleanValue());
        }
        Long l = this.send_paid_messages_stars;
        if (l != null) {
            outputSerializedData.writeInt64(l.longValue());
        }
    }

    @Override // org.telegram.tgnet.TLMethod
    public TLRPC.Updates deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.Updates.TLdeserialize(inputSerializedData, i, z);
    }
}
