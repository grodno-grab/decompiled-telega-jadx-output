package org.telegram.tgnet.tl;

import org.telegram.messenger.MessagesStorage$$ExternalSyntheticLambda42;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.TLRPC$TL_updatePrivacy$$ExternalSyntheticLambda0;
import org.telegram.tgnet.Vector;

/* JADX INFO: loaded from: classes3.dex */
public class TL_stories$TL_storyItem extends TL_stories$StoryItem {
    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int int32 = inputSerializedData.readInt32(z);
        this.flags = int32;
        this.pinned = (int32 & 32) != 0;
        this.isPublic = (int32 & 128) != 0;
        this.close_friends = (int32 & 256) != 0;
        this.min = (int32 & 512) != 0;
        this.noforwards = (int32 & 1024) != 0;
        this.edited = (int32 & 2048) != 0;
        this.contacts = (int32 & 4096) != 0;
        this.selected_contacts = (int32 & 8192) != 0;
        this.out = (int32 & 65536) != 0;
        this.id = inputSerializedData.readInt32(z);
        this.date = inputSerializedData.readInt32(z);
        if ((this.flags & 262144) != 0) {
            this.from_id = TLRPC.Peer.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if ((this.flags & 131072) != 0) {
            this.fwd_from = TL_stories$StoryFwdHeader.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        this.expire_date = inputSerializedData.readInt32(z);
        if ((this.flags & 1) != 0) {
            this.caption = inputSerializedData.readString(z);
        }
        if ((this.flags & 2) != 0) {
            this.entities = Vector.deserialize(inputSerializedData, new MessagesStorage$$ExternalSyntheticLambda42(), z);
        }
        this.media = TLRPC.MessageMedia.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        if ((this.flags & 16384) != 0) {
            this.media_areas = Vector.deserialize(inputSerializedData, new TL_stories$TL_storyItem$$ExternalSyntheticLambda0(), z);
        }
        if ((this.flags & 4) != 0) {
            this.privacy = Vector.deserialize(inputSerializedData, new TLRPC$TL_updatePrivacy$$ExternalSyntheticLambda0(), z);
        }
        if ((this.flags & 8) != 0) {
            this.views = TL_stories$StoryViews.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if ((this.flags & 32768) != 0) {
            this.sent_reaction = TLRPC.Reaction.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_19)) {
            this.albums = Vector.deserializeInt(inputSerializedData, z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-302947087);
        int i = this.pinned ? this.flags | 32 : this.flags & (-33);
        this.flags = i;
        int i2 = this.isPublic ? i | 128 : i & (-129);
        this.flags = i2;
        int i3 = this.close_friends ? i2 | 256 : i2 & (-257);
        this.flags = i3;
        int i4 = this.min ? i3 | 512 : i3 & (-513);
        this.flags = i4;
        int i5 = this.noforwards ? i4 | 1024 : i4 & (-1025);
        this.flags = i5;
        int i6 = this.edited ? i5 | 2048 : i5 & (-2049);
        this.flags = i6;
        int i7 = this.contacts ? i6 | 4096 : i6 & (-4097);
        this.flags = i7;
        int i8 = this.selected_contacts ? i7 | 8192 : i7 & (-8193);
        this.flags = i8;
        int i9 = this.out ? i8 | 65536 : i8 & (-65537);
        this.flags = i9;
        int flag = TLObject.setFlag(i9, TLObject.FLAG_19, this.albums != null);
        this.flags = flag;
        outputSerializedData.writeInt32(flag);
        outputSerializedData.writeInt32(this.id);
        outputSerializedData.writeInt32(this.date);
        if ((this.flags & 262144) != 0) {
            this.from_id.serializeToStream(outputSerializedData);
        }
        if ((this.flags & 131072) != 0) {
            this.fwd_from.serializeToStream(outputSerializedData);
        }
        outputSerializedData.writeInt32(this.expire_date);
        if ((this.flags & 1) != 0) {
            outputSerializedData.writeString(this.caption);
        }
        if ((this.flags & 2) != 0) {
            Vector.serialize(outputSerializedData, this.entities);
        }
        this.media.serializeToStream(outputSerializedData);
        if ((this.flags & 16384) != 0) {
            Vector.serialize(outputSerializedData, this.media_areas);
        }
        if ((this.flags & 4) != 0) {
            Vector.serialize(outputSerializedData, this.privacy);
        }
        if ((this.flags & 8) != 0) {
            this.views.serializeToStream(outputSerializedData);
        }
        if ((this.flags & 32768) != 0) {
            this.sent_reaction.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_19)) {
            Vector.serializeInt(outputSerializedData, this.albums);
        }
    }
}
