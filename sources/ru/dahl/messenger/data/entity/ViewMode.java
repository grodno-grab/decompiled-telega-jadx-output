package ru.dahl.messenger.data.entity;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: DahlUser.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class ViewMode {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ViewMode[] $VALUES;
    private final String value;
    public static final ViewMode DEFAULT = new ViewMode("DEFAULT", 0, "default");
    public static final ViewMode CHILD = new ViewMode("CHILD", 1, "child");

    private static final /* synthetic */ ViewMode[] $values() {
        return new ViewMode[]{DEFAULT, CHILD};
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    private ViewMode(String str, int i, String str2) {
        this.value = str2;
    }

    public final String getValue() {
        return this.value;
    }

    static {
        ViewMode[] viewModeArr$values = $values();
        $VALUES = viewModeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(viewModeArr$values);
    }

    public static ViewMode valueOf(String str) {
        return (ViewMode) Enum.valueOf(ViewMode.class, str);
    }

    public static ViewMode[] values() {
        return (ViewMode[]) $VALUES.clone();
    }
}
