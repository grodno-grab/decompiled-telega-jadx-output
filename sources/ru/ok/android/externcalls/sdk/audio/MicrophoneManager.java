package ru.ok.android.externcalls.sdk.audio;

import ru.ok.android.external.sdk.MicSampleListener;

/* JADX INFO: compiled from: MicrophoneManager.kt */
/* JADX INFO: loaded from: classes5.dex */
public interface MicrophoneManager {
    boolean isMicEnabled();

    void registerAudioSampleCallback(long j, MicSampleListener micSampleListener);

    void removeAudioSampleCallback(MicSampleListener micSampleListener);

    void setMicEnabled(boolean z);
}
