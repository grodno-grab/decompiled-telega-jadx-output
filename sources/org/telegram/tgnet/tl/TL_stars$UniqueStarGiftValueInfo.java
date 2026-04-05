package org.telegram.tgnet.tl;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* JADX INFO: loaded from: classes3.dex */
public class TL_stars$UniqueStarGiftValueInfo extends TLObject {
    public long average_price;
    public String currency;
    public int flags;
    public long floor_price;
    public int fragment_listed_count;
    public String fragment_listed_url;
    public int initial_sale_date;
    public long initial_sale_price;
    public long initial_sale_stars;
    public int last_sale_date;
    public boolean last_sale_on_fragment;
    public long last_sale_price;
    public int listed_count;
    public long value;
    public boolean value_is_average;

    public static TL_stars$UniqueStarGiftValueInfo TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return (TL_stars$UniqueStarGiftValueInfo) TLObject.TLdeserialize(TL_stars$UniqueStarGiftValueInfo.class, i == 1362093126 ? new TL_stars$UniqueStarGiftValueInfo() : null, inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1362093126);
        int flag = TLObject.setFlag(this.flags, 2, this.last_sale_on_fragment);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 64, this.value_is_average);
        this.flags = flag2;
        outputSerializedData.writeInt32(flag2);
        outputSerializedData.writeString(this.currency);
        outputSerializedData.writeInt64(this.value);
        outputSerializedData.writeInt32(this.initial_sale_date);
        outputSerializedData.writeInt64(this.initial_sale_stars);
        outputSerializedData.writeInt64(this.initial_sale_price);
        if (TLObject.hasFlag(this.flags, 1)) {
            outputSerializedData.writeInt32(this.last_sale_date);
            outputSerializedData.writeInt64(this.last_sale_price);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            outputSerializedData.writeInt64(this.floor_price);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            outputSerializedData.writeInt64(this.average_price);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            outputSerializedData.writeInt32(this.listed_count);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            outputSerializedData.writeInt32(this.fragment_listed_count);
            outputSerializedData.writeString(this.fragment_listed_url);
        }
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        int int32 = inputSerializedData.readInt32(z);
        this.flags = int32;
        this.last_sale_on_fragment = TLObject.hasFlag(int32, 2);
        this.value_is_average = TLObject.hasFlag(this.flags, 64);
        this.currency = inputSerializedData.readString(z);
        this.value = inputSerializedData.readInt64(z);
        this.initial_sale_date = inputSerializedData.readInt32(z);
        this.initial_sale_stars = inputSerializedData.readInt64(z);
        this.initial_sale_price = inputSerializedData.readInt64(z);
        if (TLObject.hasFlag(this.flags, 1)) {
            this.last_sale_date = inputSerializedData.readInt32(z);
            this.last_sale_price = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags, 4)) {
            this.floor_price = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags, 8)) {
            this.average_price = inputSerializedData.readInt64(z);
        }
        if (TLObject.hasFlag(this.flags, 16)) {
            this.listed_count = inputSerializedData.readInt32(z);
        }
        if (TLObject.hasFlag(this.flags, 32)) {
            this.fragment_listed_count = inputSerializedData.readInt32(z);
            this.fragment_listed_url = inputSerializedData.readString(z);
        }
    }
}
