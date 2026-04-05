package org.telegram.tgnet.tl;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* JADX INFO: loaded from: classes3.dex */
public class TL_stats$TL_statsGroupTopPoster extends TLObject {
    public int avg_chars;
    public int messages;
    public long user_id;

    public static TL_stats$TL_statsGroupTopPoster TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return (TL_stats$TL_statsGroupTopPoster) TLObject.TLdeserialize(TL_stats$TL_statsGroupTopPoster.class, -1660637285 != i ? null : new TL_stats$TL_statsGroupTopPoster(), inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.user_id = inputSerializedData.readInt64(z);
        this.messages = inputSerializedData.readInt32(z);
        this.avg_chars = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-1660637285);
        outputSerializedData.writeInt64(this.user_id);
        outputSerializedData.writeInt32(this.messages);
        outputSerializedData.writeInt32(this.avg_chars);
    }
}
