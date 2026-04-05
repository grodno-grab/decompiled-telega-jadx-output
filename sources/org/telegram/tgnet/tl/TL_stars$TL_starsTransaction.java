package org.telegram.tgnet.tl;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* JADX INFO: loaded from: classes3.dex */
public class TL_stars$TL_starsTransaction extends TL_stars$StarsTransaction {
    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int int32 = inputSerializedData.readInt32(z);
        this.flags = int32;
        this.refund = (int32 & 8) != 0;
        this.pending = (int32 & 16) != 0;
        this.failed = (int32 & 64) != 0;
        this.gift = (int32 & 1024) != 0;
        this.reaction = (int32 & 2048) != 0;
        this.subscription = (int32 & 4096) != 0;
        this.floodskip = (int32 & 32768) != 0;
        this.stargift_upgrade = (262144 & int32) != 0;
        this.paid_message = (int32 & TLObject.FLAG_19) != 0;
        this.premium_gift = (int32 & 1048576) != 0;
        this.business_transfer = (2097152 & int32) != 0;
        this.stargift_resale = (4194304 & int32) != 0;
        this.posts_search = (16777216 & int32) != 0;
        this.stargift_prepaid_upgrade = (33554432 & int32) != 0;
        this.stargift_drop_original_details = (67108864 & int32) != 0;
        this.phonegroup_message = TLObject.hasFlag(int32, TLObject.FLAG_27);
        this.stargift_auction_bid = TLObject.hasFlag(this.flags, TLObject.FLAG_28);
        this.offer = TLObject.hasFlag(this.flags, TLObject.FLAG_29);
        this.id = inputSerializedData.readString(z);
        this.amount = TL_stars$StarsAmount.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.date = inputSerializedData.readInt32(z);
        this.peer = TL_stars$StarsTransactionPeer.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        if ((this.flags & 1) != 0) {
            this.title = inputSerializedData.readString(z);
        }
        if ((this.flags & 2) != 0) {
            this.description = inputSerializedData.readString(z);
        }
        if ((this.flags & 4) != 0) {
            this.photo = TLRPC.WebDocument.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if ((this.flags & 32) != 0) {
            this.transaction_date = inputSerializedData.readInt32(z);
            this.transaction_url = inputSerializedData.readString(z);
        }
        if ((this.flags & 128) != 0) {
            this.bot_payload = inputSerializedData.readByteArray(z);
        }
        if ((this.flags & 256) != 0) {
            this.msg_id = inputSerializedData.readInt32(z);
        }
        if ((this.flags & 512) != 0) {
            this.extended_media = Vector.deserialize(inputSerializedData, new TL_stars$TL_starsTransaction$$ExternalSyntheticLambda0(), z);
        }
        if ((this.flags & 4096) != 0) {
            this.subscription_period = inputSerializedData.readInt32(z);
        }
        if ((this.flags & 8192) != 0) {
            this.giveaway_post_id = inputSerializedData.readInt32(z);
        }
        if ((this.flags & 16384) != 0) {
            this.stargift = TL_stars$StarGift.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if ((this.flags & 32768) != 0) {
            this.floodskip_number = inputSerializedData.readInt32(z);
        }
        if ((this.flags & 65536) != 0) {
            this.starref_commission_permille = inputSerializedData.readInt32(z);
        }
        if ((this.flags & 131072) != 0) {
            this.starref_peer = TLRPC.Peer.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
            this.starref_amount = TL_stars$StarsAmount.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if ((this.flags & TLObject.FLAG_19) != 0) {
            this.paid_messages = inputSerializedData.readInt32(z);
        }
        if ((this.flags & 1048576) != 0) {
            this.premium_gift_months = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_23)) {
            this.ads_proceeds_from_date = inputSerializedData.readInt32(z);
            this.ads_proceeds_to_date = inputSerializedData.readInt32(z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(325426864);
        int i = this.refund ? this.flags | 8 : this.flags & (-9);
        this.flags = i;
        int i2 = this.pending ? i | 16 : i & (-17);
        this.flags = i2;
        int i3 = this.failed ? i2 | 64 : i2 & (-65);
        this.flags = i3;
        int i4 = this.gift ? i3 | 1024 : i3 & (-1025);
        this.flags = i4;
        int i5 = this.reaction ? i4 | 2048 : i4 & (-2049);
        this.flags = i5;
        int i6 = this.subscription ? i5 | 4096 : i5 & (-4097);
        this.flags = i6;
        int i7 = this.floodskip ? i6 | 32768 : i6 & (-32769);
        this.flags = i7;
        int i8 = this.stargift_upgrade ? i7 | 262144 : i7 & (-262145);
        this.flags = i8;
        int i9 = this.paid_message ? i8 | TLObject.FLAG_19 : i8 & (-524289);
        this.flags = i9;
        int i10 = this.premium_gift ? i9 | 1048576 : i9 & (-1048577);
        this.flags = i10;
        int i11 = this.business_transfer ? i10 | TLObject.FLAG_21 : i10 & (-2097153);
        this.flags = i11;
        int i12 = this.stargift_resale ? i11 | TLObject.FLAG_22 : i11 & (-4194305);
        this.flags = i12;
        int i13 = this.posts_search ? i12 | 16777216 : i12 & (-16777217);
        this.flags = i13;
        int i14 = this.stargift_prepaid_upgrade ? i13 | 33554432 : i13 & (-33554433);
        this.flags = i14;
        int i15 = this.stargift_drop_original_details ? i14 | 67108864 : i14 & (-67108865);
        this.flags = i15;
        int flag = TLObject.setFlag(i15, TLObject.FLAG_27, this.phonegroup_message);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, TLObject.FLAG_28, this.stargift_auction_bid);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, TLObject.FLAG_29, this.offer);
        this.flags = flag3;
        outputSerializedData.writeInt32(flag3);
        outputSerializedData.writeString(this.id);
        this.amount.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.date);
        this.peer.serializeToStream(outputSerializedData);
        if ((this.flags & 1) != 0) {
            outputSerializedData.writeString(this.title);
        }
        if ((this.flags & 2) != 0) {
            outputSerializedData.writeString(this.description);
        }
        if ((this.flags & 4) != 0) {
            this.photo.serializeToStream(outputSerializedData);
        }
        if ((this.flags & 32) != 0) {
            outputSerializedData.writeInt32(this.transaction_date);
            outputSerializedData.writeString(this.transaction_url);
        }
        if ((this.flags & 128) != 0) {
            outputSerializedData.writeByteArray(this.bot_payload);
        }
        if ((this.flags & 256) != 0) {
            outputSerializedData.writeInt32(this.msg_id);
        }
        if ((this.flags & 512) != 0) {
            Vector.serialize(outputSerializedData, this.extended_media);
        }
        if ((this.flags & 4096) != 0) {
            outputSerializedData.writeInt32(this.subscription_period);
        }
        if ((this.flags & 8192) != 0) {
            outputSerializedData.writeInt32(this.giveaway_post_id);
        }
        if ((this.flags & 16384) != 0) {
            this.stargift.serializeToStream(outputSerializedData);
        }
        if ((this.flags & 32768) != 0) {
            outputSerializedData.writeInt32(this.floodskip_number);
        }
        if ((this.flags & 65536) != 0) {
            outputSerializedData.writeInt32(this.starref_commission_permille);
        }
        if ((this.flags & 131072) != 0) {
            this.starref_peer.serializeToStream(outputSerializedData);
            this.starref_amount.serializeToStream(outputSerializedData);
        }
        if ((this.flags & TLObject.FLAG_19) != 0) {
            outputSerializedData.writeInt32(this.paid_messages);
        }
        if ((this.flags & 1048576) != 0) {
            outputSerializedData.writeInt32(this.premium_gift_months);
        }
        if (TLObject.hasFlag(this.flags, TLObject.FLAG_23)) {
            outputSerializedData.writeInt32(this.ads_proceeds_from_date);
            outputSerializedData.writeInt32(this.ads_proceeds_to_date);
        }
    }
}
