package org.telegram.tgnet.tl;

import java.util.ArrayList;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.OutputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;

/* JADX INFO: loaded from: classes3.dex */
public abstract class TL_stories$StoryViews extends TLObject {
    public int flags;
    public int forwards_count;
    public boolean has_viewers;
    public int reactions_count;
    public int views_count;
    public ArrayList recent_viewers = new ArrayList();
    public ArrayList reactions = new ArrayList();

    public static TL_stories$StoryViews TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tL_stories$TL_storyViews;
        if (i == -1923523370) {
            tL_stories$TL_storyViews = new TL_stories$TL_storyViews();
        } else if (i != -968094825) {
            tL_stories$TL_storyViews = i != -748199729 ? null : new TL_stories$StoryViews() { // from class: org.telegram.tgnet.tl.TL_stories$TL_storyViews_layer160
                @Override // org.telegram.tgnet.TLObject
                public void readParams(InputSerializedData inputSerializedData2, boolean z2) {
                    this.flags = inputSerializedData2.readInt32(z2);
                    this.views_count = inputSerializedData2.readInt32(z2);
                    if ((this.flags & 1) != 0) {
                        this.recent_viewers = Vector.deserializeLong(inputSerializedData2, z2);
                    }
                }

                @Override // org.telegram.tgnet.TLObject
                public void serializeToStream(OutputSerializedData outputSerializedData) {
                    outputSerializedData.writeInt32(-748199729);
                    outputSerializedData.writeInt32(this.flags);
                    outputSerializedData.writeInt32(this.views_count);
                    if ((this.flags & 1) != 0) {
                        Vector.serializeLong(outputSerializedData, this.recent_viewers);
                    }
                }
            };
        } else {
            tL_stories$TL_storyViews = new TL_stories$StoryViews() { // from class: org.telegram.tgnet.tl.TL_stories$TL_storyViews_layer161
                @Override // org.telegram.tgnet.TLObject
                public void readParams(InputSerializedData inputSerializedData2, boolean z2) {
                    this.flags = inputSerializedData2.readInt32(z2);
                    this.views_count = inputSerializedData2.readInt32(z2);
                    this.reactions_count = inputSerializedData2.readInt32(z2);
                    if ((this.flags & 1) != 0) {
                        this.recent_viewers = Vector.deserializeLong(inputSerializedData2, z2);
                    }
                }

                @Override // org.telegram.tgnet.TLObject
                public void serializeToStream(OutputSerializedData outputSerializedData) {
                    outputSerializedData.writeInt32(-968094825);
                    outputSerializedData.writeInt32(this.flags);
                    outputSerializedData.writeInt32(this.views_count);
                    outputSerializedData.writeInt32(this.reactions_count);
                    if ((this.flags & 1) != 0) {
                        Vector.serializeLong(outputSerializedData, this.recent_viewers);
                    }
                }
            };
        }
        return (TL_stories$StoryViews) TLObject.TLdeserialize(TL_stories$StoryViews.class, tL_stories$TL_storyViews, inputSerializedData, i, z);
    }
}
