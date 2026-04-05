package ru.ok.android.webrtc.mediaadaptation;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes5.dex */
public final class MediaAdaptation$NetworkCondition {
    public static final MediaAdaptation$NetworkCondition BAD_LEVEL_1;
    public static final MediaAdaptation$NetworkCondition BAD_LEVEL_2;
    public static final MediaAdaptation$NetworkCondition GOOD;
    public static final /* synthetic */ MediaAdaptation$NetworkCondition[] b;
    public static final /* synthetic */ EnumEntries c;
    public final String a;

    static {
        MediaAdaptation$NetworkCondition mediaAdaptation$NetworkCondition = new MediaAdaptation$NetworkCondition("GOOD", 0, "good");
        GOOD = mediaAdaptation$NetworkCondition;
        MediaAdaptation$NetworkCondition mediaAdaptation$NetworkCondition2 = new MediaAdaptation$NetworkCondition("BAD_LEVEL_1", 1, "bad_1");
        BAD_LEVEL_1 = mediaAdaptation$NetworkCondition2;
        MediaAdaptation$NetworkCondition mediaAdaptation$NetworkCondition3 = new MediaAdaptation$NetworkCondition("BAD_LEVEL_2", 2, "bad_2");
        BAD_LEVEL_2 = mediaAdaptation$NetworkCondition3;
        MediaAdaptation$NetworkCondition[] mediaAdaptation$NetworkConditionArr = {mediaAdaptation$NetworkCondition, mediaAdaptation$NetworkCondition2, mediaAdaptation$NetworkCondition3};
        b = mediaAdaptation$NetworkConditionArr;
        c = EnumEntriesKt.enumEntries(mediaAdaptation$NetworkConditionArr);
    }

    public MediaAdaptation$NetworkCondition(String str, int i, String str2) {
        this.a = str2;
    }

    public static MediaAdaptation$NetworkCondition valueOf(String str) {
        return (MediaAdaptation$NetworkCondition) Enum.valueOf(MediaAdaptation$NetworkCondition.class, str);
    }

    public static MediaAdaptation$NetworkCondition[] values() {
        return (MediaAdaptation$NetworkCondition[]) b.clone();
    }

    public final String getKey() {
        return this.a;
    }
}
