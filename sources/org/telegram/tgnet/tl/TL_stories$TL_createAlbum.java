package org.telegram.tgnet.tl;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* JADX INFO: loaded from: classes3.dex */
public class TL_stories$TL_createAlbum extends TLMethod {
    public TLRPC.InputPeer peer;
    public ArrayList stories = new ArrayList();
    public String title;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1553754395);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeString(this.title);
        Vector.serializeInt(outputSerializedData, this.stories);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TL_stories$TL_storyAlbum deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_stories$TL_storyAlbum.TLdeserialize(inputSerializedData, i, z);
    }
}
