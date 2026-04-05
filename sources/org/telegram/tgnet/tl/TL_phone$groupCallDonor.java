package org.telegram.tgnet.tl;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* JADX INFO: loaded from: classes3.dex */
public class TL_phone$groupCallDonor extends TLObject {
    public boolean anonymous;
    public int flags;
    public boolean my;
    public TLRPC.Peer peer_id;
    public long stars;
    public boolean top;

    public static TL_phone$groupCallDonor TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return (TL_phone$groupCallDonor) TLObject.TLdeserialize(TL_phone$groupCallDonor.class, i == -297595771 ? new TL_phone$groupCallDonor() : null, inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-297595771);
        int flag = TLObject.setFlag(this.flags, 1, this.top);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 2, this.my);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 4, this.anonymous);
        this.flags = flag3;
        outputSerializedData.writeInt32(flag3);
        if (TLObject.hasFlag(this.flags, 8)) {
            this.peer_id.serializeToStream(outputSerializedData);
        }
        outputSerializedData.writeInt64(this.stars);
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int int32 = inputSerializedData.readInt32(z);
        this.flags = int32;
        this.top = TLObject.hasFlag(int32, 1);
        this.my = TLObject.hasFlag(this.flags, 2);
        this.anonymous = TLObject.hasFlag(this.flags, 4);
        if (TLObject.hasFlag(this.flags, 8)) {
            this.peer_id = TLRPC.Peer.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        this.stars = inputSerializedData.readInt64(z);
    }
}
