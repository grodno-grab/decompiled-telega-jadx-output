package org.telegram.tgnet.tl;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* JADX INFO: loaded from: classes3.dex */
public abstract class TL_stats$PostInteractionCounters extends TLObject {
    public static TL_stats$PostInteractionCounters TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tL_stats$TL_postInteractionCountersStory;
        if (i == -1974989273) {
            tL_stats$TL_postInteractionCountersStory = new TL_stats$TL_postInteractionCountersStory();
        } else {
            tL_stats$TL_postInteractionCountersStory = i != -419066241 ? null : new TL_stats$TL_postInteractionCountersMessage();
        }
        return (TL_stats$PostInteractionCounters) TLObject.TLdeserialize(TL_stats$PostInteractionCounters.class, tL_stats$TL_postInteractionCountersStory, inputSerializedData, i, z);
    }
}
