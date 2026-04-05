package org.telegram.tgnet.tl;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* JADX INFO: loaded from: classes3.dex */
public abstract class TL_stats$PublicForward extends TLObject {
    public static TL_stats$PublicForward TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tL_stories$TL_publicForwardStory;
        if (i != -302797360) {
            tL_stories$TL_publicForwardStory = i != 32685898 ? null : new TL_stats$TL_publicForwardMessage();
        } else {
            tL_stories$TL_publicForwardStory = new TL_stories$TL_publicForwardStory();
        }
        return (TL_stats$PublicForward) TLObject.TLdeserialize(TL_stats$PublicForward.class, tL_stories$TL_publicForwardStory, inputSerializedData, i, z);
    }
}
