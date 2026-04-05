package ru.ok.android.externcalls.sdk.audio;

import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.sdk.audio.CallsAudioManager;

/* JADX INFO: compiled from: CallsAudioDeviceInfo.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class CallsAudioDeviceInfo {
    public static final Companion Companion = new Companion(null);
    private static final CallsAudioDeviceInfo NONE = new CallsAudioDeviceInfo(CallsAudioManager.AudioDeviceType.NONE, "");
    private final CallsAudioManager.AudioDeviceType deviceType;
    private final String name;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CallsAudioDeviceInfo)) {
            return false;
        }
        CallsAudioDeviceInfo callsAudioDeviceInfo = (CallsAudioDeviceInfo) obj;
        return this.deviceType == callsAudioDeviceInfo.deviceType && Intrinsics.areEqual(this.name, callsAudioDeviceInfo.name);
    }

    public int hashCode() {
        return (this.deviceType.hashCode() * 31) + this.name.hashCode();
    }

    public String toString() {
        return "CallsAudioDeviceInfo(deviceType=" + this.deviceType + ", name=" + this.name + ")";
    }

    public CallsAudioDeviceInfo(CallsAudioManager.AudioDeviceType deviceType, String name) {
        Intrinsics.checkNotNullParameter(deviceType, "deviceType");
        Intrinsics.checkNotNullParameter(name, "name");
        this.deviceType = deviceType;
        this.name = name;
    }

    public final CallsAudioManager.AudioDeviceType getDeviceType() {
        return this.deviceType;
    }

    public final String getName() {
        return this.name;
    }

    public final boolean oneOf$calls_audiomanager_release(CallsAudioManager.AudioDeviceType... devices) {
        Intrinsics.checkNotNullParameter(devices, "devices");
        return ArraysKt.contains(devices, this.deviceType);
    }

    /* JADX INFO: compiled from: CallsAudioDeviceInfo.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final CallsAudioDeviceInfo getNONE() {
            return CallsAudioDeviceInfo.NONE;
        }
    }
}
