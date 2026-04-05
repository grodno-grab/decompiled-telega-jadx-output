package org.telegram.tgnet.tl;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* JADX INFO: loaded from: classes3.dex */
public class TL_account$getMultiWallPapers extends TLObject {
    public ArrayList wallpapers = new ArrayList();

    @Override // org.telegram.tgnet.TLObject
    public TLObject deserializeResponse(InputSerializedData inputSerializedData, int i, boolean z) {
        return Vector.TLDeserialize(inputSerializedData, i, z, new TL_account$TL_wallPapers$$ExternalSyntheticLambda0());
    }

    @Override // org.telegram.tgnet.TLObject
    public void serializeToStream(OutputSerializedData outputSerializedData) {
        outputSerializedData.writeInt32(1705865692);
        Vector.serialize(outputSerializedData, this.wallpapers);
    }
}
