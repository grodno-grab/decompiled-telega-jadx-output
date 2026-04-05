package org.telegram.tgnet.tl;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* JADX INFO: loaded from: classes3.dex */
public class TL_stars$TL_starGiftCollection extends TLObject {
    public int collection_id;
    public int flags;
    public int gifts_count;
    public long hash;
    public TLRPC.Document icon;
    public String title;

    public static TL_stars$TL_starGiftCollection TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return (TL_stars$TL_starGiftCollection) TLObject.TLdeserialize(TL_stars$TL_starGiftCollection.class, i == -1653926992 ? new TL_stars$TL_starGiftCollection() : null, inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.flags = inputSerializedData.readInt32(z);
        this.collection_id = inputSerializedData.readInt32(z);
        this.title = inputSerializedData.readString(z);
        if ((this.flags & 1) != 0) {
            this.icon = TLRPC.Document.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        this.gifts_count = inputSerializedData.readInt32(z);
        this.hash = inputSerializedData.readInt64(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1653926992);
        outputSerializedData.writeInt32(this.flags);
        outputSerializedData.writeInt32(this.collection_id);
        outputSerializedData.writeString(this.title);
        if ((this.flags & 1) != 0) {
            this.icon.serializeToStream(outputSerializedData);
        }
        outputSerializedData.writeInt32(this.gifts_count);
        outputSerializedData.writeInt64(this.hash);
    }
}
