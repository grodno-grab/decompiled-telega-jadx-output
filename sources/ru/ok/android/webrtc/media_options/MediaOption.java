package ru.ok.android.webrtc.media_options;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: MediaOption.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class MediaOption {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ MediaOption[] $VALUES;
    public static final MediaOption AUDIO = new MediaOption("AUDIO", 0);
    public static final MediaOption VIDEO = new MediaOption("VIDEO", 1);
    public static final MediaOption SCREEN_SHARING = new MediaOption("SCREEN_SHARING", 2);
    public static final MediaOption MOVIE_SHARING = new MediaOption("MOVIE_SHARING", 3);

    private static final /* synthetic */ MediaOption[] $values() {
        return new MediaOption[]{AUDIO, VIDEO, SCREEN_SHARING, MOVIE_SHARING};
    }

    public static MediaOption valueOf(String str) {
        return (MediaOption) Enum.valueOf(MediaOption.class, str);
    }

    public static MediaOption[] values() {
        return (MediaOption[]) $VALUES.clone();
    }

    private MediaOption(String str, int i) {
    }

    static {
        MediaOption[] mediaOptionArr$values = $values();
        $VALUES = mediaOptionArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(mediaOptionArr$values);
    }
}
