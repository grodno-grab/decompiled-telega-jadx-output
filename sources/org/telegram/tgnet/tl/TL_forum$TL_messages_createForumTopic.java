package org.telegram.tgnet.tl;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* JADX INFO: loaded from: classes3.dex */
public class TL_forum$TL_messages_createForumTopic extends TLMethod {
    public int flags;
    public int icon_color;
    public long icon_emoji_id;
    public TLRPC.InputPeer peer;
    public long random_id;
    public TLRPC.InputPeer send_as;
    public String title;
    public boolean title_missing;

    @Override // org.telegram.tgnet.TLMethod
    public TLRPC.Updates deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.Updates.TLdeserialize(inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(798540757);
        int flag = TLObject.setFlag(this.flags, 4, this.send_as != null);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 16, this.title_missing);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.title);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeInt32(this.icon_color);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            outputSerializedData.writeInt64(this.icon_emoji_id);
        }
        outputSerializedData.writeInt64(this.random_id);
        if (TLObject.hasFlag(this.flags, 4)) {
            this.send_as.serializeToStream(outputSerializedData);
        }
    }
}
