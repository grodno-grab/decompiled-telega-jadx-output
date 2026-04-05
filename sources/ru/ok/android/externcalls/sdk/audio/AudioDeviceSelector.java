package ru.ok.android.externcalls.sdk.audio;

import java.util.Set;
import ru.ok.android.externcalls.sdk.audio.CallsAudioManager;

/* JADX INFO: compiled from: AudioDeviceSelector.kt */
/* JADX INFO: loaded from: classes5.dex */
public interface AudioDeviceSelector {
    CallsAudioManager.AudioDeviceType selectPreferableDevice(CallsAudioManager.State state, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, Set set, CallsAudioManager.AudioDeviceType audioDeviceType, VideoTracker videoTracker, ProximityTracker proximityTracker);
}
