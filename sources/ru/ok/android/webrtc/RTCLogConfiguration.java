package ru.ok.android.webrtc;

/* JADX INFO: loaded from: classes5.dex */
public interface RTCLogConfiguration {
    default boolean shouldHideSensitiveInformation() {
        return false;
    }

    default boolean shouldThrottleSignalingLogs() {
        return true;
    }
}
