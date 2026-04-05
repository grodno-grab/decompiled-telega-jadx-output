package org.telegram.tgnet.tl;

import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;

/* JADX INFO: loaded from: classes3.dex */
public abstract class TL_stories$stories_AllStories extends TLObject {
    public static TL_stories$stories_AllStories TLdeserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        TLObject tL_stories$TL_stories_allStoriesNotModified;
        if (i == 291044926) {
            tL_stories$TL_stories_allStoriesNotModified = new TL_stories$TL_stories_allStoriesNotModified();
        } else {
            tL_stories$TL_stories_allStoriesNotModified = i != 1862033025 ? null : new TL_stories$TL_stories_allStories();
        }
        return (TL_stories$stories_AllStories) TLObject.TLdeserialize(TL_stories$stories_AllStories.class, tL_stories$TL_stories_allStoriesNotModified, inputSerializedData, i, z);
    }
}
