package org.telegram.tgnet.tl;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC$TL_attachMenuBots$$ExternalSyntheticLambda1;
import org.telegram.tgnet.TLRPC$TL_channels_adminLogResults$$ExternalSyntheticLambda1;
import org.telegram.tgnet.Vector;

/* JADX INFO: loaded from: classes3.dex */
public class TL_payments$TL_StarGiftAuctionState extends TLObject {
    public ArrayList chats;
    public TL_stars$StarGift gift;
    public TL_stars$StarGiftAuctionState state;
    public int timeout;
    public TL_stars$TL_StarGiftAuctionUserState user_state;
    public ArrayList users;

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1798960364);
        this.gift.serializeToStream(outputSerializedData);
        this.state.serializeToStream(outputSerializedData);
        this.user_state.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.timeout);
        Vector.serialize(outputSerializedData, this.users);
        Vector.serialize(outputSerializedData, this.chats);
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.gift = TL_stars$StarGift.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.state = TL_stars$StarGiftAuctionState.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.user_state = TL_stars$TL_StarGiftAuctionUserState.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.timeout = inputSerializedData.readInt32(z);
        this.users = Vector.deserialize(inputSerializedData, new TLRPC$TL_attachMenuBots$$ExternalSyntheticLambda1(), z);
        this.chats = Vector.deserialize(inputSerializedData, new TLRPC$TL_channels_adminLogResults$$ExternalSyntheticLambda1(), z);
    }

    public static TL_payments$TL_StarGiftAuctionState TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return (TL_payments$TL_StarGiftAuctionState) TLObject.TLdeserialize(TL_payments$TL_StarGiftAuctionState.class, 1798960364 != i ? null : new TL_payments$TL_StarGiftAuctionState(), inputSerializedData, i, z);
    }
}
