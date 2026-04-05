package org.telegram.tgnet.tl;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC$TL_attachMenuBots$$ExternalSyntheticLambda1;
import org.telegram.tgnet.TLRPC$TL_channels_adminLogResults$$ExternalSyntheticLambda1;
import org.telegram.tgnet.Vector;

/* JADX INFO: loaded from: classes3.dex */
public class TL_stars$resaleStarGifts extends TLObject {
    public long attributes_hash;
    public int count;
    public int flags;
    public String next_offset;
    public ArrayList gifts = new ArrayList();
    public ArrayList attributes = new ArrayList();
    public ArrayList chats = new ArrayList();
    public ArrayList counters = new ArrayList();
    public ArrayList users = new ArrayList();

    public static TL_stars$resaleStarGifts TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return (TL_stars$resaleStarGifts) TLObject.TLdeserialize(TL_stars$resaleStarGifts.class, -1803939105 != i ? null : new TL_stars$resaleStarGifts(), inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.count = inputSerializedData.readInt32(z);
        this.gifts = Vector.deserialize(inputSerializedData, new TL_stars$TL_starGifts$$ExternalSyntheticLambda0(), z);
        if ((this.flags & 1) != 0) {
            this.next_offset = inputSerializedData.readString(z);
        }
        if ((this.flags & 2) != 0) {
            this.attributes = Vector.deserialize(inputSerializedData, new TL_stars$TL_starGiftUnique$$ExternalSyntheticLambda0(), z);
            this.attributes_hash = inputSerializedData.readInt64(z);
        }
        this.chats = Vector.deserialize(inputSerializedData, new TLRPC$TL_channels_adminLogResults$$ExternalSyntheticLambda1(), z);
        if ((this.flags & 4) != 0) {
            this.counters = Vector.deserialize(inputSerializedData, new Vector.TLDeserializer() { // from class: org.telegram.tgnet.tl.TL_stars$resaleStarGifts$$ExternalSyntheticLambda0
                @Override // org.telegram.tgnet.Vector.TLDeserializer
                public final TLObject deserialize(InputSerializedData inputSerializedData2, int i, boolean z2) {
                    return TL_stars$starGiftAttributeCounter.TLdeserialize(inputSerializedData2, i, z2);
                }
            }, z);
        }
        this.users = Vector.deserialize(inputSerializedData, new TLRPC$TL_attachMenuBots$$ExternalSyntheticLambda1(), z);
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1803939105);
        outputSerializedData.writeInt32(this.flags);
        outputSerializedData.writeInt32(this.count);
        Vector.serialize(outputSerializedData, this.gifts);
        if ((this.flags & 1) != 0) {
            outputSerializedData.writeString(this.next_offset);
        }
        if ((this.flags & 2) != 0) {
            Vector.serialize(outputSerializedData, this.attributes);
            outputSerializedData.writeInt64(this.attributes_hash);
        }
        Vector.serialize(outputSerializedData, this.chats);
        if ((this.flags & 4) != 0) {
            Vector.serialize(outputSerializedData, this.counters);
        }
        Vector.serialize(outputSerializedData, this.users);
    }
}
