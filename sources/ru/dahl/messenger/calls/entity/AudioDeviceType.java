package ru.dahl.messenger.calls.entity;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: AudioDeviceInfo.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class AudioDeviceType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AudioDeviceType[] $VALUES;
    public static final AudioDeviceType BLUETOOTH = new AudioDeviceType("BLUETOOTH", 0);
    public static final AudioDeviceType WIRED_HEADSET = new AudioDeviceType("WIRED_HEADSET", 1);
    public static final AudioDeviceType EARPIECE = new AudioDeviceType("EARPIECE", 2);
    public static final AudioDeviceType SPEAKER_PHONE = new AudioDeviceType("SPEAKER_PHONE", 3);
    public static final AudioDeviceType NONE = new AudioDeviceType("NONE", 4);
    public static final AudioDeviceType BLUETOOTH_INTENT = new AudioDeviceType("BLUETOOTH_INTENT", 5);

    private static final /* synthetic */ AudioDeviceType[] $values() {
        return new AudioDeviceType[]{BLUETOOTH, WIRED_HEADSET, EARPIECE, SPEAKER_PHONE, NONE, BLUETOOTH_INTENT};
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    private AudioDeviceType(String str, int i) {
    }

    static {
        AudioDeviceType[] audioDeviceTypeArr$values = $values();
        $VALUES = audioDeviceTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(audioDeviceTypeArr$values);
    }

    public static AudioDeviceType valueOf(String str) {
        return (AudioDeviceType) Enum.valueOf(AudioDeviceType.class, str);
    }

    public static AudioDeviceType[] values() {
        return (AudioDeviceType[]) $VALUES.clone();
    }
}
