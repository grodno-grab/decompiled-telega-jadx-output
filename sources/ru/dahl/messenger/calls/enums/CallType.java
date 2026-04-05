package ru.dahl.messenger.calls.enums;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import ru.dahl.messenger.utils.Tracker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: CallType.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class CallType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CallType[] $VALUES;
    public static final CallType p2p = new CallType("p2p", 0);
    public static final CallType group = new CallType(Tracker.InviteAnalyticsConstants.CHAT_TYPE_GROUP, 1);

    private static final /* synthetic */ CallType[] $values() {
        return new CallType[]{p2p, group};
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    private CallType(String str, int i) {
    }

    static {
        CallType[] callTypeArr$values = $values();
        $VALUES = callTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(callTypeArr$values);
    }

    public static CallType valueOf(String str) {
        return (CallType) Enum.valueOf(CallType.class, str);
    }

    public static CallType[] values() {
        return (CallType[]) $VALUES.clone();
    }
}
