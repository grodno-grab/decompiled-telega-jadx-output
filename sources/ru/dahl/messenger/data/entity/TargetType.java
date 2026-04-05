package ru.dahl.messenger.data.entity;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import ru.dahl.messenger.R;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: BlacklistObject.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class TargetType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TargetType[] $VALUES;
    private final int stringKey;
    private final String value;
    public static final TargetType USER = new TargetType("USER", 0, ParentalControlListObject.TYPE_USER, R.string.user);
    public static final TargetType CHANNEL = new TargetType("CHANNEL", 1, ParentalControlListObject.TYPE_CHANNEL, R.string.channel);
    public static final TargetType CHAT = new TargetType("CHAT", 2, ParentalControlListObject.TYPE_CHAT, R.string.chat);
    public static final TargetType BOT = new TargetType("BOT", 3, ParentalControlListObject.TYPE_BOT, R.string.bot);

    private static final /* synthetic */ TargetType[] $values() {
        return new TargetType[]{USER, CHANNEL, CHAT, BOT};
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    private TargetType(String str, int i, String str2, int i2) {
        this.value = str2;
        this.stringKey = i2;
    }

    public final int getStringKey() {
        return this.stringKey;
    }

    public final String getValue() {
        return this.value;
    }

    static {
        TargetType[] targetTypeArr$values = $values();
        $VALUES = targetTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(targetTypeArr$values);
    }

    public static TargetType valueOf(String str) {
        return (TargetType) Enum.valueOf(TargetType.class, str);
    }

    public static TargetType[] values() {
        return (TargetType[]) $VALUES.clone();
    }
}
