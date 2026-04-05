package org.telegram.tgnet.tl;

import org.telegram.tgnet.OutputSerializedData;

/* JADX INFO: loaded from: classes3.dex */
public class TL_account$requirementToContactPremium extends TL_account$RequirementToContact {
    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(-444472087);
    }
}
