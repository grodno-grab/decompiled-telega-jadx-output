package ru.ok.android.externcalls.sdk.audio;

import android.content.Context;
import android.os.Build;
import java.util.List;
import kotlin.collections.ArraysKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.sdk.audio.internal.DefaultAudioDeviceSelector;
import ru.ok.android.externcalls.sdk.audio.internal.impl.CallsAudioManagerV2Impl;
import ru.ok.android.externcalls.sdk.audio.internal.impl3.CallsAudioManagerV3Impl;
import ru.ok.android.externcalls.sdk.audio.internal.stubs.LoggerStub;
import ru.ok.android.externcalls.sdk.audio.internal.stubs.VideoTrackerStub;
import ru.ok.android.externcalls.sdk.audio.internal.tracer.TracerLiteFacade;
import ru.ok.android.externcalls.sdk.audio.internal.tracer.TracerLogger;

/* JADX INFO: compiled from: CallsAudioManager.kt */
/* JADX INFO: loaded from: classes5.dex */
public interface CallsAudioManager {

    /* JADX INFO: compiled from: CallsAudioManager.kt */
    public interface DisabledAudioDeviceUsagePolicy {
        default boolean isAvailableForAutoSelect(AudioDeviceType deviceType) {
            Intrinsics.checkNotNullParameter(deviceType, "deviceType");
            return false;
        }
    }

    /* JADX INFO: compiled from: CallsAudioManager.kt */
    public interface OnAudioDeviceInfoChangeListener {
        void onAudioDeviceChanged(AudioDeviceInfoChangedEvent audioDeviceInfoChangedEvent);
    }

    /* JADX INFO: compiled from: CallsAudioManager.kt */
    public interface OnMuteListener {
    }

    void changeStateAsync(State state, Function0 function0, Function1 function1);

    List getAvailableAudioDevices();

    CallsAudioDeviceInfo getCurrentDevice();

    void setAudioDeviceTypeAsync(AudioDeviceType audioDeviceType, Function0 function0, Function1 function1);

    void setOnAudioDeviceChangeListener(OnAudioDeviceInfoChangeListener onAudioDeviceInfoChangeListener);

    void setSpeakerEnabledAsync(boolean z, boolean z2, Function0 function0, Function1 function1);

    /* JADX INFO: compiled from: CallsAudioManager.kt */
    public static final class Builder {
        private boolean awaitDeviceChangeConfirmationV3;
        private Context context;
        private DisabledAudioDeviceUsagePolicy disabledAudioDeviceUsagePolicy;
        private boolean trackProximityWhenSpeakerEnabled;
        private ProximityTracker proximityTracker = ProximityTracker.Companion.getNOOP$calls_audiomanager_release();
        private VideoTracker videoTracker = new VideoTrackerStub();
        private Logger logger = new LoggerStub();

        public final Builder setContext(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            this.context = context;
            return this;
        }

        public final Builder setProximityTracker(ProximityTracker proximityTracker) {
            if (proximityTracker == null) {
                proximityTracker = ProximityTracker.Companion.getNOOP$calls_audiomanager_release();
            }
            this.proximityTracker = proximityTracker;
            return this;
        }

        public final CallsAudioManager build() {
            Context context = this.context;
            if (context == null) {
                throw new IllegalArgumentException("Context must not be null");
            }
            DefaultAudioDeviceSelector defaultAudioDeviceSelector = new DefaultAudioDeviceSelector(this.logger);
            TracerLiteFacade tracerLiteFacade = new TracerLiteFacade(context);
            if (Build.VERSION.SDK_INT >= 31) {
                ProximityTracker proximityTracker = this.proximityTracker;
                boolean z = this.trackProximityWhenSpeakerEnabled;
                VideoTracker videoTracker = this.videoTracker;
                DisabledAudioDeviceUsagePolicy disabledAudioDeviceUsagePolicy = this.disabledAudioDeviceUsagePolicy;
                if (disabledAudioDeviceUsagePolicy == null) {
                    disabledAudioDeviceUsagePolicy = new DisabledAudioDeviceUsagePolicy() { // from class: ru.ok.android.externcalls.sdk.audio.CallsAudioManager$Builder$build$1
                    };
                }
                return new CallsAudioManagerV3Impl(context, proximityTracker, z, videoTracker, defaultAudioDeviceSelector, disabledAudioDeviceUsagePolicy, null, new TracerLogger(tracerLiteFacade, this.logger), this.awaitDeviceChangeConfirmationV3);
            }
            return new CallsAudioManagerV2Impl(context, this.proximityTracker, this.trackProximityWhenSpeakerEnabled, this.videoTracker, defaultAudioDeviceSelector, null, new TracerLogger(tracerLiteFacade, this.logger), this.awaitDeviceChangeConfirmationV3);
        }
    }

    /* JADX INFO: compiled from: CallsAudioManager.kt */
    public static final class AudioDeviceInfoChangedEvent {
        private final CallsAudioDeviceInfo newDevice;
        private final CallsAudioDeviceInfo oldDevice;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AudioDeviceInfoChangedEvent)) {
                return false;
            }
            AudioDeviceInfoChangedEvent audioDeviceInfoChangedEvent = (AudioDeviceInfoChangedEvent) obj;
            return Intrinsics.areEqual(this.oldDevice, audioDeviceInfoChangedEvent.oldDevice) && Intrinsics.areEqual(this.newDevice, audioDeviceInfoChangedEvent.newDevice);
        }

        public int hashCode() {
            return (this.oldDevice.hashCode() * 31) + this.newDevice.hashCode();
        }

        public String toString() {
            return "AudioDeviceInfoChangedEvent(oldDevice=" + this.oldDevice + ", newDevice=" + this.newDevice + ")";
        }

        public AudioDeviceInfoChangedEvent(CallsAudioDeviceInfo oldDevice, CallsAudioDeviceInfo newDevice) {
            Intrinsics.checkNotNullParameter(oldDevice, "oldDevice");
            Intrinsics.checkNotNullParameter(newDevice, "newDevice");
            this.oldDevice = oldDevice;
            this.newDevice = newDevice;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: CallsAudioManager.kt */
    public static final class AudioDeviceType {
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

        public static AudioDeviceType valueOf(String str) {
            return (AudioDeviceType) Enum.valueOf(AudioDeviceType.class, str);
        }

        public static AudioDeviceType[] values() {
            return (AudioDeviceType[]) $VALUES.clone();
        }

        private AudioDeviceType(String str, int i) {
        }

        static {
            AudioDeviceType[] audioDeviceTypeArr$values = $values();
            $VALUES = audioDeviceTypeArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(audioDeviceTypeArr$values);
        }

        public final boolean oneOf(AudioDeviceType... devices) {
            Intrinsics.checkNotNullParameter(devices, "devices");
            return ArraysKt.contains(devices, this);
        }

        public final boolean isHeadsetDevice() {
            return oneOf(WIRED_HEADSET, BLUETOOTH);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: CallsAudioManager.kt */
    public static final class State {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ State[] $VALUES;
        public static final State IDLE = new State("IDLE", 0);
        public static final State DIALING = new State("DIALING", 1);
        public static final State RINGING = new State("RINGING", 2);
        public static final State CONVERSATION = new State("CONVERSATION", 3);

        private static final /* synthetic */ State[] $values() {
            return new State[]{IDLE, DIALING, RINGING, CONVERSATION};
        }

        public static State valueOf(String str) {
            return (State) Enum.valueOf(State.class, str);
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }

        private State(String str, int i) {
        }

        static {
            State[] stateArr$values = $values();
            $VALUES = stateArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(stateArr$values);
        }
    }

    static /* synthetic */ void changeStateAsync$default(CallsAudioManager callsAudioManager, State state, Function0 function0, Function1 function1, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: changeStateAsync");
        }
        if ((i & 2) != 0) {
            function0 = null;
        }
        if ((i & 4) != 0) {
            function1 = null;
        }
        callsAudioManager.changeStateAsync(state, function0, function1);
    }

    static /* synthetic */ void setSpeakerEnabledAsync$default(CallsAudioManager callsAudioManager, boolean z, boolean z2, Function0 function0, Function1 function1, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setSpeakerEnabledAsync");
        }
        if ((i & 2) != 0) {
            z2 = false;
        }
        if ((i & 4) != 0) {
            function0 = null;
        }
        if ((i & 8) != 0) {
            function1 = null;
        }
        callsAudioManager.setSpeakerEnabledAsync(z, z2, function0, function1);
    }
}
