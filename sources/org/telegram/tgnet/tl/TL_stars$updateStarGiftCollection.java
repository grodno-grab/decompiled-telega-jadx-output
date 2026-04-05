package org.telegram.tgnet.tl;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* JADX INFO: loaded from: classes3.dex */
public class TL_stars$updateStarGiftCollection extends TLObject {
    public int collection_id;
    public int flags;
    public TLRPC.InputPeer peer;
    public String title;
    public ArrayList delete_stargift = new ArrayList();
    public ArrayList add_stargift = new ArrayList();
    public ArrayList order = new ArrayList();

    @Override // org.telegram.tgnet.TLObject
    public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_stars$TL_starGiftCollection.TLdeserialize(inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1339932391);
        outputSerializedData.writeInt32(this.flags);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.collection_id);
        if ((this.flags & 1) != 0) {
            outputSerializedData.writeString(this.title);
        }
        if ((this.flags & 2) != 0) {
            Vector.serialize(outputSerializedData, this.delete_stargift);
        }
        if ((this.flags & 4) != 0) {
            Vector.serialize(outputSerializedData, this.add_stargift);
        }
        if ((this.flags & 8) != 0) {
            Vector.serialize(outputSerializedData, this.order);
        }
    }
}
