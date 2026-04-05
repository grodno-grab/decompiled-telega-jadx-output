package ru.ok.android.externcalls.sdk.audio.internal;

import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.sdk.audio.AudioDeviceSelector;
import ru.ok.android.externcalls.sdk.audio.CallsAudioManager;
import ru.ok.android.externcalls.sdk.audio.Logger;
import ru.ok.android.externcalls.sdk.audio.ProximityTracker;
import ru.ok.android.externcalls.sdk.audio.VideoTracker;

/* JADX INFO: compiled from: DefaultAudioDeviceSelector.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class DefaultAudioDeviceSelector implements AudioDeviceSelector {
    private static final Companion Companion = new Companion(null);
    private final Logger logger;

    public DefaultAudioDeviceSelector(Logger logger) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.logger = logger;
    }

    /* JADX INFO: compiled from: DefaultAudioDeviceSelector.kt */
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    @Override // ru.ok.android.externcalls.sdk.audio.AudioDeviceSelector
    public CallsAudioManager.AudioDeviceType selectPreferableDevice(CallsAudioManager.State state, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, Set availableAudioDevices, CallsAudioManager.AudioDeviceType currentDevice, VideoTracker videoTracker, ProximityTracker proximityTracker) {
        CallsAudioManager.AudioDeviceType audioDeviceType;
        CallsAudioManager.AudioDeviceType audioDeviceType2;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(availableAudioDevices, "availableAudioDevices");
        Intrinsics.checkNotNullParameter(currentDevice, "currentDevice");
        Intrinsics.checkNotNullParameter(videoTracker, "videoTracker");
        Intrinsics.checkNotNullParameter(proximityTracker, "proximityTracker");
        boolean z7 = z && availableAudioDevices.contains(CallsAudioManager.AudioDeviceType.BLUETOOTH);
        boolean z8 = (z2 && currentDevice == CallsAudioManager.AudioDeviceType.SPEAKER_PHONE) || videoTracker.preferSpeakerOverEarpiece();
        this.logger.v("DefaultAudioDeviceSelector", "selecting the best device: bt: " + z + ", respectSpeaker: " + z2 + ", bt available: " + z7 + ", speaker: " + z8);
        if (z3) {
            audioDeviceType = CallsAudioManager.AudioDeviceType.WIRED_HEADSET;
        } else if (z7 && (currentDevice == (audioDeviceType2 = CallsAudioManager.AudioDeviceType.BLUETOOTH) || !z6)) {
            audioDeviceType = audioDeviceType2;
        } else if ((z5 || !proximityTracker.getCanUseSpeaker() || !z8) && z4) {
            if (state == CallsAudioManager.State.RINGING) {
                this.logger.v("DefaultAudioDeviceSelector", "select speaker phone because of RINGING state");
                audioDeviceType = CallsAudioManager.AudioDeviceType.SPEAKER_PHONE;
            } else {
                audioDeviceType = CallsAudioManager.AudioDeviceType.EARPIECE;
            }
        } else {
            audioDeviceType = CallsAudioManager.AudioDeviceType.SPEAKER_PHONE;
        }
        this.logger.v("DefaultAudioDeviceSelector", "prefer " + audioDeviceType);
        return audioDeviceType;
    }
}
