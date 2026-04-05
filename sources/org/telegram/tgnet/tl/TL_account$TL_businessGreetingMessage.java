package org.telegram.tgnet.tl;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* JADX INFO: loaded from: classes3.dex */
public class TL_account$TL_businessGreetingMessage extends TLObject {
    public int no_activity_days;
    public TL_account$TL_businessRecipients recipients;
    public int shortcut_id;

    public static TL_account$TL_businessGreetingMessage TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return (TL_account$TL_businessGreetingMessage) TLObject.TLdeserialize(TL_account$TL_businessGreetingMessage.class, i != -451302485 ? null : new TL_account$TL_businessGreetingMessage(), inputSerializedData, i, z);
    }

    @Override // org.telegram.tgnet.TLObject
    public void readParams(InputSerializedData inputSerializedData, boolean z) {
        this.shortcut_id = inputSerializedData.readInt32(z);
        this.recipients = TL_account$TL_businessRecipients.TLdeserialize(inputSerializedData, inputSerializedData.readInt32(z), z);
        this.no_activity_days = inputSerializedData.readInt32(z);
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-451302485);
        outputSerializedData.writeInt32(this.shortcut_id);
        this.recipients.serializeToStream(outputSerializedData);
        outputSerializedData.writeInt32(this.no_activity_days);
    }
}
