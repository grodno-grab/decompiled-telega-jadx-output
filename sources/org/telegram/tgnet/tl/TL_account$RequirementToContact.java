package org.telegram.tgnet.tl;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;

/* JADX INFO: loaded from: classes3.dex */
public abstract class TL_account$RequirementToContact extends TLObject {
    public static TL_account$RequirementToContact TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tL_account$requirementToContactPaidMessages;
        if (i == -1258914157) {
            tL_account$requirementToContactPaidMessages = new TL_account$requirementToContactPaidMessages();
        } else if (i != -444472087) {
            tL_account$requirementToContactPaidMessages = i != 84580409 ? null : new TL_account$RequirementToContact() { // from class: org.telegram.tgnet.tl.TL_account$requirementToContactEmpty
                @Override // org.telegram.tgnet.TLObject
                public void serializeToStream(OutputSerializedData outputSerializedData) {
                    outputSerializedData.writeInt32(84580409);
                }
            };
        } else {
            tL_account$requirementToContactPaidMessages = new TL_account$requirementToContactPremium();
        }
        return (TL_account$RequirementToContact) TLObject.TLdeserialize(TL_account$RequirementToContact.class, tL_account$requirementToContactPaidMessages, inputSerializedData, i, z);
    }
}
