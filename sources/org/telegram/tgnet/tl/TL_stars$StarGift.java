package org.telegram.tgnet.tl;

import java.util.ArrayList;
import org.telegram.messenger.utils.tlutils.AmountUtils$Amount;
import org.telegram.messenger.utils.tlutils.AmountUtils$Currency;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* JADX INFO: loaded from: classes3.dex */
public abstract class TL_stars$StarGift extends TLObject {
    public ArrayList attributes = new ArrayList();
    public boolean auction;
    public String auction_slug;
    public int auction_start_date;
    public int availability_issued;
    public int availability_remains;
    public long availability_resale;
    public int availability_total;
    public TL_stars$TL_starGiftBackground background;
    public boolean birthday;
    public boolean can_upgrade;
    public long convert_stars;
    public int first_sale_date;
    public int flags;
    public String gift_address;
    public long gift_id;
    public int gifts_per_round;
    public TLRPC.Peer host_id;
    public long id;
    public int last_sale_date;
    public boolean limited;
    public boolean limited_per_user;
    public int locked_until_date;
    public int num;
    public int offer_min_stars;
    public String owner_address;
    public TLRPC.Peer owner_id;
    public String owner_name;
    public TLRPC.PeerColor peer_color;
    public boolean peer_color_available;
    public int per_user_remains;
    public int per_user_total;
    public TLRPC.Peer released_by;
    public boolean require_premium;
    public boolean resale_ton_only;
    public ArrayList resell_amount;
    public long resell_min_stars;
    public String slug;
    public boolean sold_out;
    public long stars;
    public TLRPC.Document sticker;
    public boolean theme_available;
    public TLRPC.Peer theme_peer;
    public String title;
    public long upgrade_stars;
    public int upgrade_variants;
    public long value_amount;
    public String value_currency;
    public long value_usd_amount;

    public AmountUtils$Amount getResellAmount(AmountUtils$Currency amountUtils$Currency) {
        ArrayList arrayList = this.resell_amount;
        if (arrayList == null || arrayList.isEmpty()) {
            return AmountUtils$Amount.fromNano(0L, amountUtils$Currency);
        }
        for (TL_stars$StarsAmount tL_stars$StarsAmount : this.resell_amount) {
            if (tL_stars$StarsAmount.getCurrency() == amountUtils$Currency) {
                return AmountUtils$Amount.of(tL_stars$StarsAmount);
            }
        }
        return AmountUtils$Amount.fromNano(0L, amountUtils$Currency);
    }

    public long getResellStars() {
        AmountUtils$Amount resellAmount = getResellAmount(AmountUtils$Currency.STARS);
        if (resellAmount != null) {
            return resellAmount.asDecimal();
        }
        return 0L;
    }

    private static TL_stars$StarGift fromConstructor(int i) {
        switch (i) {
            case -2136190013:
                return new TL_stars$TL_starGift() { // from class: org.telegram.tgnet.tl.TL_stars$TL_starGift_layer217
                    @Override // org.telegram.tgnet.tl.TL_stars$TL_starGift, org.telegram.tgnet.TLObject
                    public void serializeToStream(OutputSerializedData outputSerializedData) {
                        outputSerializedData.writeInt32(-2136190013);
                        int i2 = this.limited ? this.flags | 1 : this.flags & (-2);
                        this.flags = i2;
                        int i3 = this.sold_out ? i2 | 2 : i2 & (-3);
                        this.flags = i3;
                        int i4 = this.birthday ? i3 | 4 : i3 & (-5);
                        this.flags = i4;
                        int i5 = this.can_upgrade ? i4 | 8 : i4 & (-9);
                        this.flags = i5;
                        int flag = TLObject.setFlag(i5, 128, this.require_premium);
                        this.flags = flag;
                        int flag2 = TLObject.setFlag(flag, 256, this.limited_per_user);
                        this.flags = flag2;
                        int flag3 = TLObject.setFlag(flag2, 1024, this.peer_color_available);
                        this.flags = flag3;
                        outputSerializedData.writeInt32(flag3);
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
                    }

                    @Override // org.telegram.tgnet.tl.TL_stars$TL_starGift, org.telegram.tgnet.TLObject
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
                    }
                };
            case -1365150482:
                return new TL_stars$TL_starGift() { // from class: org.telegram.tgnet.tl.TL_stars$TL_starGift_layer190
                    @Override // org.telegram.tgnet.tl.TL_stars$TL_starGift, org.telegram.tgnet.TLObject
                    public void serializeToStream(OutputSerializedData outputSerializedData) {
                        outputSerializedData.writeInt32(-1365150482);
                        int i2 = this.limited ? this.flags | 1 : this.flags & (-2);
                        this.flags = i2;
                        outputSerializedData.writeInt32(i2);
                        outputSerializedData.writeInt64(this.id);
                        this.sticker.serializeToStream(outputSerializedData);
                        outputSerializedData.writeInt64(this.stars);
                        if ((this.flags & 1) != 0) {
                            outputSerializedData.writeInt32(this.availability_remains);
                            outputSerializedData.writeInt32(this.availability_total);
                        }
                        outputSerializedData.writeInt64(this.convert_stars);
                    }

                    @Override // org.telegram.tgnet.tl.TL_stars$TL_starGift, org.telegram.tgnet.TLObject
                    public void readParams(InputSerializedData inputSerializedData, boolean z) {
                        int int32 = inputSerializedData.readInt32(z);
                        this.flags = int32;
                        this.limited = (int32 & 1) != 0;
                        this.id = inputSerializedData.readInt64(z);
                        this.sticker = TLRPC.Document.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
                        this.stars = inputSerializedData.readInt64(z);
                        if ((this.flags & 1) != 0) {
                            this.availability_remains = inputSerializedData.readInt32(z);
                            this.availability_total = inputSerializedData.readInt32(z);
                        }
                        this.convert_stars = inputSerializedData.readInt64(z);
                        this.sold_out = this.limited && this.availability_remains <= 0;
                    }
                };
            case -1329630181:
                return new TL_stars$TL_starGiftUnique() { // from class: org.telegram.tgnet.tl.TL_stars$TL_starGiftUnique_layer219
                    @Override // org.telegram.tgnet.tl.TL_stars$TL_starGiftUnique, org.telegram.tgnet.TLObject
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
                        if ((this.flags & 256) != 0) {
                            this.value_amount = inputSerializedData.readInt64(z);
                            this.value_currency = inputSerializedData.readString(z);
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
                    }

                    @Override // org.telegram.tgnet.tl.TL_stars$TL_starGiftUnique, org.telegram.tgnet.TLObject
                    public void serializeToStream(OutputSerializedData outputSerializedData) {
                        outputSerializedData.writeInt32(-1329630181);
                        int i2 = this.flags;
                        ArrayList arrayList = this.resell_amount;
                        int flag = TLObject.setFlag(i2, 16, (arrayList == null || arrayList.isEmpty()) ? false : true);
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
                        if ((this.flags & 256) != 0) {
                            outputSerializedData.writeInt64(this.value_amount);
                            outputSerializedData.writeString(this.value_currency);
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
                    }
                };
            case -970274264:
                return new TL_stars$TL_starGift() { // from class: org.telegram.tgnet.tl.TL_stars$TL_starGift_layer206
                    @Override // org.telegram.tgnet.tl.TL_stars$TL_starGift, org.telegram.tgnet.TLObject
                    public void serializeToStream(OutputSerializedData outputSerializedData) {
                        outputSerializedData.writeInt32(-970274264);
                        int i2 = this.limited ? this.flags | 1 : this.flags & (-2);
                        this.flags = i2;
                        int i3 = this.sold_out ? i2 | 2 : i2 & (-3);
                        this.flags = i3;
                        int i4 = this.birthday ? i3 | 4 : i3 & (-5);
                        this.flags = i4;
                        int i5 = this.can_upgrade ? i4 | 8 : i4 & (-9);
                        this.flags = i5;
                        outputSerializedData.writeInt32(i5);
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
                    }

                    @Override // org.telegram.tgnet.tl.TL_stars$TL_starGift, org.telegram.tgnet.TLObject
                    public void readParams(InputSerializedData inputSerializedData, boolean z) {
                        int int32 = inputSerializedData.readInt32(z);
                        this.flags = int32;
                        this.limited = (int32 & 1) != 0;
                        this.sold_out = (int32 & 2) != 0;
                        this.birthday = (int32 & 4) != 0;
                        this.can_upgrade = (int32 & 8) != 0;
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
                    }
                };
            case -218202550:
                return new TL_stars$TL_starGiftUnique() { // from class: org.telegram.tgnet.tl.TL_stars$TL_starGiftUnique_layer198
                    @Override // org.telegram.tgnet.tl.TL_stars$TL_starGiftUnique, org.telegram.tgnet.TLObject
                    public void readParams(InputSerializedData inputSerializedData, boolean z) {
                        this.flags = inputSerializedData.readInt32(z);
                        this.id = inputSerializedData.readInt64(z);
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
                    }

                    @Override // org.telegram.tgnet.tl.TL_stars$TL_starGiftUnique, org.telegram.tgnet.TLObject
                    public void serializeToStream(OutputSerializedData outputSerializedData) {
                        outputSerializedData.writeInt32(-218202550);
                        outputSerializedData.writeInt32(this.flags);
                        outputSerializedData.writeInt64(this.id);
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
                    }
                };
            case -164136786:
                return new TL_stars$TL_starGiftUnique() { // from class: org.telegram.tgnet.tl.TL_stars$TL_starGiftUnique_layer210
                    @Override // org.telegram.tgnet.tl.TL_stars$TL_starGiftUnique, org.telegram.tgnet.TLObject
                    public void readParams(InputSerializedData inputSerializedData, boolean z) {
                        int int32 = inputSerializedData.readInt32(z);
                        this.flags = int32;
                        this.require_premium = TLObject.hasFlag(int32, 64);
                        this.id = inputSerializedData.readInt64(z);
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
                            ArrayList arrayList = new ArrayList();
                            this.resell_amount = arrayList;
                            arrayList.add(TL_stars$StarsAmount.ofStars(inputSerializedData.readInt64(z)));
                        }
                        if ((this.flags & 32) != 0) {
                            this.released_by = TLRPC.Peer.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
                        }
                    }

                    @Override // org.telegram.tgnet.tl.TL_stars$TL_starGiftUnique, org.telegram.tgnet.TLObject
                    public void serializeToStream(OutputSerializedData outputSerializedData) {
                        outputSerializedData.writeInt32(-164136786);
                        int flag = TLObject.setFlag(this.flags, 64, this.require_premium);
                        this.flags = flag;
                        outputSerializedData.writeInt32(flag);
                        outputSerializedData.writeInt64(this.id);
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
                            outputSerializedData.writeInt64(getResellStars());
                        }
                        if ((this.flags & 32) != 0) {
                            this.released_by.serializeToStream(outputSerializedData);
                        }
                    }
                };
            case 12386139:
                return new TL_stars$TL_starGift() { // from class: org.telegram.tgnet.tl.TL_stars$TL_starGift_layer212
                    @Override // org.telegram.tgnet.tl.TL_stars$TL_starGift, org.telegram.tgnet.TLObject
                    public void serializeToStream(OutputSerializedData outputSerializedData) {
                        outputSerializedData.writeInt32(12386139);
                        int i2 = this.limited ? this.flags | 1 : this.flags & (-2);
                        this.flags = i2;
                        int i3 = this.sold_out ? i2 | 2 : i2 & (-3);
                        this.flags = i3;
                        int i4 = this.birthday ? i3 | 4 : i3 & (-5);
                        this.flags = i4;
                        int i5 = this.can_upgrade ? i4 | 8 : i4 & (-9);
                        this.flags = i5;
                        int flag = TLObject.setFlag(i5, 128, this.require_premium);
                        this.flags = flag;
                        int flag2 = TLObject.setFlag(flag, 256, this.limited_per_user);
                        this.flags = flag2;
                        outputSerializedData.writeInt32(flag2);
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
                    }

                    @Override // org.telegram.tgnet.tl.TL_stars$TL_starGift, org.telegram.tgnet.TLObject
                    public void readParams(InputSerializedData inputSerializedData, boolean z) {
                        int int32 = inputSerializedData.readInt32(z);
                        this.flags = int32;
                        this.limited = (int32 & 1) != 0;
                        this.sold_out = (int32 & 2) != 0;
                        this.birthday = (int32 & 4) != 0;
                        this.can_upgrade = (int32 & 8) != 0;
                        this.require_premium = TLObject.hasFlag(int32, 128);
                        this.limited_per_user = TLObject.hasFlag(this.flags, 256);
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
                    }
                };
            case 46953416:
                return new TL_stars$TL_starGift() { // from class: org.telegram.tgnet.tl.TL_stars$TL_starGift_layer202
                    @Override // org.telegram.tgnet.tl.TL_stars$TL_starGift, org.telegram.tgnet.TLObject
                    public void serializeToStream(OutputSerializedData outputSerializedData) {
                        outputSerializedData.writeInt32(46953416);
                        int i2 = this.limited ? this.flags | 1 : this.flags & (-2);
                        this.flags = i2;
                        int i3 = this.sold_out ? i2 | 2 : i2 & (-3);
                        this.flags = i3;
                        int i4 = this.birthday ? i3 | 4 : i3 & (-5);
                        this.flags = i4;
                        int i5 = this.can_upgrade ? i4 | 8 : i4 & (-9);
                        this.flags = i5;
                        outputSerializedData.writeInt32(i5);
                        outputSerializedData.writeInt64(this.id);
                        this.sticker.serializeToStream(outputSerializedData);
                        outputSerializedData.writeInt64(this.stars);
                        if ((this.flags & 1) != 0) {
                            outputSerializedData.writeInt32(this.availability_remains);
                            outputSerializedData.writeInt32(this.availability_total);
                        }
                        outputSerializedData.writeInt64(this.convert_stars);
                        if ((this.flags & 2) != 0) {
                            outputSerializedData.writeInt32(this.first_sale_date);
                            outputSerializedData.writeInt32(this.last_sale_date);
                        }
                        if ((this.flags & 8) != 0) {
                            outputSerializedData.writeInt64(this.upgrade_stars);
                        }
                    }

                    @Override // org.telegram.tgnet.tl.TL_stars$TL_starGift, org.telegram.tgnet.TLObject
                    public void readParams(InputSerializedData inputSerializedData, boolean z) {
                        int int32 = inputSerializedData.readInt32(z);
                        this.flags = int32;
                        this.limited = (int32 & 1) != 0;
                        this.sold_out = (int32 & 2) != 0;
                        this.birthday = (int32 & 4) != 0;
                        this.can_upgrade = (int32 & 8) != 0;
                        this.id = inputSerializedData.readInt64(z);
                        this.sticker = TLRPC.Document.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
                        this.stars = inputSerializedData.readInt64(z);
                        if ((this.flags & 1) != 0) {
                            this.availability_remains = inputSerializedData.readInt32(z);
                            this.availability_total = inputSerializedData.readInt32(z);
                        }
                        this.convert_stars = inputSerializedData.readInt64(z);
                        if ((this.flags & 2) != 0) {
                            this.first_sale_date = inputSerializedData.readInt32(z);
                            this.last_sale_date = inputSerializedData.readInt32(z);
                        }
                        if ((this.flags & 8) != 0) {
                            this.upgrade_stars = inputSerializedData.readInt64(z);
                        }
                    }
                };
            case 463097215:
                return new TL_stars$TL_starGift() { // from class: org.telegram.tgnet.tl.TL_stars$TL_starGift_layer219
                    @Override // org.telegram.tgnet.tl.TL_stars$TL_starGift, org.telegram.tgnet.TLObject
                    public void serializeToStream(OutputSerializedData outputSerializedData) {
                        outputSerializedData.writeInt32(463097215);
                        int i2 = this.limited ? this.flags | 1 : this.flags & (-2);
                        this.flags = i2;
                        int i3 = this.sold_out ? i2 | 2 : i2 & (-3);
                        this.flags = i3;
                        int i4 = this.birthday ? i3 | 4 : i3 & (-5);
                        this.flags = i4;
                        int i5 = this.can_upgrade ? i4 | 8 : i4 & (-9);
                        this.flags = i5;
                        int flag = TLObject.setFlag(i5, 128, this.require_premium);
                        this.flags = flag;
                        int flag2 = TLObject.setFlag(flag, 256, this.limited_per_user);
                        this.flags = flag2;
                        int flag3 = TLObject.setFlag(flag2, 1024, this.peer_color_available);
                        this.flags = flag3;
                        int flag4 = TLObject.setFlag(flag3, 2048, this.auction);
                        this.flags = flag4;
                        outputSerializedData.writeInt32(flag4);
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
                        }
                    }

                    @Override // org.telegram.tgnet.tl.TL_stars$TL_starGift, org.telegram.tgnet.TLObject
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
                        }
                    }
                };
            case 468707429:
                return new TL_stars$TL_starGiftUnique() { // from class: org.telegram.tgnet.tl.TL_stars$TL_starGiftUnique_layer214
                    @Override // org.telegram.tgnet.tl.TL_stars$TL_starGiftUnique, org.telegram.tgnet.TLObject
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
                        if ((this.flags & 256) != 0) {
                            this.value_amount = inputSerializedData.readInt64(z);
                            this.value_currency = inputSerializedData.readString(z);
                        }
                        if (TLObject.hasFlag(this.flags, 1024)) {
                            this.theme_peer = TLRPC.Peer.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
                        }
                    }

                    @Override // org.telegram.tgnet.tl.TL_stars$TL_starGiftUnique, org.telegram.tgnet.TLObject
                    public void serializeToStream(OutputSerializedData outputSerializedData) {
                        outputSerializedData.writeInt32(468707429);
                        int i2 = this.flags;
                        ArrayList arrayList = this.resell_amount;
                        int flag = TLObject.setFlag(i2, 16, (arrayList == null || arrayList.isEmpty()) ? false : true);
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
                        if ((this.flags & 256) != 0) {
                            outputSerializedData.writeInt64(this.value_amount);
                            outputSerializedData.writeString(this.value_currency);
                        }
                        if (TLObject.hasFlag(this.flags, 1024)) {
                            this.theme_peer.serializeToStream(outputSerializedData);
                        }
                    }
                };
            case 648369470:
                return new TL_stars$TL_starGiftUnique() { // from class: org.telegram.tgnet.tl.TL_stars$TL_starGiftUnique_layer213
                    @Override // org.telegram.tgnet.tl.TL_stars$TL_starGiftUnique, org.telegram.tgnet.TLObject
                    public void readParams(InputSerializedData inputSerializedData, boolean z) {
                        int int32 = inputSerializedData.readInt32(z);
                        this.flags = int32;
                        this.require_premium = TLObject.hasFlag(int32, 64);
                        this.resale_ton_only = TLObject.hasFlag(this.flags, 128);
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
                        if ((this.flags & 256) != 0) {
                            this.value_amount = inputSerializedData.readInt64(z);
                            this.value_currency = inputSerializedData.readString(z);
                        }
                    }

                    @Override // org.telegram.tgnet.tl.TL_stars$TL_starGiftUnique, org.telegram.tgnet.TLObject
                    public void serializeToStream(OutputSerializedData outputSerializedData) {
                        outputSerializedData.writeInt32(648369470);
                        int i2 = this.flags;
                        ArrayList arrayList = this.resell_amount;
                        int flag = TLObject.setFlag(i2, 16, (arrayList == null || arrayList.isEmpty()) ? false : true);
                        this.flags = flag;
                        int flag2 = TLObject.setFlag(flag, 64, this.require_premium);
                        this.flags = flag2;
                        int flag3 = TLObject.setFlag(flag2, 128, this.resale_ton_only);
                        this.flags = flag3;
                        outputSerializedData.writeInt32(flag3);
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
                        if ((this.flags & 256) != 0) {
                            outputSerializedData.writeInt64(this.value_amount);
                            outputSerializedData.writeString(this.value_currency);
                        }
                    }
                };
            case 825922887:
                return new TL_stars$TL_starGift();
            case 880997154:
                return new TL_stars$TL_starGiftUnique() { // from class: org.telegram.tgnet.tl.TL_stars$TL_starGiftUnique_layer197
                    @Override // org.telegram.tgnet.tl.TL_stars$TL_starGiftUnique, org.telegram.tgnet.TLObject
                    public void readParams(InputSerializedData inputSerializedData, boolean z) {
                        this.flags = inputSerializedData.readInt32(z);
                        this.id = inputSerializedData.readInt64(z);
                        this.title = inputSerializedData.readString(z);
                        this.slug = inputSerializedData.readString(z);
                        this.num = inputSerializedData.readInt32(z);
                        if ((this.flags & 1) != 0) {
                            TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                            this.owner_id = tL_peerUser;
                            tL_peerUser.user_id = inputSerializedData.readInt64(z);
                        }
                        if ((this.flags & 2) != 0) {
                            this.owner_name = inputSerializedData.readString(z);
                        }
                        this.attributes = Vector.deserialize(inputSerializedData, new TL_stars$TL_starGiftUnique$$ExternalSyntheticLambda0(), z);
                        this.availability_issued = inputSerializedData.readInt32(z);
                        this.availability_total = inputSerializedData.readInt32(z);
                    }

                    @Override // org.telegram.tgnet.tl.TL_stars$TL_starGiftUnique, org.telegram.tgnet.TLObject
                    public void serializeToStream(OutputSerializedData outputSerializedData) {
                        outputSerializedData.writeInt32(880997154);
                        outputSerializedData.writeInt32(this.flags);
                        outputSerializedData.writeInt64(this.id);
                        outputSerializedData.writeString(this.title);
                        outputSerializedData.writeString(this.slug);
                        outputSerializedData.writeInt32(this.num);
                        if ((this.flags & 1) != 0) {
                            outputSerializedData.writeInt64(this.owner_id.user_id);
                        }
                        if ((this.flags & 2) != 0) {
                            outputSerializedData.writeString(this.owner_name);
                        }
                        Vector.serialize(outputSerializedData, this.attributes);
                        outputSerializedData.writeInt32(this.availability_issued);
                        outputSerializedData.writeInt32(this.availability_total);
                    }
                };
            case 973640632:
                return new TL_stars$TL_starGiftUnique() { // from class: org.telegram.tgnet.tl.TL_stars$TL_starGiftUnique_layer215
                    @Override // org.telegram.tgnet.tl.TL_stars$TL_starGiftUnique, org.telegram.tgnet.TLObject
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
                        if ((this.flags & 256) != 0) {
                            this.value_amount = inputSerializedData.readInt64(z);
                            this.value_currency = inputSerializedData.readString(z);
                        }
                        if (TLObject.hasFlag(this.flags, 1024)) {
                            this.theme_peer = TLRPC.Peer.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
                        }
                        if (TLObject.hasFlag(this.flags, 2048)) {
                            this.peer_color = TLRPC.PeerColor.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
                        }
                    }

                    @Override // org.telegram.tgnet.tl.TL_stars$TL_starGiftUnique, org.telegram.tgnet.TLObject
                    public void serializeToStream(OutputSerializedData outputSerializedData) {
                        outputSerializedData.writeInt32(973640632);
                        int i2 = this.flags;
                        ArrayList arrayList = this.resell_amount;
                        int flag = TLObject.setFlag(i2, 16, (arrayList == null || arrayList.isEmpty()) ? false : true);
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
                        if ((this.flags & 256) != 0) {
                            outputSerializedData.writeInt64(this.value_amount);
                            outputSerializedData.writeString(this.value_currency);
                        }
                        if (TLObject.hasFlag(this.flags, 1024)) {
                            this.theme_peer.serializeToStream(outputSerializedData);
                        }
                        if (TLObject.hasFlag(this.flags, 2048)) {
                            this.peer_color.serializeToStream(outputSerializedData);
                        }
                    }
                };
            case 975654224:
                return new TL_stars$TL_starGiftUnique() { // from class: org.telegram.tgnet.tl.TL_stars$TL_starGiftUnique_layer211
                    @Override // org.telegram.tgnet.tl.TL_stars$TL_starGiftUnique, org.telegram.tgnet.TLObject
                    public void readParams(InputSerializedData inputSerializedData, boolean z) {
                        int int32 = inputSerializedData.readInt32(z);
                        this.flags = int32;
                        this.require_premium = TLObject.hasFlag(int32, 64);
                        this.resale_ton_only = TLObject.hasFlag(this.flags, 128);
                        this.id = inputSerializedData.readInt64(z);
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
                    }

                    @Override // org.telegram.tgnet.tl.TL_stars$TL_starGiftUnique, org.telegram.tgnet.TLObject
                    public void serializeToStream(OutputSerializedData outputSerializedData) {
                        outputSerializedData.writeInt32(975654224);
                        int i2 = this.flags;
                        ArrayList arrayList = this.resell_amount;
                        int flag = TLObject.setFlag(i2, 16, (arrayList == null || arrayList.isEmpty()) ? false : true);
                        this.flags = flag;
                        int flag2 = TLObject.setFlag(flag, 64, this.require_premium);
                        this.flags = flag2;
                        int flag3 = TLObject.setFlag(flag2, 128, this.resale_ton_only);
                        this.flags = flag3;
                        outputSerializedData.writeInt32(flag3);
                        outputSerializedData.writeInt64(this.id);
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
                    }
                };
            case 1237678029:
                return new TL_stars$TL_starGift() { // from class: org.telegram.tgnet.tl.TL_stars$TL_starGift_layer195
                    @Override // org.telegram.tgnet.tl.TL_stars$TL_starGift, org.telegram.tgnet.TLObject
                    public void serializeToStream(OutputSerializedData outputSerializedData) {
                        outputSerializedData.writeInt32(1237678029);
                        int i2 = this.limited ? this.flags | 1 : this.flags & (-2);
                        this.flags = i2;
                        int i3 = this.sold_out ? i2 | 2 : i2 & (-3);
                        this.flags = i3;
                        int i4 = this.birthday ? i3 | 4 : i3 & (-5);
                        this.flags = i4;
                        outputSerializedData.writeInt32(i4);
                        outputSerializedData.writeInt64(this.id);
                        this.sticker.serializeToStream(outputSerializedData);
                        outputSerializedData.writeInt64(this.stars);
                        if ((this.flags & 1) != 0) {
                            outputSerializedData.writeInt32(this.availability_remains);
                            outputSerializedData.writeInt32(this.availability_total);
                        }
                        outputSerializedData.writeInt64(this.convert_stars);
                        if ((this.flags & 2) != 0) {
                            outputSerializedData.writeInt32(this.first_sale_date);
                            outputSerializedData.writeInt32(this.last_sale_date);
                        }
                    }

                    @Override // org.telegram.tgnet.tl.TL_stars$TL_starGift, org.telegram.tgnet.TLObject
                    public void readParams(InputSerializedData inputSerializedData, boolean z) {
                        int int32 = inputSerializedData.readInt32(z);
                        this.flags = int32;
                        this.limited = (int32 & 1) != 0;
                        this.sold_out = (int32 & 2) != 0;
                        this.birthday = (int32 & 4) != 0;
                        this.id = inputSerializedData.readInt64(z);
                        this.sticker = TLRPC.Document.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
                        this.stars = inputSerializedData.readInt64(z);
                        if ((this.flags & 1) != 0) {
                            this.availability_remains = inputSerializedData.readInt32(z);
                            this.availability_total = inputSerializedData.readInt32(z);
                        }
                        this.convert_stars = inputSerializedData.readInt64(z);
                        if ((this.flags & 2) != 0) {
                            this.first_sale_date = inputSerializedData.readInt32(z);
                            this.last_sale_date = inputSerializedData.readInt32(z);
                        }
                    }
                };
            case 1453155529:
                return new TL_stars$TL_starGiftUnique();
            case 1549979985:
                return new TL_stars$TL_starGiftUnique() { // from class: org.telegram.tgnet.tl.TL_stars$TL_starGiftUnique_layer202
                    @Override // org.telegram.tgnet.tl.TL_stars$TL_starGiftUnique, org.telegram.tgnet.TLObject
                    public void readParams(InputSerializedData inputSerializedData, boolean z) {
                        this.flags = inputSerializedData.readInt32(z);
                        this.id = inputSerializedData.readInt64(z);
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
                    }

                    @Override // org.telegram.tgnet.tl.TL_stars$TL_starGiftUnique, org.telegram.tgnet.TLObject
                    public void serializeToStream(OutputSerializedData outputSerializedData) {
                        outputSerializedData.writeInt32(1549979985);
                        outputSerializedData.writeInt32(this.flags);
                        outputSerializedData.writeInt64(this.id);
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
                    }
                };
            case 1678891913:
                return new TL_stars$TL_starGiftUnique() { // from class: org.telegram.tgnet.tl.TL_stars$TL_starGiftUnique_layer206
                    @Override // org.telegram.tgnet.tl.TL_stars$TL_starGiftUnique, org.telegram.tgnet.TLObject
                    public void readParams(InputSerializedData inputSerializedData, boolean z) {
                        this.flags = inputSerializedData.readInt32(z);
                        this.id = inputSerializedData.readInt64(z);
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
                        if ((this.flags & 16) != 0) {
                            ArrayList arrayList = new ArrayList();
                            this.resell_amount = arrayList;
                            arrayList.add(TL_stars$StarsAmount.ofStars(inputSerializedData.readInt64(z)));
                        }
                    }

                    @Override // org.telegram.tgnet.tl.TL_stars$TL_starGiftUnique, org.telegram.tgnet.TLObject
                    public void serializeToStream(OutputSerializedData outputSerializedData) {
                        outputSerializedData.writeInt32(1678891913);
                        outputSerializedData.writeInt32(this.flags);
                        outputSerializedData.writeInt64(this.id);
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
                            outputSerializedData.writeInt64(getResellStars());
                        }
                    }
                };
            case 1779697613:
                return new TL_stars$TL_starGiftUnique() { // from class: org.telegram.tgnet.tl.TL_stars$TL_starGiftUnique_layer196
                    @Override // org.telegram.tgnet.tl.TL_stars$TL_starGiftUnique, org.telegram.tgnet.TLObject
                    public void readParams(InputSerializedData inputSerializedData, boolean z) {
                        this.id = inputSerializedData.readInt64(z);
                        this.title = inputSerializedData.readString(z);
                        this.num = inputSerializedData.readInt32(z);
                        TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                        this.owner_id = tL_peerUser;
                        tL_peerUser.user_id = inputSerializedData.readInt64(z);
                        this.attributes = Vector.deserialize(inputSerializedData, new TL_stars$TL_starGiftUnique$$ExternalSyntheticLambda0(), z);
                        this.availability_issued = inputSerializedData.readInt32(z);
                        this.availability_total = inputSerializedData.readInt32(z);
                    }

                    @Override // org.telegram.tgnet.tl.TL_stars$TL_starGiftUnique, org.telegram.tgnet.TLObject
                    public void serializeToStream(OutputSerializedData outputSerializedData) {
                        outputSerializedData.writeInt32(1779697613);
                        outputSerializedData.writeInt64(this.id);
                        outputSerializedData.writeString(this.title);
                        outputSerializedData.writeInt32(this.num);
                        outputSerializedData.writeInt64(this.owner_id.user_id);
                        Vector.serialize(outputSerializedData, this.attributes);
                        outputSerializedData.writeInt32(this.availability_issued);
                        outputSerializedData.writeInt32(this.availability_total);
                    }
                };
            case 2139438098:
                return new TL_stars$TL_starGift() { // from class: org.telegram.tgnet.tl.TL_stars$TL_starGift_layer209
                    @Override // org.telegram.tgnet.tl.TL_stars$TL_starGift, org.telegram.tgnet.TLObject
                    public void serializeToStream(OutputSerializedData outputSerializedData) {
                        outputSerializedData.writeInt32(2139438098);
                        int i2 = this.limited ? this.flags | 1 : this.flags & (-2);
                        this.flags = i2;
                        int i3 = this.sold_out ? i2 | 2 : i2 & (-3);
                        this.flags = i3;
                        int i4 = this.birthday ? i3 | 4 : i3 & (-5);
                        this.flags = i4;
                        int i5 = this.can_upgrade ? i4 | 8 : i4 & (-9);
                        this.flags = i5;
                        outputSerializedData.writeInt32(i5);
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
                    }

                    @Override // org.telegram.tgnet.tl.TL_stars$TL_starGift, org.telegram.tgnet.TLObject
                    public void readParams(InputSerializedData inputSerializedData, boolean z) {
                        int int32 = inputSerializedData.readInt32(z);
                        this.flags = int32;
                        this.limited = (int32 & 1) != 0;
                        this.sold_out = (int32 & 2) != 0;
                        this.birthday = (int32 & 4) != 0;
                        this.can_upgrade = (int32 & 8) != 0;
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
                    }
                };
            default:
                return null;
        }
    }

    public static TL_stars$StarGift TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return (TL_stars$StarGift) TLObject.TLdeserialize(TL_stars$StarGift.class, fromConstructor(i), inputSerializedData, i, z);
    }

    public TLRPC.Document getDocument() {
        TLRPC.Document document = this.sticker;
        if (document != null) {
            return document;
        }
        for (TL_stars$StarGiftAttribute tL_stars$StarGiftAttribute : this.attributes) {
            if (tL_stars$StarGiftAttribute instanceof TL_stars$starGiftAttributeModel) {
                return ((TL_stars$starGiftAttributeModel) tL_stars$StarGiftAttribute).document;
            }
        }
        return null;
    }
}
