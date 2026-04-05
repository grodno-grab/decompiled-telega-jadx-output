package org.telegram.tgnet.tl;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* JADX INFO: loaded from: classes3.dex */
public class TL_stats$TL_statsGroupTopInviter extends TLObject {
    public int invitations;
    public long user_id;

    public static TL_stats$TL_statsGroupTopInviter TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return (TL_stats$TL_statsGroupTopInviter) TLObject.TLdeserialize(TL_stats$TL_statsGroupTopInviter.class, 1398765469 != i ? null : new TL_stats$TL_statsGroupTopInviter(), inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.user_id = inputSerializedData.readInt64(z);
        this.invitations = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1398765469);
        outputSerializedData.writeInt64(this.user_id);
        outputSerializedData.writeInt32(this.invitations);
    }
}
