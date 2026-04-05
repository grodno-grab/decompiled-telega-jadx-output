package org.telegram.tgnet.tl;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* JADX INFO: loaded from: classes3.dex */
public class TL_stars$TL_starGift extends TL_stars$StarGift {
    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(825922887);
        int i = this.limited ? this.flags | 1 : this.flags & (-2);
        this.flags = i;
        int i2 = this.sold_out ? i | 2 : i & (-3);
        this.flags = i2;
        int i3 = this.birthday ? i2 | 4 : i2 & (-5);
        this.flags = i3;
        int i4 = this.can_upgrade ? i3 | 8 : i3 & (-9);
        this.flags = i4;
        int flag = TLObject.setFlag(i4, 128, this.require_premium);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 256, this.limited_per_user);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 1024, this.peer_color_available);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 2048, this.auction);
        this.flags = flag4;
        int flag5 = TLObject.setFlag(flag4, 8192, this.background != null);
        this.flags = flag5;
        outputSerializedData.writeInt32(flag5);
        outputSerializedData.writeInt64(this.id);
        this.sticker.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt64(this.stars);
        if ((this.flags & 1) != 0) {
            outputSerializedData.writeInt32(this.availability_remains);
            outputSerializedData.writeInt32(this.availability_total);
        }
        if ((this.flags & 16) != 0) {
            outputSerializedData.writeInt64(this.availability_resale);
        }
        outputSerializedData.writeInt64(this.convert_stars);
        if ((this.flags & 2) != 0) {
            outputSerializedData.writeInt32(this.first_sale_date);
            outputSerializedData.writeInt32(this.last_sale_date);
        }
        if ((this.flags & 8) != 0) {
            outputSerializedData.writeInt64(this.upgrade_stars);
        }
        if ((this.flags & 16) != 0) {
            outputSerializedData.writeInt64(this.resell_min_stars);
        }
        if ((this.flags & 32) != 0) {
            outputSerializedData.writeString(this.title);
        }
        if ((this.flags & 64) != 0) {
            this.released_by.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 256)) {
            outputSerializedData.writeInt32(this.per_user_total);
            outputSerializedData.writeInt32(this.per_user_remains);
        }
        if (TLObject.hasFlag(this.flags, 512)) {
            outputSerializedData.writeInt32(this.locked_until_date);
        }
        if (TLObject.hasFlag(this.flags, 2048)) {
            outputSerializedData.writeString(this.auction_slug);
            outputSerializedData.writeInt32(this.gifts_per_round);
            outputSerializedData.writeInt32(this.auction_start_date);
        }
        if (TLObject.hasFlag(this.flags, 4096)) {
            outputSerializedData.writeInt32(this.upgrade_variants);
        }
        if (TLObject.hasFlag(this.flags, 8192)) {
            this.background.serializeToStream(outputSerializedData);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int int32 = inputSerializedData.readInt32(z);
        this.flags = int32;
        this.limited = (int32 & 1) != 0;
        this.sold_out = (int32 & 2) != 0;
        this.birthday = (int32 & 4) != 0;
        this.can_upgrade = (int32 & 8) != 0;
        this.require_premium = TLObject.hasFlag(int32, 128);
        this.limited_per_user = TLObject.hasFlag(this.flags, 256);
        this.peer_color_available = TLObject.hasFlag(this.flags, 1024);
        this.auction = TLObject.hasFlag(this.flags, 2048);
        this.id = inputSerializedData.readInt64(z);
        this.sticker = TLRPC.Document.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.stars = inputSerializedData.readInt64(z);
        if ((this.flags & 1) != 0) {
            this.availability_remains = inputSerializedData.readInt32(z);
            this.availability_total = inputSerializedData.readInt32(z);
        }
        if ((this.flags & 16) != 0) {
            this.availability_resale = inputSerializedData.readInt64(z);
        }
        this.convert_stars = inputSerializedData.readInt64(z);
        if ((this.flags & 2) != 0) {
            this.first_sale_date = inputSerializedData.readInt32(z);
            this.last_sale_date = inputSerializedData.readInt32(z);
        }
        if ((this.flags & 8) != 0) {
            this.upgrade_stars = inputSerializedData.readInt64(z);
        }
        if ((this.flags & 16) != 0) {
            this.resell_min_stars = inputSerializedData.readInt64(z);
        }
        if ((this.flags & 32) != 0) {
            this.title = inputSerializedData.readString(z);
        }
        if ((this.flags & 64) != 0) {
            this.released_by = TLRPC.Peer.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 256)) {
            this.per_user_total = inputSerializedData.readInt32(z);
            this.per_user_remains = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 512)) {
            this.locked_until_date = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 2048)) {
            this.auction_slug = inputSerializedData.readString(z);
            this.gifts_per_round = inputSerializedData.readInt32(z);
            this.auction_start_date = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 4096)) {
            this.upgrade_variants = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 8192)) {
            this.background = TL_stars$TL_starGiftBackground.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
    }
}
