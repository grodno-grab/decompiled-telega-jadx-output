package org.telegram.tgnet.tl;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLRPC;

/* JADX INFO: loaded from: classes3.dex */
public class TL_stories$TL_stories_getAlbumStories extends TLMethod {
    public int album_id;
    public int limit;
    public int offset;
    public TLRPC.InputPeer peer;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1400869535);
        this.peer.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.album_id);
        outputSerializedData.writeInt32(this.offset);
        outputSerializedData.writeInt32(this.limit);
    }

    @Override // org.telegram.tgnet.TLMethod
    public TL_stories$TL_stories_stories deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_stories$TL_stories_stories.TLdeserialize(inputSerializedData, i, z);
    }
}
