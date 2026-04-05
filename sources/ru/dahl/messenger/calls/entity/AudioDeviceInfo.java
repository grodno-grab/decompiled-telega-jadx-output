package ru.dahl.messenger.calls.entity;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AudioDeviceInfo.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class AudioDeviceInfo {
    private final String deviceName;
    private final AudioDeviceType type;

    public static /* synthetic */ AudioDeviceInfo copy$default(AudioDeviceInfo audioDeviceInfo, AudioDeviceType audioDeviceType, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            audioDeviceType = audioDeviceInfo.type;
        }
        if ((i & 2) != 0) {
            str = audioDeviceInfo.deviceName;
        }
        return audioDeviceInfo.copy(audioDeviceType, str);
    }

    public final AudioDeviceType component1() {
        return this.type;
    }

    public final String component2() {
        return this.deviceName;
    }

    public final AudioDeviceInfo copy(AudioDeviceType type, String str) {
        Intrinsics.checkNotNullParameter(type, "type");
        return new AudioDeviceInfo(type, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AudioDeviceInfo)) {
            return false;
        }
        AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) obj;
        return this.type == audioDeviceInfo.type && Intrinsics.areEqual(this.deviceName, audioDeviceInfo.deviceName);
    }

    public int hashCode() {
        int iHashCode = this.type.hashCode() * 31;
        String str = this.deviceName;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "AudioDeviceInfo(type=" + this.type + ", deviceName=" + this.deviceName + ")";
    }

    public AudioDeviceInfo(AudioDeviceType type, String str) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.type = type;
        this.deviceName = str;
    }

    public final AudioDeviceType getType() {
        return this.type;
    }

    public final String getDeviceName() {
        return this.deviceName;
    }

    public final boolean isBluetooth() {
        return this.type == AudioDeviceType.BLUETOOTH;
    }

    public final boolean isSpeakerPhone() {
        return this.type == AudioDeviceType.SPEAKER_PHONE;
    }

    public final boolean isHeadsetPlugged() {
        return this.type == AudioDeviceType.WIRED_HEADSET;
    }
}
