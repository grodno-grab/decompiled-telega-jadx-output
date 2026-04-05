package org.telegram.tgnet.tl;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* JADX INFO: loaded from: classes3.dex */
public abstract class TL_stars$StarGiftCollections extends TLObject {
    public ArrayList collections = new ArrayList();

    public static TL_stars$StarGiftCollections TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TL_stars$StarGiftCollections tL_stars$StarGiftCollections;
        if (i != -1977011469) {
            tL_stars$StarGiftCollections = i != -1598402793 ? null : new TL_stars$StarGiftCollections() { // from class: org.telegram.tgnet.tl.TL_stars$TL_starGiftCollectionsNotModified
                @Override // org.telegram.tgnet.TLObject
                public void serializeToStream(OutputSerializedData outputSerializedData) {
                    outputSerializedData.writeInt32(-1598402793);
                }
            };
        } else {
            tL_stars$StarGiftCollections = new TL_stars$StarGiftCollections() { // from class: org.telegram.tgnet.tl.TL_stars$TL_starGiftCollections
                @Override // org.telegram.tgnet.TLObject
                public void serializeToStream(OutputSerializedData outputSerializedData) {
                    outputSerializedData.writeInt32(-1977011469);
                    Vector.serialize(outputSerializedData, this.collections);
                }

                @Override // org.telegram.tgnet.TLObject
                public void readParams(InputSerializedData inputSerializedData2, boolean z2) {
                    this.collections = Vector.deserialize(inputSerializedData2, new Vector.TLDeserializer() { // from class: org.telegram.tgnet.tl.TL_stars$TL_starGiftCollections$$ExternalSyntheticLambda0
                        @Override // org.telegram.tgnet.Vector.TLDeserializer
                        public final TLObject deserialize(InputSerializedData inputSerializedData3, int i2, boolean z3) {
                            return TL_stars$TL_starGiftCollection.TLdeserialize(inputSerializedData3, i2, z3);
                        }
                    }, z2);
                }
            };
        }
        return (TL_stars$StarGiftCollections) TLObject.TLdeserialize(TL_stars$StarGiftCollections.class, tL_stars$StarGiftCollections, inputSerializedData, i, z);
    }
}
