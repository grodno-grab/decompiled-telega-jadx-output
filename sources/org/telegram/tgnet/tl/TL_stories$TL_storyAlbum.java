package org.telegram.tgnet.tl;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* JADX INFO: loaded from: classes3.dex */
public class TL_stories$TL_storyAlbum extends TLObject {
    public int album_id;
    public TLRPC.Photo icon_photo;
    public TLRPC.Document icon_video;
    public String title;

    public static TL_stories$TL_storyAlbum TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return (TL_stories$TL_storyAlbum) TLObject.TLdeserialize(TL_stories$TL_storyAlbum.class, i != -1826262950 ? null : new TL_stories$TL_storyAlbum(), inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int int32 = inputSerializedData.readInt32(z);
        this.album_id = inputSerializedData.readInt32(z);
        this.title = inputSerializedData.readString(z);
        if (TLObject.hasFlag(int32, 1)) {
            this.icon_photo = TLRPC.Photo.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(int32, 2)) {
            this.icon_video = TLRPC.Document.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1826262950);
        int flag = TLObject.setFlag(TLObject.setFlag(0, 1, this.icon_photo != null), 2, this.icon_video != null);
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeInt32(this.album_id);
        outputSerializedData.writeString(this.title);
        if (TLObject.hasFlag(flag, 1)) {
            this.icon_photo.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(flag, 2)) {
            this.icon_video.serializeToStream(outputSerializedData);
        }
    }
}
