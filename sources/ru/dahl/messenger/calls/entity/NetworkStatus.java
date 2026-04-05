package ru.dahl.messenger.calls.entity;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: Participant.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class NetworkStatus {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ NetworkStatus[] $VALUES;
    public static final NetworkStatus GOOD = new NetworkStatus("GOOD", 0);
    public static final NetworkStatus MEDIUM = new NetworkStatus("MEDIUM", 1);
    public static final NetworkStatus BAD = new NetworkStatus("BAD", 2);

    private static final /* synthetic */ NetworkStatus[] $values() {
        return new NetworkStatus[]{GOOD, MEDIUM, BAD};
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    private NetworkStatus(String str, int i) {
    }

    static {
        NetworkStatus[] networkStatusArr$values = $values();
        $VALUES = networkStatusArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(networkStatusArr$values);
    }

    public static NetworkStatus valueOf(String str) {
        return (NetworkStatus) Enum.valueOf(NetworkStatus.class, str);
    }

    public static NetworkStatus[] values() {
        return (NetworkStatus[]) $VALUES.clone();
    }
}
