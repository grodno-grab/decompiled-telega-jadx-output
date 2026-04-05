package ru.dahl.messenger.data.rest;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import ru.dahl.messenger.data.entity.ParentalControlListObject;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: SettingsService.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class ConfigType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ConfigType[] $VALUES;
    public static final ConfigType SESSION = new ConfigType("SESSION", 0, "session");
    public static final ConfigType USER = new ConfigType("USER", 1, ParentalControlListObject.TYPE_USER);
    private final String value;

    private static final /* synthetic */ ConfigType[] $values() {
        return new ConfigType[]{SESSION, USER};
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    private ConfigType(String str, int i, String str2) {
        this.value = str2;
    }

    public final String getValue() {
        return this.value;
    }

    static {
        ConfigType[] configTypeArr$values = $values();
        $VALUES = configTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(configTypeArr$values);
    }

    public static ConfigType valueOf(String str) {
        return (ConfigType) Enum.valueOf(ConfigType.class, str);
    }

    public static ConfigType[] values() {
        return (ConfigType[]) $VALUES.clone();
    }
}
