package org.telegram.tgnet.tl;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* JADX INFO: loaded from: classes3.dex */
public class TL_stars$getSavedStarGifts extends TLMethod {
    public int collection_id;
    public boolean exclude_saved;
    public boolean exclude_unique;
    public boolean exclude_unlimited;
    public boolean exclude_unsaved;
    public boolean exclude_unupgradable;
    public boolean exclude_upgradable;
    public int flags;
    public int limit;
    public String offset;
    public TLRPC.InputPeer peer;
    public boolean peer_color_available;
    public boolean sort_by_value;

    @Override // org.telegram.tgnet.TLMethod
    public TL_stars$TL_payments_savedStarGifts deserializeResponseT(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_stars$TL_payments_savedStarGifts.TLdeserialize(inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1558583959);
        int i = this.exclude_unsaved ? this.flags | 1 : this.flags & (-2);
        this.flags = i;
        int i2 = this.exclude_saved ? i | 2 : i & (-3);
        this.flags = i2;
        int i3 = this.exclude_unlimited ? i2 | 4 : i2 & (-5);
        this.flags = i3;
        int i4 = this.exclude_unique ? i3 | 16 : i3 & (-17);
        this.flags = i4;
        int i5 = this.sort_by_value ? i4 | 32 : i4 & (-33);
        this.flags = i5;
        int flag = TLObject.setFlag(i5, 128, this.exclude_upgradable);
        this.flags = flag;
        int flag2 = TLObject.setFlag(flag, 256, this.exclude_unupgradable);
        this.flags = flag2;
        int flag3 = TLObject.setFlag(flag2, 512, this.peer_color_available);
        this.flags = flag3;
        outputSerializedData.writeInt32(flag3);
        this.peer.serializeToStream(outputSerializedData);
        if (TLObject.hasFlag(this.flags, 64)) {
            outputSerializedData.writeInt32(this.collection_id);
        }
        outputSerializedData.writeString(this.offset);
        outputSerializedData.writeInt32(this.limit);
    }
}
