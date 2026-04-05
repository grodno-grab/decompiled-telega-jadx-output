package ru.dahl.messenger.ui.mvvm;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: BaseStateFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class LifecycleEvent {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ LifecycleEvent[] $VALUES;
    public static final LifecycleEvent RESUME = new LifecycleEvent("RESUME", 0);
    public static final LifecycleEvent PAUSE = new LifecycleEvent("PAUSE", 1);

    private static final /* synthetic */ LifecycleEvent[] $values() {
        return new LifecycleEvent[]{RESUME, PAUSE};
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    private LifecycleEvent(String str, int i) {
    }

    static {
        LifecycleEvent[] lifecycleEventArr$values = $values();
        $VALUES = lifecycleEventArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(lifecycleEventArr$values);
    }

    public static LifecycleEvent valueOf(String str) {
        return (LifecycleEvent) Enum.valueOf(LifecycleEvent.class, str);
    }

    public static LifecycleEvent[] values() {
        return (LifecycleEvent[]) $VALUES.clone();
    }
}
