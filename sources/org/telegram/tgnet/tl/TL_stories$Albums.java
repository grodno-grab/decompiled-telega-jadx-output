package org.telegram.tgnet.tl;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* JADX INFO: loaded from: classes3.dex */
public abstract class TL_stories$Albums extends TLObject {
    public ArrayList albums;
    public long hash;

    public static TL_stories$Albums TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TL_stories$Albums tL_stories$Albums;
        if (i == -1013417414) {
            tL_stories$Albums = new TL_stories$Albums() { // from class: org.telegram.tgnet.tl.TL_stories$TL_albums
                @Override // org.telegram.tgnet.TLObject
                public void serializeToStream(OutputSerializedData outputSerializedData) {
                    outputSerializedData.writeInt32(-1013417414);
                    outputSerializedData.writeInt64(this.hash);
                    Vector.serialize(outputSerializedData, this.albums);
                }

                @Override // org.telegram.tgnet.TLObject
                public void readParams(InputSerializedData inputSerializedData2, boolean z2) {
                    this.hash = inputSerializedData2.readInt64(z2);
                    this.albums = Vector.deserialize(inputSerializedData2, new Vector.TLDeserializer() { // from class: org.telegram.tgnet.tl.TL_stories$TL_albums$$ExternalSyntheticLambda0
                        @Override // org.telegram.tgnet.Vector.TLDeserializer
                        public final TLObject deserialize(InputSerializedData inputSerializedData3, int i2, boolean z3) {
                            return TL_stories$TL_storyAlbum.TLdeserialize(inputSerializedData3, i2, z3);
                        }
                    }, z2);
                }
            };
        } else {
            tL_stories$Albums = i != 1448008427 ? null : new TL_stories$Albums() { // from class: org.telegram.tgnet.tl.TL_stories$TL_albumsNotModified
                @Override // org.telegram.tgnet.TLObject
                public void readParams(InputSerializedData inputSerializedData2, boolean z2) {
                }

                @Override // org.telegram.tgnet.TLObject
                public void serializeToStream(OutputSerializedData outputSerializedData) {
                    outputSerializedData.writeInt32(1448008427);
                }
            };
        }
        return (TL_stories$Albums) TLObject.TLdeserialize(TL_stories$Albums.class, tL_stories$Albums, inputSerializedData, i, z);
    }
}
