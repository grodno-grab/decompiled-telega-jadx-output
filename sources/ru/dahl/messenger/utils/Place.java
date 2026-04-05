package ru.dahl.messenger.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: DahlUtils.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class Place {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ Place[] $VALUES;
    private final String value;
    public static final Place AfterLogin = new Place("AfterLogin", 0, "after_login");
    public static final Place InChat = new Place("InChat", 1, "in_chat");
    public static final Place AfterTerminateCall = new Place("AfterTerminateCall", 2, "after_terminate_call");
    public static final Place OnReturn = new Place("OnReturn", 3, "on_return");

    private static final /* synthetic */ Place[] $values() {
        return new Place[]{AfterLogin, InChat, AfterTerminateCall, OnReturn};
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    private Place(String str, int i, String str2) {
        this.value = str2;
    }

    public final String getValue() {
        return this.value;
    }

    static {
        Place[] placeArr$values = $values();
        $VALUES = placeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(placeArr$values);
    }

    public static Place valueOf(String str) {
        return (Place) Enum.valueOf(Place.class, str);
    }

    public static Place[] values() {
        return (Place[]) $VALUES.clone();
    }
}
