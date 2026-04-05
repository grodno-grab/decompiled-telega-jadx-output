package org.telegram.tgnet.tl;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* JADX INFO: loaded from: classes3.dex */
public class TL_forum$TL_messages_updatePinnedForumTopic extends TLObject {
    public TLRPC.InputPeer peer;
    public boolean pinned;
    public int topic_id;

    @Override // org.telegram.tgnet.TLObject
    public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.Updates.TLdeserialize(inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(392032849);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.topic_id);
        outputSerializedData.writeBool(this.pinned);
    }
}
