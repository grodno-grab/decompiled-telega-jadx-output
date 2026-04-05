package ru.ok.android.externcalls.sdk.exception;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: Domain.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class Domain {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ Domain[] $VALUES;
    public static final Domain NETWORK = new Domain("NETWORK", 0);
    public static final Domain SERVER = new Domain("SERVER", 1);
    public static final Domain INTERNAL = new Domain("INTERNAL", 2);
    public static final Domain EXTERNAL = new Domain("EXTERNAL", 3);
    public static final Domain UNKNOWN = new Domain("UNKNOWN", 4);

    private static final /* synthetic */ Domain[] $values() {
        return new Domain[]{NETWORK, SERVER, INTERNAL, EXTERNAL, UNKNOWN};
    }

    public static Domain valueOf(String str) {
        return (Domain) Enum.valueOf(Domain.class, str);
    }

    public static Domain[] values() {
        return (Domain[]) $VALUES.clone();
    }

    private Domain(String str, int i) {
    }

    static {
        Domain[] domainArr$values = $values();
        $VALUES = domainArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(domainArr$values);
    }
}
