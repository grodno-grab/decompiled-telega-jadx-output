package ru.ok.android.externcalls.sdk.feedback;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: ParticipantFeedbackSource.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class ParticipantFeedbackSource {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ParticipantFeedbackSource[] $VALUES;
    public static final ParticipantFeedbackSource USER_CLICK = new ParticipantFeedbackSource("USER_CLICK", 0);
    public static final ParticipantFeedbackSource GESTURES = new ParticipantFeedbackSource("GESTURES", 1);
    public static final ParticipantFeedbackSource UNKNOWN = new ParticipantFeedbackSource("UNKNOWN", 2);

    private static final /* synthetic */ ParticipantFeedbackSource[] $values() {
        return new ParticipantFeedbackSource[]{USER_CLICK, GESTURES, UNKNOWN};
    }

    public static ParticipantFeedbackSource valueOf(String str) {
        return (ParticipantFeedbackSource) Enum.valueOf(ParticipantFeedbackSource.class, str);
    }

    public static ParticipantFeedbackSource[] values() {
        return (ParticipantFeedbackSource[]) $VALUES.clone();
    }

    private ParticipantFeedbackSource(String str, int i) {
    }

    static {
        ParticipantFeedbackSource[] participantFeedbackSourceArr$values = $values();
        $VALUES = participantFeedbackSourceArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(participantFeedbackSourceArr$values);
    }
}
