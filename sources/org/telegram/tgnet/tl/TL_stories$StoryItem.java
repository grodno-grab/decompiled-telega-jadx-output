package org.telegram.tgnet.tl;

import java.util.ArrayList;
import org.telegram.messenger.MessagesStorage$$ExternalSyntheticLambda42;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.TLRPC$TL_updatePrivacy$$ExternalSyntheticLambda0;
import org.telegram.tgnet.Vector;
import org.telegram.ui.Stories.recorder.StoryPrivacyBottomSheet;

/* JADX INFO: loaded from: classes3.dex */
public abstract class TL_stories$StoryItem extends TLObject {
    public ArrayList albums;
    public String attachPath;
    public String caption;
    public boolean close_friends;
    public boolean contacts;
    public int date;
    public String detectedLng;
    public long dialogId;
    public boolean edited;
    public int expire_date;
    public int fileReference;
    public String firstFramePath;
    public int flags;
    public TLRPC.Peer from_id;
    public TL_stories$StoryFwdHeader fwd_from;
    public int id;
    public boolean isPublic;
    public boolean justUploaded;
    public long lastUpdateTime;
    public TLRPC.MessageMedia media;
    public int messageId;
    public int messageType;
    public boolean min;
    public boolean noforwards;
    public boolean out;
    public StoryPrivacyBottomSheet.StoryPrivacy parsedPrivacy;
    public boolean pinned;
    public boolean selected_contacts;
    public TLRPC.Reaction sent_reaction;
    public boolean translated;
    public String translatedLng;
    public TLRPC.TL_textWithEntities translatedText;
    public TL_stories$StoryViews views;
    public ArrayList entities = new ArrayList();
    public ArrayList media_areas = new ArrayList();
    public ArrayList privacy = new ArrayList();

    public static TL_stories$StoryItem TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tL_stories$TL_storyItem;
        switch (i) {
            case -1352440415:
                tL_stories$TL_storyItem = new TL_stories$TL_storyItem() { // from class: org.telegram.tgnet.tl.TL_stories$TL_storyItem_layer174
                    @Override // org.telegram.tgnet.tl.TL_stories$TL_storyItem, org.telegram.tgnet.TLObject
                    public void readParams(InputSerializedData inputSerializedData2, boolean z2) {
                        int int32 = inputSerializedData2.readInt32(z2);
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
                        this.id = inputSerializedData2.readInt32(z2);
                        this.date = inputSerializedData2.readInt32(z2);
                        if ((this.flags & 131072) != 0) {
                            this.fwd_from = TL_stories$StoryFwdHeader.TLdeserialize(inputSerializedData2, inputSerializedData2.readInt32(z2), z2);
                        }
                        this.expire_date = inputSerializedData2.readInt32(z2);
                        if ((this.flags & 1) != 0) {
                            this.caption = inputSerializedData2.readString(z2);
                        }
                        if ((this.flags & 2) != 0) {
                            this.entities = Vector.deserialize(inputSerializedData2, new MessagesStorage$$ExternalSyntheticLambda42(), z2);
                        }
                        this.media = TLRPC.MessageMedia.TLdeserialize(inputSerializedData2, inputSerializedData2.readInt32(z2), z2);
                        if ((this.flags & 16384) != 0) {
                            this.media_areas = Vector.deserialize(inputSerializedData2, new TL_stories$TL_storyItem$$ExternalSyntheticLambda0(), z2);
                        }
                        if ((this.flags & 4) != 0) {
                            this.privacy = Vector.deserialize(inputSerializedData2, new TLRPC$TL_updatePrivacy$$ExternalSyntheticLambda0(), z2);
                        }
                        if ((this.flags & 8) != 0) {
                            this.views = TL_stories$StoryViews.TLdeserialize(inputSerializedData2, inputSerializedData2.readInt32(z2), z2);
                        }
                        if ((this.flags & 32768) != 0) {
                            this.sent_reaction = TLRPC.Reaction.TLdeserialize(inputSerializedData2, inputSerializedData2.readInt32(z2), z2);
                        }
                    }

                    @Override // org.telegram.tgnet.tl.TL_stories$TL_storyItem, org.telegram.tgnet.TLObject
                    public void serializeToStream(OutputSerializedData outputSerializedData) {
                        outputSerializedData.writeInt32(-1352440415);
                        int i2 = this.pinned ? this.flags | 32 : this.flags & (-33);
                        this.flags = i2;
                        int i3 = this.isPublic ? i2 | 128 : i2 & (-129);
                        this.flags = i3;
                        int i4 = this.close_friends ? i3 | 256 : i3 & (-257);
                        this.flags = i4;
                        int i5 = this.min ? i4 | 512 : i4 & (-513);
                        this.flags = i5;
                        int i6 = this.noforwards ? i5 | 1024 : i5 & (-1025);
                        this.flags = i6;
                        int i7 = this.edited ? i6 | 2048 : i6 & (-2049);
                        this.flags = i7;
                        int i8 = this.contacts ? i7 | 4096 : i7 & (-4097);
                        this.flags = i8;
                        int i9 = this.selected_contacts ? i8 | 8192 : i8 & (-8193);
                        this.flags = i9;
                        int i10 = this.out ? i9 | 65536 : i9 & (-65537);
                        this.flags = i10;
                        outputSerializedData.writeInt32(i10);
                        outputSerializedData.writeInt32(this.id);
                        outputSerializedData.writeInt32(this.date);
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
                    }
                };
                break;
            case -302947087:
                tL_stories$TL_storyItem = new TL_stories$TL_storyItem();
                break;
            case -5388013:
                tL_stories$TL_storyItem = new TL_stories$StoryItem() { // from class: org.telegram.tgnet.tl.TL_stories$TL_storyItemSkipped
                    public boolean live;

                    @Override // org.telegram.tgnet.TLObject
                    public void readParams(InputSerializedData inputSerializedData2, boolean z2) {
                        int int32 = inputSerializedData2.readInt32(z2);
                        this.flags = int32;
                        this.close_friends = TLObject.hasFlag(int32, 256);
                        this.live = TLObject.hasFlag(this.flags, 512);
                        this.id = inputSerializedData2.readInt32(z2);
                        this.date = inputSerializedData2.readInt32(z2);
                        this.expire_date = inputSerializedData2.readInt32(z2);
                    }

                    @Override // org.telegram.tgnet.TLObject
                    public void serializeToStream(OutputSerializedData outputSerializedData) {
                        outputSerializedData.writeInt32(-5388013);
                        int flag = TLObject.setFlag(this.flags, 256, this.close_friends);
                        this.flags = flag;
                        int flag2 = TLObject.setFlag(flag, 512, this.live);
                        this.flags = flag2;
                        outputSerializedData.writeInt32(flag2);
                        outputSerializedData.writeInt32(this.id);
                        outputSerializedData.writeInt32(this.date);
                        outputSerializedData.writeInt32(this.expire_date);
                    }
                };
                break;
            case 1153718222:
                tL_stories$TL_storyItem = new TL_stories$TL_storyItem() { // from class: org.telegram.tgnet.tl.TL_stories$TL_storyItem_layer166
                    @Override // org.telegram.tgnet.tl.TL_stories$TL_storyItem, org.telegram.tgnet.TLObject
                    public void readParams(InputSerializedData inputSerializedData2, boolean z2) {
                        int int32 = inputSerializedData2.readInt32(z2);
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
                        this.id = inputSerializedData2.readInt32(z2);
                        this.date = inputSerializedData2.readInt32(z2);
                        this.expire_date = inputSerializedData2.readInt32(z2);
                        if ((this.flags & 1) != 0) {
                            this.caption = inputSerializedData2.readString(z2);
                        }
                        if ((this.flags & 2) != 0) {
                            this.entities = Vector.deserialize(inputSerializedData2, new MessagesStorage$$ExternalSyntheticLambda42(), z2);
                        }
                        this.media = TLRPC.MessageMedia.TLdeserialize(inputSerializedData2, inputSerializedData2.readInt32(z2), z2);
                        if ((this.flags & 16384) != 0) {
                            this.media_areas = Vector.deserialize(inputSerializedData2, new TL_stories$TL_storyItem$$ExternalSyntheticLambda0(), z2);
                        }
                        if ((this.flags & 4) != 0) {
                            this.privacy = Vector.deserialize(inputSerializedData2, new TLRPC$TL_updatePrivacy$$ExternalSyntheticLambda0(), z2);
                        }
                        if ((this.flags & 8) != 0) {
                            this.views = TL_stories$StoryViews.TLdeserialize(inputSerializedData2, inputSerializedData2.readInt32(z2), z2);
                        }
                        if ((this.flags & 32768) != 0) {
                            this.sent_reaction = TLRPC.Reaction.TLdeserialize(inputSerializedData2, inputSerializedData2.readInt32(z2), z2);
                        }
                    }

                    @Override // org.telegram.tgnet.tl.TL_stories$TL_storyItem, org.telegram.tgnet.TLObject
                    public void serializeToStream(OutputSerializedData outputSerializedData) {
                        outputSerializedData.writeInt32(1153718222);
                        int i2 = this.pinned ? this.flags | 32 : this.flags & (-33);
                        this.flags = i2;
                        int i3 = this.isPublic ? i2 | 128 : i2 & (-129);
                        this.flags = i3;
                        int i4 = this.close_friends ? i3 | 256 : i3 & (-257);
                        this.flags = i4;
                        int i5 = this.min ? i4 | 512 : i4 & (-513);
                        this.flags = i5;
                        int i6 = this.noforwards ? i5 | 1024 : i5 & (-1025);
                        this.flags = i6;
                        int i7 = this.edited ? i6 | 2048 : i6 & (-2049);
                        this.flags = i7;
                        int i8 = this.contacts ? i7 | 4096 : i7 & (-4097);
                        this.flags = i8;
                        int i9 = this.selected_contacts ? i8 | 8192 : i8 & (-8193);
                        this.flags = i9;
                        int i10 = this.out ? i9 | 65536 : i9 & (-65537);
                        this.flags = i10;
                        outputSerializedData.writeInt32(i10);
                        outputSerializedData.writeInt32(this.id);
                        outputSerializedData.writeInt32(this.date);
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
                    }
                };
                break;
            case 1374088783:
                tL_stories$TL_storyItem = new TL_stories$TL_storyItemDeleted();
                break;
            case 1445635639:
                tL_stories$TL_storyItem = new TL_stories$TL_storyItem() { // from class: org.telegram.tgnet.tl.TL_stories$TL_storyItem_layer160
                    @Override // org.telegram.tgnet.tl.TL_stories$TL_storyItem, org.telegram.tgnet.TLObject
                    public void readParams(InputSerializedData inputSerializedData2, boolean z2) {
                        int int32 = inputSerializedData2.readInt32(z2);
                        this.flags = int32;
                        this.pinned = (int32 & 32) != 0;
                        this.isPublic = (int32 & 128) != 0;
                        this.close_friends = (int32 & 256) != 0;
                        this.min = (int32 & 512) != 0;
                        this.noforwards = (int32 & 1024) != 0;
                        this.edited = (int32 & 2048) != 0;
                        this.contacts = (int32 & 4096) != 0;
                        this.selected_contacts = (int32 & 8192) != 0;
                        this.id = inputSerializedData2.readInt32(z2);
                        this.date = inputSerializedData2.readInt32(z2);
                        this.expire_date = inputSerializedData2.readInt32(z2);
                        if ((this.flags & 1) != 0) {
                            this.caption = inputSerializedData2.readString(z2);
                        }
                        if ((this.flags & 2) != 0) {
                            this.entities = Vector.deserialize(inputSerializedData2, new MessagesStorage$$ExternalSyntheticLambda42(), z2);
                        }
                        this.media = TLRPC.MessageMedia.TLdeserialize(inputSerializedData2, inputSerializedData2.readInt32(z2), z2);
                        if ((this.flags & 4) != 0) {
                            this.privacy = Vector.deserialize(inputSerializedData2, new TLRPC$TL_updatePrivacy$$ExternalSyntheticLambda0(), z2);
                        }
                        if ((this.flags & 8) != 0) {
                            this.views = TL_stories$StoryViews.TLdeserialize(inputSerializedData2, inputSerializedData2.readInt32(z2), z2);
                        }
                    }

                    @Override // org.telegram.tgnet.tl.TL_stories$TL_storyItem, org.telegram.tgnet.TLObject
                    public void serializeToStream(OutputSerializedData outputSerializedData) {
                        outputSerializedData.writeInt32(1445635639);
                        int i2 = this.pinned ? this.flags | 32 : this.flags & (-33);
                        this.flags = i2;
                        int i3 = this.isPublic ? i2 | 128 : i2 & (-129);
                        this.flags = i3;
                        int i4 = this.close_friends ? i3 | 256 : i3 & (-257);
                        this.flags = i4;
                        int i5 = this.min ? i4 | 512 : i4 & (-513);
                        this.flags = i5;
                        int i6 = this.noforwards ? i5 | 1024 : i5 & (-1025);
                        this.flags = i6;
                        int i7 = this.edited ? i6 | 2048 : i6 & (-2049);
                        this.flags = i7;
                        int i8 = this.contacts ? i7 | 4096 : i7 & (-4097);
                        this.flags = i8;
                        int i9 = this.selected_contacts ? i8 | 8192 : i8 & (-8193);
                        this.flags = i9;
                        outputSerializedData.writeInt32(i9);
                        outputSerializedData.writeInt32(this.id);
                        outputSerializedData.writeInt32(this.date);
                        outputSerializedData.writeInt32(this.expire_date);
                        if ((this.flags & 1) != 0) {
                            outputSerializedData.writeString(this.caption);
                        }
                        if ((this.flags & 2) != 0) {
                            Vector.serialize(outputSerializedData, this.entities);
                        }
                        this.media.serializeToStream(outputSerializedData);
                        if ((this.flags & 4) != 0) {
                            Vector.serialize(outputSerializedData, this.privacy);
                        }
                        if ((this.flags & 8) != 0) {
                            this.views.serializeToStream(outputSerializedData);
                        }
                    }
                };
                break;
            case 2041735716:
                tL_stories$TL_storyItem = new TL_stories$TL_storyItem() { // from class: org.telegram.tgnet.tl.TL_stories$TL_storyItem_layer210
                    @Override // org.telegram.tgnet.tl.TL_stories$TL_storyItem, org.telegram.tgnet.TLObject
                    public void readParams(InputSerializedData inputSerializedData2, boolean z2) {
                        int int32 = inputSerializedData2.readInt32(z2);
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
                        this.id = inputSerializedData2.readInt32(z2);
                        this.date = inputSerializedData2.readInt32(z2);
                        if ((this.flags & 262144) != 0) {
                            this.from_id = TLRPC.Peer.TLdeserialize(inputSerializedData2, inputSerializedData2.readInt32(z2), z2);
                        }
                        if ((this.flags & 131072) != 0) {
                            this.fwd_from = TL_stories$StoryFwdHeader.TLdeserialize(inputSerializedData2, inputSerializedData2.readInt32(z2), z2);
                        }
                        this.expire_date = inputSerializedData2.readInt32(z2);
                        if ((this.flags & 1) != 0) {
                            this.caption = inputSerializedData2.readString(z2);
                        }
                        if ((this.flags & 2) != 0) {
                            this.entities = Vector.deserialize(inputSerializedData2, new MessagesStorage$$ExternalSyntheticLambda42(), z2);
                        }
                        this.media = TLRPC.MessageMedia.TLdeserialize(inputSerializedData2, inputSerializedData2.readInt32(z2), z2);
                        if ((this.flags & 16384) != 0) {
                            this.media_areas = Vector.deserialize(inputSerializedData2, new TL_stories$TL_storyItem$$ExternalSyntheticLambda0(), z2);
                        }
                        if ((this.flags & 4) != 0) {
                            this.privacy = Vector.deserialize(inputSerializedData2, new TLRPC$TL_updatePrivacy$$ExternalSyntheticLambda0(), z2);
                        }
                        if ((this.flags & 8) != 0) {
                            this.views = TL_stories$StoryViews.TLdeserialize(inputSerializedData2, inputSerializedData2.readInt32(z2), z2);
                        }
                        if ((this.flags & 32768) != 0) {
                            this.sent_reaction = TLRPC.Reaction.TLdeserialize(inputSerializedData2, inputSerializedData2.readInt32(z2), z2);
                        }
                    }

                    @Override // org.telegram.tgnet.tl.TL_stories$TL_storyItem, org.telegram.tgnet.TLObject
                    public void serializeToStream(OutputSerializedData outputSerializedData) {
                        outputSerializedData.writeInt32(2041735716);
                        int i2 = this.pinned ? this.flags | 32 : this.flags & (-33);
                        this.flags = i2;
                        int i3 = this.isPublic ? i2 | 128 : i2 & (-129);
                        this.flags = i3;
                        int i4 = this.close_friends ? i3 | 256 : i3 & (-257);
                        this.flags = i4;
                        int i5 = this.min ? i4 | 512 : i4 & (-513);
                        this.flags = i5;
                        int i6 = this.noforwards ? i5 | 1024 : i5 & (-1025);
                        this.flags = i6;
                        int i7 = this.edited ? i6 | 2048 : i6 & (-2049);
                        this.flags = i7;
                        int i8 = this.contacts ? i7 | 4096 : i7 & (-4097);
                        this.flags = i8;
                        int i9 = this.selected_contacts ? i8 | 8192 : i8 & (-8193);
                        this.flags = i9;
                        int i10 = this.out ? i9 | 65536 : i9 & (-65537);
                        this.flags = i10;
                        outputSerializedData.writeInt32(i10);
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
                    }
                };
                break;
            default:
                tL_stories$TL_storyItem = null;
                break;
        }
        return (TL_stories$StoryItem) TLObject.TLdeserialize(TL_stories$StoryItem.class, tL_stories$TL_storyItem, inputSerializedData, i, z);
    }
}
