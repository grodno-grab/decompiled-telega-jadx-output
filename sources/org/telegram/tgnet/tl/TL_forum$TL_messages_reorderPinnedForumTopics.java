package org.telegram.tgnet.tl;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* JADX INFO: loaded from: classes3.dex */
public class TL_forum$TL_messages_reorderPinnedForumTopics extends TLObject {
    public boolean force;
    public ArrayList order = new ArrayList();
    public TLRPC.InputPeer peer;

    @Override // org.telegram.tgnet.TLObject
    public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
        return TLRPC.Updates.TLdeserialize(inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(242762224);
        outputSerializedData.writeInt32(TLObject.setFlag(0, 1, this.force));
        this.peer.serializeToStream(outputSerializedData);
        Vector.serializeInt(outputSerializedData, this.order);
    }
}
