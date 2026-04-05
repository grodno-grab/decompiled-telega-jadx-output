package org.telegram.tgnet.tl;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* JADX INFO: loaded from: classes3.dex */
public class TL_stories$TL_foundStory extends TLObject {
    public TLRPC.Peer peer;
    public TL_stories$StoryItem storyItem;

    public static TL_stories$TL_foundStory TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return (TL_stories$TL_foundStory) TLObject.TLdeserialize(TL_stories$TL_foundStory.class, -394605632 != i ? null : new TL_stories$TL_foundStory(), inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.peer = TLRPC.Peer.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.storyItem = TL_stories$StoryItem.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-394605632);
        this.peer.serializeToStream(outputSerializedData);
        this.storyItem.serializeToStream(outputSerializedData);
    }
}
