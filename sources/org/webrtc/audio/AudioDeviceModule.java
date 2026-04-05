package org.webrtc.audio;

import android.media.projection.MediaProjection;

/* JADX INFO: loaded from: classes5.dex */
public interface AudioDeviceModule {
    @Deprecated
    default long getNativeAudioDeviceModulePointer() {
        return 0L;
    }

    void release();

    void restartAudioRecording(boolean z);

    void setMicrophoneMute(boolean z);

    default boolean setNoiseSuppressorEnabled(boolean z) {
        return false;
    }

    void setOneAnnNoiseSuppressorEnabled(boolean z);

    default boolean setPreferredMicrophoneFieldDimension(float f) {
        return false;
    }

    void setSpeakerMute(boolean z);

    void startDeviceAudioShare(MediaProjection mediaProjection);

    void stopDeviceAudioShare();

    default long getNative(long j) {
        return getNativeAudioDeviceModulePointer();
    }
}
