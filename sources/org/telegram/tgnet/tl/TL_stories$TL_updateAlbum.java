package org.telegram.tgnet.tl;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* JADX INFO: loaded from: classes3.dex */
public class TL_stories$TL_updateAlbum extends TLMethod {
    public ArrayList add_stories;
    public int album_id;
    public ArrayList delete_stories;
    public ArrayList order;
    public TLRPC.InputPeer peer;
    public String title;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1582455222);
        int flag = TLObject.setFlag(TLObject.setFlag(TLObject.setFlag(TLObject.setFlag(0, 1, this.title != null), 2, this.delete_stories != null), 4, this.add_stories != null), 8, this.order != null);
        outputSerializedData.writeInt32(flag);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.album_id);
        if (TLObject.hasFlag(flag, 1)) {
            outputSerializedData.writeString(this.title);
        }
        if (TLObject.hasFlag(flag, 2)) {
            Vector.serializeInt(outputSerializedData, this.delete_stories);
        }
        if (TLObject.hasFlag(flag, 4)) {
            Vector.serializeInt(outputSerializedData, this.add_stories);
        }
        if (TLObject.hasFlag(flag, 8)) {
            Vector.serializeInt(outputSerializedData, this.order);
        }
    }

    @Override // org.telegram.tgnet.TLMethod
    public TL_stories$TL_storyAlbum deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_stories$TL_storyAlbum.TLdeserialize(inputSerializedData, i, z);
    }
}
