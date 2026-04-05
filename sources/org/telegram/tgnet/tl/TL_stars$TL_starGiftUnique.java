package org.telegram.tgnet.tl;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* JADX INFO: loaded from: classes3.dex */
public class TL_stars$TL_starGiftUnique extends TL_stars$StarGift {
    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int int32 = inputSerializedData.readInt32(z);
        this.flags = int32;
        this.require_premium = TLObject.hasFlag(int32, 64);
        this.resale_ton_only = TLObject.hasFlag(this.flags, 128);
        this.theme_available = TLObject.hasFlag(this.flags, 512);
        this.id = inputSerializedData.readInt64(z);
        this.gift_id = inputSerializedData.readInt64(z);
        this.title = inputSerializedData.readString(z);
        this.slug = inputSerializedData.readString(z);
        this.num = inputSerializedData.readInt32(z);
        if ((this.flags & 1) != 0) {
            this.owner_id = TLRPC.Peer.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if ((this.flags & 2) != 0) {
            this.owner_name = inputSerializedData.readString(z);
        }
        if ((this.flags & 4) != 0) {
            this.owner_address = inputSerializedData.readString(z);
        }
        this.attributes = Vector.deserialize(inputSerializedData, new TL_stars$TL_starGiftUnique$$ExternalSyntheticLambda0(), z);
        this.availability_issued = inputSerializedData.readInt32(z);
        this.availability_total = inputSerializedData.readInt32(z);
        if ((this.flags & 8) != 0) {
            this.gift_address = inputSerializedData.readString(z);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            this.resell_amount = Vector.deserialize(inputSerializedData, new TL_stars$TL_starGiftUnique$$ExternalSyntheticLambda1(), z);
        }
        if ((this.flags & 32) != 0) {
            this.released_by = TLRPC.Peer.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 256)) {
            this.value_amount = inputSerializedData.readInt64(z);
            this.value_currency = inputSerializedData.readString(z);
            this.value_usd_amount = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags, 1024)) {
            this.theme_peer = TLRPC.Peer.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 2048)) {
            this.peer_color = TLRPC.PeerColor.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 4096)) {
            this.host_id = TLRPC.Peer.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        }
        if (TLObject.hasFlag(this.flags, 8192)) {
            this.offer_min_stars = inputSerializedData.readInt32(z);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1453155529);
        int i = this.flags;
        ArrayList arrayList = this.resell_amount;
        int flag = TLObject.setFlag(i, 16, (arrayList == null || arrayList.isEmpty()) ? false : true);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 64, this.require_premium);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 128, this.resale_ton_only);
        this.flags = flag3;
        int flag4 = TLObject.setFlag(flag3, 512, this.theme_available);
        this.flags = flag4;
        outputSerializedData.writeInt32(flag4);
        outputSerializedData.writeInt64(this.id);
        outputSerializedData.writeInt64(this.gift_id);
        outputSerializedData.writeString(this.title);
        outputSerializedData.writeString(this.slug);
        outputSerializedData.writeInt32(this.num);
        if ((this.flags & 1) != 0) {
            this.owner_id.serializeToStream(outputSerializedData);
        }
        if ((this.flags & 2) != 0) {
            outputSerializedData.writeString(this.owner_name);
        }
        if ((this.flags & 4) != 0) {
            outputSerializedData.writeString(this.owner_address);
        }
        Vector.serialize(outputSerializedData, this.attributes);
        outputSerializedData.writeInt32(this.availability_issued);
        outputSerializedData.writeInt32(this.availability_total);
        if ((this.flags & 8) != 0) {
            outputSerializedData.writeString(this.gift_address);
        }
        if ((this.flags & 16) != 0) {
            Vector.serialize(outputSerializedData, this.resell_amount);
        }
        if ((this.flags & 32) != 0) {
            this.released_by.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 256)) {
            outputSerializedData.writeInt64(this.value_amount);
            outputSerializedData.writeString(this.value_currency);
            outputSerializedData.writeInt64(this.value_usd_amount);
        }
        if (TLObject.hasFlag(this.flags, 1024)) {
            this.theme_peer.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 2048)) {
            this.peer_color.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 4096)) {
            this.host_id.serializeToStream(outputSerializedData);
        }
        if (TLObject.hasFlag(this.flags, 8192)) {
            outputSerializedData.writeInt32(this.offer_min_stars);
        }
    }
}
