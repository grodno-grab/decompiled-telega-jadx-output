package ru.ok.android.externcalls.sdk.exception;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: SubDomain.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class SubDomain {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SubDomain[] $VALUES;
    public static final SubDomain RTC = new SubDomain("RTC", 0);
    public static final SubDomain API = new SubDomain("API", 1);
    public static final SubDomain START = new SubDomain("START", 2);
    public static final SubDomain JOIN = new SubDomain("JOIN", 3);
    public static final SubDomain WS = new SubDomain("WS", 4);
    public static final SubDomain WT = new SubDomain("WT", 5);

    private static final /* synthetic */ SubDomain[] $values() {
        return new SubDomain[]{RTC, API, START, JOIN, WS, WT};
    }

    public static SubDomain valueOf(String str) {
        return (SubDomain) Enum.valueOf(SubDomain.class, str);
    }

    public static SubDomain[] values() {
        return (SubDomain[]) $VALUES.clone();
    }

    private SubDomain(String str, int i) {
    }

    static {
        SubDomain[] subDomainArr$values = $values();
        $VALUES = subDomainArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(subDomainArr$values);
    }
}
