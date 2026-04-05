package org.telegram.tgnet.tl;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* JADX INFO: loaded from: classes3.dex */
public class TL_stories$TL_premium_applyBoost extends TLObject {
    public static int constructor = 1803396934;
    public int flags;
    public TLRPC.InputPeer peer;
    public ArrayList slots = new ArrayList();

    @Override // org.telegram.tgnet.TLObject
    public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
        return TL_stories$TL_premium_myBoosts.TLdeserialize(inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(constructor);
        outputSerializedData.writeInt32(this.flags);
        if ((this.flags & 1) != 0) {
            Vector.serializeInt(outputSerializedData, this.slots);
        }
        this.peer.serializeToStream(outputSerializedData);
    }
}
