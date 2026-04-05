package ru.dahl.messenger.calls.enums;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: CallAckReason.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class CallAckReason {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CallAckReason[] $VALUES;
    public static final CallAckReason answered = new CallAckReason("answered", 0);
    public static final CallAckReason declined = new CallAckReason("declined", 1);
    public static final CallAckReason canceled = new CallAckReason("canceled", 2);

    private static final /* synthetic */ CallAckReason[] $values() {
        return new CallAckReason[]{answered, declined, canceled};
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    private CallAckReason(String str, int i) {
    }

    static {
        CallAckReason[] callAckReasonArr$values = $values();
        $VALUES = callAckReasonArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(callAckReasonArr$values);
    }

    public static CallAckReason valueOf(String str) {
        return (CallAckReason) Enum.valueOf(CallAckReason.class, str);
    }

    public static CallAckReason[] values() {
        return (CallAckReason[]) $VALUES.clone();
    }
}
