package org.telegram.tgnet.tl;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* JADX INFO: loaded from: classes3.dex */
public class TL_stars$TL_savedStarGift extends TL_stars$SavedStarGift {
    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int int32 = inputSerializedData.readInt32(z);
        this.flags = int32;
        this.name_hidden = (int32 & 1) != 0;
        this.unsaved = (int32 & 32) != 0;
        this.refunded = (int32 & 512) != 0;
        this.can_upgrade = (int32 & 1024) != 0;
        this.pinned_to_top = (int32 & 4096) != 0;
        this.upgrade_separate = (131072 & int32) != 0;
        if ((int32 & 2) != 0) {
            this.from_id = TLRPC.Peer.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        this.date = inputSerializedData.readInt32(z);
        this.gift = TL_stars$StarGift.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        if ((this.flags & 4) != 0) {
            this.message = TLRPC.TL_textWithEntities.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if ((this.flags & 8) != 0) {
            this.msg_id = inputSerializedData.readInt32(z);
        }
        if ((this.flags & 2048) != 0) {
            this.saved_id = inputSerializedData.readInt64(z);
        }
        if ((this.flags & 16) != 0) {
            this.convert_stars = inputSerializedData.readInt64(z);
        }
        if ((this.flags & 64) != 0) {
            this.upgrade_stars = inputSerializedData.readInt64(z);
        }
        if ((this.flags & 128) != 0) {
            this.can_export_at = inputSerializedData.readInt32(z);
        }
        if ((this.flags & 256) != 0) {
            this.transfer_stars = inputSerializedData.readInt64(z);
        }
        if ((this.flags & 8192) != 0) {
            this.can_transfer_at = inputSerializedData.readInt32(z);
        }
        if ((this.flags & 16384) != 0) {
            this.can_resell_at = inputSerializedData.readInt32(z);
        }
        if ((this.flags & 32768) != 0) {
            this.collection_id = Vector.deserializeInt(inputSerializedData, z);
        }
        if ((this.flags & 65536) != 0) {
            this.prepaid_upgrade_hash = inputSerializedData.readString(z);
        }
        if ((this.flags & 262144) != 0) {
            this.drop_original_details_stars = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_19)) {
            this.gift_num = inputSerializedData.readInt32(z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-355041186);
        int i = this.name_hidden ? this.flags | 1 : this.flags & (-2);
        this.flags = i;
        int i2 = this.unsaved ? i | 32 : i & (-33);
        this.flags = i2;
        int i3 = this.refunded ? i2 | 512 : i2 & (-513);
        this.flags = i3;
        int i4 = this.can_upgrade ? i3 | 1024 : i3 & (-1025);
        this.flags = i4;
        int i5 = this.pinned_to_top ? i4 | 4096 : i4 & (-4097);
        this.flags = i5;
        int i6 = this.upgrade_separate ? i5 | 131072 : i5 & (-131073);
        this.flags = i6;
        outputSerializedData.writeInt32(i6);
        if ((this.flags & 2) != 0) {
            this.from_id.serializeToStream(outputSerializedData);
        }
        outputSerializedData.writeInt32(this.date);
        this.gift.serializeToStream(outputSerializedData);
        if ((this.flags & 4) != 0) {
            this.message.serializeToStream(outputSerializedData);
        }
        if ((this.flags & 8) != 0) {
            outputSerializedData.writeInt32(this.msg_id);
        }
        if ((this.flags & 2048) != 0) {
            outputSerializedData.writeInt64(this.saved_id);
        }
        if ((this.flags & 16) != 0) {
            outputSerializedData.writeInt64(this.convert_stars);
        }
        if ((this.flags & 64) != 0) {
            outputSerializedData.writeInt64(this.upgrade_stars);
        }
        if ((this.flags & 128) != 0) {
            outputSerializedData.writeInt32(this.can_export_at);
        }
        if ((this.flags & 256) != 0) {
            outputSerializedData.writeInt64(this.transfer_stars);
        }
        if ((this.flags & 8192) != 0) {
            outputSerializedData.writeInt32(this.can_transfer_at);
        }
        if ((this.flags & 16384) != 0) {
            outputSerializedData.writeInt32(this.can_resell_at);
        }
        if ((this.flags & 32768) != 0) {
            Vector.serializeInt(outputSerializedData, this.collection_id);
        }
        if ((this.flags & 65536) != 0) {
            outputSerializedData.writeString(this.prepaid_upgrade_hash);
        }
        if ((this.flags & 262144) != 0) {
            outputSerializedData.writeInt64(this.drop_original_details_stars);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_19)) {
            outputSerializedData.writeInt32(this.gift_num);
        }
    }
}
