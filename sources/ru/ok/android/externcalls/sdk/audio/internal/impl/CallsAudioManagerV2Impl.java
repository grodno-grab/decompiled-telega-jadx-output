package ru.ok.android.externcalls.sdk.audio.internal.impl;

import android.content.Context;
import android.media.AudioManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import androidx.appcompat.app.WindowDecorActionBar$$ExternalSyntheticThrowCCEIfNotNull0;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.sdk.audio.AudioDeviceSelector;
import ru.ok.android.externcalls.sdk.audio.CallsAudioDeviceInfo;
import ru.ok.android.externcalls.sdk.audio.CallsAudioManager;
import ru.ok.android.externcalls.sdk.audio.Logger;
import ru.ok.android.externcalls.sdk.audio.ProximityTracker;
import ru.ok.android.externcalls.sdk.audio.VideoTracker;
import ru.ok.android.externcalls.sdk.audio.internal.AudioFocusRequestHelper;
import ru.ok.android.externcalls.sdk.audio.internal.DeviceSwitchHelper;
import ru.ok.android.externcalls.sdk.audio.internal.impl.CallsBluethoothDeviceScanner;

/* JADX INFO: compiled from: CallsAudioManagerV2Impl.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class CallsAudioManagerV2Impl implements CallsAudioManager, CallsBluethoothDeviceScanner.Listener {
    public static final Companion Companion = new Companion(null);
    private static final CallsAudioDeviceInfo NO_DEVICE = new CallsAudioDeviceInfo(CallsAudioManager.AudioDeviceType.NONE, "");
    private final AudioDeviceSelector audioDeviceSelector;
    private final Set audioDevices;
    private final AudioFocusRequestHelper audioFocusRequestHelper;
    private final AudioManager audioManager;
    private final boolean awaitDeviceChangeConfirmation;
    private final HandlerThread backgroundHandlerThread;
    private final CallsBluethoothDeviceScanner bluetoothDeviceScanner;
    private final CallsBluetoothManager bluetoothManager;
    private final Context context;
    private volatile CallsAudioDeviceInfo currentDevice;
    private final DeviceSwitchHelper deviceSwitchHelper;
    private boolean disabledBluetoothOnce;
    private boolean disabledSpeakerOnce;
    private final boolean hasEarpiece;
    private volatile boolean isDestroyed;
    private final Logger logger;
    private final Handler mainHandler;
    private volatile CallsAudioManager.OnAudioDeviceInfoChangeListener onAudioDeviceChangeListener;
    private final CopyOnWriteArrayList onAudioDeviceListChangeListeners;
    private final ProximityTracker proximityTracker;
    private CallsAudioDeviceInfo reportedAudioDevice;
    private int savedAudioMode;
    private boolean savedIsMicrophoneMute;
    private boolean savedIsSpeakerPhoneOn;
    private boolean savedPreviousState;
    private CallsAudioManager.AudioDeviceType selectedDevice;
    private CallsAudioManager.State state;
    private final boolean trackProximityWhenSpeakerEnabled;
    private final VideoTracker videoTracker;
    private final CallsWiredHeadsetManager wiredHeadsetManager;
    private final Handler workerThreadHandler;

    /* JADX INFO: compiled from: CallsAudioManagerV2Impl.kt */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[CallsAudioManager.State.values().length];
            try {
                iArr[CallsAudioManager.State.IDLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CallsAudioManager.State.RINGING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CallsAudioManager.State.DIALING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[CallsAudioManager.State.CONVERSATION.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[CallsAudioManager.AudioDeviceType.values().length];
            try {
                iArr2[CallsAudioManager.AudioDeviceType.BLUETOOTH.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[CallsAudioManager.AudioDeviceType.WIRED_HEADSET.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[CallsAudioManager.AudioDeviceType.EARPIECE.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[CallsAudioManager.AudioDeviceType.SPEAKER_PHONE.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    private final void mute(boolean z) {
    }

    public CallsAudioManagerV2Impl(Context context, ProximityTracker proximityTracker, boolean z, VideoTracker videoTracker, AudioDeviceSelector audioDeviceSelector, CallsAudioManager.OnMuteListener onMuteListener, Logger logger, boolean z2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(proximityTracker, "proximityTracker");
        Intrinsics.checkNotNullParameter(videoTracker, "videoTracker");
        Intrinsics.checkNotNullParameter(audioDeviceSelector, "audioDeviceSelector");
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.context = context;
        this.proximityTracker = proximityTracker;
        this.trackProximityWhenSpeakerEnabled = z;
        this.videoTracker = videoTracker;
        this.audioDeviceSelector = audioDeviceSelector;
        this.logger = logger;
        this.awaitDeviceChangeConfirmation = z2;
        HandlerThread handlerThread = new HandlerThread("CallsAudioManagerThread");
        this.backgroundHandlerThread = handlerThread;
        this.state = CallsAudioManager.State.IDLE;
        this.audioDevices = new LinkedHashSet();
        CallsAudioDeviceInfo callsAudioDeviceInfo = NO_DEVICE;
        this.reportedAudioDevice = callsAudioDeviceInfo;
        this.selectedDevice = CallsAudioManager.AudioDeviceType.NONE;
        this.onAudioDeviceListChangeListeners = new CopyOnWriteArrayList();
        this.currentDevice = callsAudioDeviceInfo;
        this.deviceSwitchHelper = new DeviceSwitchHelper(z2, logger, "CallsAudioManagerV2", new CallsAudioManagerV2Impl$deviceSwitchHelper$1(this));
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        this.workerThreadHandler = handler;
        Handler handler2 = new Handler(Looper.getMainLooper()) { // from class: ru.ok.android.externcalls.sdk.audio.internal.impl.CallsAudioManagerV2Impl.1
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                if (msg.what == 311) {
                    Object obj = msg.obj;
                    CallsAudioDeviceInfo callsAudioDeviceInfo2 = obj instanceof CallsAudioDeviceInfo ? (CallsAudioDeviceInfo) obj : null;
                    if (callsAudioDeviceInfo2 != null) {
                        CallsAudioManagerV2Impl.this.reportAudioDeviceOnMainThreadImpl(callsAudioDeviceInfo2);
                    }
                }
            }
        };
        this.mainHandler = handler2;
        this.bluetoothManager = new CallsBluetoothManager(context, this, logger);
        this.wiredHeadsetManager = new CallsWiredHeadsetManager(context, this, logger);
        Object systemService = context.getSystemService("audio");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        AudioManager audioManager = (AudioManager) systemService;
        this.audioManager = audioManager;
        CallsBluethoothDeviceScanner callsBluethoothDeviceScanner = new CallsBluethoothDeviceScanner(handler, this);
        callsBluethoothDeviceScanner.start(audioManager);
        this.bluetoothDeviceScanner = callsBluethoothDeviceScanner;
        this.hasEarpiece = context.getPackageManager().hasSystemFeature("android.hardware.telephony");
        this.audioFocusRequestHelper = new AudioFocusRequestHelper(audioManager, onMuteListener, handler2, handler, new Function0() { // from class: ru.ok.android.externcalls.sdk.audio.internal.impl.CallsAudioManagerV2Impl.3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                return Boolean.valueOf(CallsAudioManagerV2Impl.this.isDestroyed);
            }
        }, logger, null, null, 192, null);
        logger.v("CallsAudioManagerV2", "CAM is created");
    }

    private final boolean getHasBluetoothHeadset() {
        return this.bluetoothManager.getHasBluetoothHeadset();
    }

    private final boolean getHasWiredHeadset() {
        return this.wiredHeadsetManager.isWiredHeadsetPlugged();
    }

    public final Handler getWorkerThreadHandler$calls_audiomanager_release() {
        return this.workerThreadHandler;
    }

    @Override // ru.ok.android.externcalls.sdk.audio.CallsAudioManager
    public CallsAudioDeviceInfo getCurrentDevice() {
        return this.currentDevice;
    }

    @Override // ru.ok.android.externcalls.sdk.audio.CallsAudioManager
    public List getAvailableAudioDevices() {
        return CollectionsKt.toList(this.audioDevices);
    }

    @Override // ru.ok.android.externcalls.sdk.audio.CallsAudioManager
    public void changeStateAsync(final CallsAudioManager.State state, Function0 function0, Function1 function1) {
        Intrinsics.checkNotNullParameter(state, "state");
        doOnOwnThread$calls_audiomanager_release("changeState", function0, function1, new Function0() { // from class: ru.ok.android.externcalls.sdk.audio.internal.impl.CallsAudioManagerV2Impl.changeStateAsync.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m18453invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m18453invoke() {
                CallsAudioManagerV2Impl.this.changeState(state);
            }
        });
    }

    @Override // ru.ok.android.externcalls.sdk.audio.CallsAudioManager
    public void setOnAudioDeviceChangeListener(final CallsAudioManager.OnAudioDeviceInfoChangeListener onAudioDeviceInfoChangeListener) {
        doOnOwnThread$calls_audiomanager_release$default(this, "setOnAudioDeviceChangeListener", null, null, new Function0() { // from class: ru.ok.android.externcalls.sdk.audio.internal.impl.CallsAudioManagerV2Impl.setOnAudioDeviceChangeListener.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m18455invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m18455invoke() {
                CallsAudioManagerV2Impl.this.setOnAudioDeviceChangeListenerImpl(onAudioDeviceInfoChangeListener);
            }
        }, 6, null);
    }

    @Override // ru.ok.android.externcalls.sdk.audio.CallsAudioManager
    public void setAudioDeviceTypeAsync(final CallsAudioManager.AudioDeviceType audioDevice, Function0 function0, Function1 function1) {
        Intrinsics.checkNotNullParameter(audioDevice, "audioDevice");
        doOnOwnThreadWithDelay$calls_audiomanager_release("setAudioDevice", function0, function1, getAudioDeviceSwitchDelay(), new Function0() { // from class: ru.ok.android.externcalls.sdk.audio.internal.impl.CallsAudioManagerV2Impl.setAudioDeviceTypeAsync.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m18454invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m18454invoke() {
                CallsAudioManagerV2Impl.this.setAudioDevice(audioDevice);
            }
        });
    }

    @Override // ru.ok.android.externcalls.sdk.audio.CallsAudioManager
    public void setSpeakerEnabledAsync(final boolean z, final boolean z2, Function0 function0, Function1 function1) {
        doOnOwnThreadWithDelay$calls_audiomanager_release("setSpeakerEnabled", function0, function1, getAudioDeviceSwitchDelay(), new Function0() { // from class: ru.ok.android.externcalls.sdk.audio.internal.impl.CallsAudioManagerV2Impl.setSpeakerEnabledAsync.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m18456invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m18456invoke() {
                CallsAudioManagerV2Impl.this.setSpeakerEnabled$calls_audiomanager_release(z, z2);
            }
        });
    }

    public static /* synthetic */ void selectPreferredAudioDevice$calls_audiomanager_release$default(CallsAudioManagerV2Impl callsAudioManagerV2Impl, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        callsAudioManagerV2Impl.selectPreferredAudioDevice$calls_audiomanager_release(z);
    }

    public final void selectPreferredAudioDevice$calls_audiomanager_release(boolean z) {
        selectAudioDevice(getPreferredAudioDevice(z, true), "set preferred device");
    }

    @Override // ru.ok.android.externcalls.sdk.audio.internal.impl.CallsBluethoothDeviceScanner.Listener
    public boolean onDeviceAvailable(CallsBluethoothDeviceScanner.BluetoothDeviceIntent device) {
        Intrinsics.checkNotNullParameter(device, "device");
        this.logger.d("CallsAudioManagerV2", "Bluetooth device added: " + device);
        updateAvailableAudioDevices();
        return true;
    }

    @Override // ru.ok.android.externcalls.sdk.audio.internal.impl.CallsBluethoothDeviceScanner.Listener
    public boolean onDeviceUnavailable(CallsBluethoothDeviceScanner.BluetoothDeviceIntent device) {
        Intrinsics.checkNotNullParameter(device, "device");
        this.logger.d("CallsAudioManagerV2", "Bluetooth device removed: " + device);
        updateAvailableAudioDevices();
        return true;
    }

    public final void setSpeakerEnabled$calls_audiomanager_release(boolean z, boolean z2) {
        this.logger.v("CallsAudioManagerV2", "requested speaker " + z + " (" + z2 + ")");
        if (this.isDestroyed) {
            return;
        }
        if (z && (z2 || !this.disabledSpeakerOnce)) {
            CallsAudioDeviceInfo currentDevice = getCurrentDevice();
            CallsAudioManager.AudioDeviceType audioDeviceType = CallsAudioManager.AudioDeviceType.EARPIECE;
            CallsAudioManager.AudioDeviceType audioDeviceType2 = CallsAudioManager.AudioDeviceType.SPEAKER_PHONE;
            if (currentDevice.oneOf$calls_audiomanager_release(audioDeviceType, audioDeviceType2) && this.proximityTracker.getCanUseSpeaker()) {
                selectAudioDevice(audioDeviceType2, "speaker enabled");
                return;
            }
        }
        selectAudioDevice(getPreferredAudioDevice(true, false), "speaker disabled");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setAudioDevice(CallsAudioManager.AudioDeviceType audioDeviceType) {
        CallsAudioManager.AudioDeviceType deviceType;
        this.logger.v("CallsAudioManagerV2", "requested " + audioDeviceType);
        if (this.isDestroyed || audioDeviceType == (deviceType = getCurrentDevice().getDeviceType())) {
            return;
        }
        CallsAudioManager.State state = this.state;
        if (state == CallsAudioManager.State.RINGING) {
            this.logger.d("CallsAudioManagerV2", "Avoid audio device update in state " + state);
            return;
        }
        boolean z = this.disabledBluetoothOnce;
        CallsAudioManager.AudioDeviceType audioDeviceType2 = CallsAudioManager.AudioDeviceType.BLUETOOTH;
        this.disabledBluetoothOnce = z | (deviceType == audioDeviceType2);
        boolean z2 = this.disabledSpeakerOnce;
        CallsAudioManager.AudioDeviceType audioDeviceType3 = CallsAudioManager.AudioDeviceType.SPEAKER_PHONE;
        this.disabledSpeakerOnce = z2 | (deviceType == audioDeviceType3);
        CallsAudioManager.AudioDeviceType audioDeviceType4 = CallsAudioManager.AudioDeviceType.NONE;
        if (deviceType == audioDeviceType4) {
            mute(false);
        }
        if (audioDeviceType.oneOf(audioDeviceType3, CallsAudioManager.AudioDeviceType.WIRED_HEADSET, CallsAudioManager.AudioDeviceType.EARPIECE, audioDeviceType2)) {
            selectAudioDevice(audioDeviceType, "user request");
        }
        if (audioDeviceType == audioDeviceType4) {
            mute(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void changeState(CallsAudioManager.State state) {
        if (this.isDestroyed) {
            return;
        }
        this.logger.v("CallsAudioManagerV2", "requested " + state);
        onCallStateChangedInternal(state);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setOnAudioDeviceChangeListenerImpl(CallsAudioManager.OnAudioDeviceInfoChangeListener onAudioDeviceInfoChangeListener) {
        if (this.isDestroyed) {
            return;
        }
        this.onAudioDeviceChangeListener = onAudioDeviceInfoChangeListener;
        if (onAudioDeviceInfoChangeListener == null) {
            return;
        }
        this.reportedAudioDevice = NO_DEVICE;
        reportAudioDeviceOnMainThread(getCurrentDevice());
    }

    private final void onCallStateChangedInternal(CallsAudioManager.State state) {
        if (this.isDestroyed) {
            return;
        }
        boolean z = this.state == CallsAudioManager.State.RINGING && state == CallsAudioManager.State.CONVERSATION;
        this.state = state;
        int i = WhenMappings.$EnumSwitchMapping$0[state.ordinal()];
        if (i == 1) {
            release();
            return;
        }
        if (i == 2 || i == 3 || i == 4) {
            if (this.audioManager.getMode() != 3) {
                savePreviousState();
                requestAudioFocus();
                startTrackingAudioDevices();
                autoSelectAudioDevice$default(this, false, 1, null);
                setAudioManagerModeSafe(3);
            }
            if (z) {
                autoSelectAudioDevice(true);
            }
        }
    }

    static /* synthetic */ void autoSelectAudioDevice$default(CallsAudioManagerV2Impl callsAudioManagerV2Impl, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        callsAudioManagerV2Impl.autoSelectAudioDevice(z);
    }

    private final void autoSelectAudioDevice(boolean z) {
        selectAudioDevice(getPreferredAudioDevice(true, !z), "auto select (stop ringing=" + z);
    }

    private final void requestAudioFocus() {
        this.audioFocusRequestHelper.requestFocus();
    }

    private final void releaseAudioFocus() {
        this.audioFocusRequestHelper.releaseFocus();
    }

    private final void release() {
        if (this.isDestroyed) {
            return;
        }
        this.logger.v("CallsAudioManagerV2", "release CAM");
        this.isDestroyed = true;
        this.proximityTracker.stopTrackingProximity();
        this.wiredHeadsetManager.stop();
        this.bluetoothManager.stop();
        this.bluetoothDeviceScanner.stop();
        clearDeviceSelection();
        restorePreviousAudioState();
        releaseAudioFocus();
        this.backgroundHandlerThread.quitSafely();
        this.onAudioDeviceChangeListener = null;
        this.onAudioDeviceListChangeListeners.clear();
    }

    private final void setAudioManagerModeSafe(int i) {
        try {
            this.audioManager.setMode(i);
        } catch (Throwable th) {
            this.logger.reportError("CallsAudioManagerV2", "Can't set audio manager mode", th);
        }
    }

    private final void clearDeviceSelection() {
        this.logger.v("CallsAudioManagerV2", "clearing device");
        this.currentDevice = NO_DEVICE;
        this.selectedDevice = CallsAudioManager.AudioDeviceType.NONE;
        reportNewDeviceList(SetsKt.emptySet());
    }

    private final void startTrackingAudioDevices() {
        this.logger.v("CallsAudioManagerV2", "start tracking devices");
        clearDeviceSelection();
        this.wiredHeadsetManager.start();
        this.bluetoothManager.start();
        updateAudioDeviceState(false);
    }

    private final void savePreviousState() {
        if (this.savedPreviousState) {
            return;
        }
        this.logger.v("CallsAudioManagerV2", "saving state");
        try {
            AudioManager audioManager = this.audioManager;
            this.savedAudioMode = audioManager.getMode();
            this.savedIsSpeakerPhoneOn = audioManager.isSpeakerphoneOn();
            this.savedIsMicrophoneMute = audioManager.isMicrophoneMute();
            this.savedPreviousState = true;
        } catch (Exception e) {
            this.logger.reportError("CallsAudioManagerV2", "savePreviousState: failed", e);
        }
    }

    private final void restorePreviousAudioState() {
        if (this.savedPreviousState) {
            this.logger.v("CallsAudioManagerV2", "restoring state");
            this.savedPreviousState = false;
            try {
                AudioManager audioManager = this.audioManager;
                audioManager.setMode(this.savedAudioMode);
                audioManager.setSpeakerphoneOn(this.savedIsSpeakerPhoneOn);
                audioManager.setMicrophoneMute(this.savedIsMicrophoneMute);
            } catch (Exception e) {
                this.logger.reportError("CallsAudioManagerV2", "restorePreviousAudioState: failed", e);
            }
        }
    }

    private final void updateProximityTrackingState(boolean z) {
        boolean z2 = getCurrentDevice().getDeviceType() == CallsAudioManager.AudioDeviceType.BLUETOOTH || getHasWiredHeadset() || (z && !this.trackProximityWhenSpeakerEnabled);
        this.logger.v("CallsAudioManagerV2", "proximity disabled? " + z2 + ", speaker? " + z);
        if (z2) {
            this.proximityTracker.stopTrackingProximity();
        } else {
            this.proximityTracker.startTrackingProximity();
        }
    }

    private final void selectAudioDevice(CallsAudioManager.AudioDeviceType audioDeviceType, String str) {
        this.logger.d("CallsAudioManagerV2", "device " + audioDeviceType + " requested by " + str);
        this.deviceSwitchHelper.onDeviceSwitchRequested(audioDeviceType);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void selectAudioDeviceImpl(CallsAudioManager.AudioDeviceType audioDeviceType) {
        Object next;
        if (audioDeviceType == CallsAudioManager.AudioDeviceType.BLUETOOTH_INTENT) {
            this.logger.e("CallsAudioManagerV2", "device " + audioDeviceType + " can never be selected. use it as trigger for permission request");
            return;
        }
        this.logger.v("CallsAudioManagerV2", "selecting " + audioDeviceType);
        Iterator it = this.audioDevices.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((CallsAudioDeviceInfo) next).getDeviceType() == audioDeviceType) {
                    break;
                }
            }
        }
        if (next == null) {
            this.logger.e("CallsAudioManagerV2", "can't select " + audioDeviceType + " from available " + this.audioDevices);
        }
        this.selectedDevice = audioDeviceType;
        updateAudioDeviceState(true);
    }

    public final void updateAudioDeviceState$calls_audiomanager_release() {
        updateAudioDeviceState(false);
    }

    private final void updateAudioDeviceState(boolean z) {
        CallsAudioManager.AudioDeviceType audioDeviceType;
        this.logger.v("CallsAudioManagerV2", "Updating device, prefer selection is " + z + "...");
        try {
            boolean hasBluetoothHeadset = this.bluetoothManager.getHasBluetoothHeadset();
            CallsAudioManager.AudioDeviceType deviceType = getCurrentDevice().getDeviceType();
            CallsAudioManager.AudioDeviceType audioDeviceType2 = CallsAudioManager.AudioDeviceType.BLUETOOTH;
            if (deviceType == audioDeviceType2 && !hasBluetoothHeadset) {
                this.logger.v("CallsAudioManagerV2", "BT is down, reselect");
                this.selectedDevice = getPreferredAudioDevice(false, false);
            }
            if (hasBluetoothHeadset && !z && (audioDeviceType = this.selectedDevice) != audioDeviceType2 && audioDeviceType != CallsAudioManager.AudioDeviceType.WIRED_HEADSET && !this.disabledBluetoothOnce) {
                this.logger.v("CallsAudioManagerV2", "suddenly, BT. " + audioDeviceType + " -> " + audioDeviceType2);
                this.selectedDevice = audioDeviceType2;
            }
            updateAvailableAudioDevices();
            this.logger.v("CallsAudioManagerV2", "current selected device is " + this.selectedDevice);
            CallsAudioManager.AudioDeviceType audioDeviceType3 = this.selectedDevice;
            if (audioDeviceType3 == audioDeviceType2) {
                if (!this.bluetoothManager.isBluetoothOn() && !this.bluetoothManager.startScoAudio()) {
                    CallsAudioManager.AudioDeviceType preferredAudioDevice = getPreferredAudioDevice(false, true);
                    this.selectedDevice = preferredAudioDevice;
                    this.logger.e("CallsAudioManagerV2", "failed to start bluetooth, so selected other preferred device: " + preferredAudioDevice);
                }
            } else if (audioDeviceType3 != CallsAudioManager.AudioDeviceType.NONE) {
                this.bluetoothManager.stopScoAudio();
            }
            applySelectedDevice();
        } catch (Throwable th) {
            applySelectedDevice();
            throw th;
        }
    }

    private final void applySelectedDevice() {
        CallsAudioDeviceInfo deviceInfo = getDeviceInfo(this.selectedDevice);
        reportAudioDeviceOnMainThread(deviceInfo);
        if (!Intrinsics.areEqual(getCurrentDevice(), deviceInfo)) {
            setAudioDeviceInternal(deviceInfo);
        }
        doOnOwnThread$calls_audiomanager_release$default(this, "finalize device switch", null, null, new Function0() { // from class: ru.ok.android.externcalls.sdk.audio.internal.impl.CallsAudioManagerV2Impl.applySelectedDevice.1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m18452invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m18452invoke() {
                CallsAudioManagerV2Impl.this.deviceSwitchHelper.onDeviceSwitched();
            }
        }, 6, null);
    }

    private final void reportAudioDeviceOnMainThread(CallsAudioDeviceInfo callsAudioDeviceInfo) {
        this.mainHandler.removeMessages(311);
        Handler handler = this.mainHandler;
        handler.sendMessage(handler.obtainMessage(311, callsAudioDeviceInfo));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void reportAudioDeviceOnMainThreadImpl(CallsAudioDeviceInfo callsAudioDeviceInfo) {
        CallsAudioManager.OnAudioDeviceInfoChangeListener onAudioDeviceInfoChangeListener = this.onAudioDeviceChangeListener;
        if (Intrinsics.areEqual(this.reportedAudioDevice, callsAudioDeviceInfo) || onAudioDeviceInfoChangeListener == null) {
            return;
        }
        this.logger.v("CallsAudioManagerV2", "reporting device change " + this.reportedAudioDevice + " -> " + callsAudioDeviceInfo);
        onAudioDeviceInfoChangeListener.onAudioDeviceChanged(new CallsAudioManager.AudioDeviceInfoChangedEvent(this.reportedAudioDevice, callsAudioDeviceInfo));
        this.reportedAudioDevice = callsAudioDeviceInfo;
    }

    private final void reportNewDeviceList(Set set) {
        if (Intrinsics.areEqual(set, this.audioDevices)) {
            return;
        }
        this.audioDevices.clear();
        this.audioDevices.addAll(set);
        Iterator it = this.onAudioDeviceListChangeListeners.iterator();
        if (it.hasNext()) {
            WindowDecorActionBar$$ExternalSyntheticThrowCCEIfNotNull0.m(it.next());
            throw null;
        }
    }

    private final CallsAudioManager.AudioDeviceType getPreferredAudioDevice(boolean z, boolean z2) {
        AudioDeviceSelector audioDeviceSelector = this.audioDeviceSelector;
        CallsAudioManager.State state = this.state;
        boolean hasWiredHeadset = getHasWiredHeadset();
        boolean z3 = this.hasEarpiece;
        boolean z4 = this.disabledSpeakerOnce;
        boolean z5 = this.disabledBluetoothOnce;
        Set set = this.audioDevices;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(set, 10));
        Iterator it = set.iterator();
        while (it.hasNext()) {
            arrayList.add(((CallsAudioDeviceInfo) it.next()).getDeviceType());
        }
        return audioDeviceSelector.selectPreferableDevice(state, z, z2, hasWiredHeadset, z3, z4, z5, CollectionsKt.toSet(arrayList), getCurrentDevice().getDeviceType(), this.videoTracker, this.proximityTracker);
    }

    private final void updateAvailableAudioDevices() {
        this.logger.v("CallsAudioManagerV2", "updating available devices");
        EnumSet enumSetNoneOf = EnumSet.noneOf(CallsAudioManager.AudioDeviceType.class);
        Intrinsics.checkNotNullExpressionValue(enumSetNoneOf, "noneOf(...)");
        if (getHasBluetoothHeadset()) {
            enumSetNoneOf.add(CallsAudioManager.AudioDeviceType.BLUETOOTH);
        }
        if (getHasWiredHeadset()) {
            enumSetNoneOf.add(CallsAudioManager.AudioDeviceType.WIRED_HEADSET);
        } else if (this.hasEarpiece) {
            enumSetNoneOf.add(CallsAudioManager.AudioDeviceType.EARPIECE);
        }
        enumSetNoneOf.add(CallsAudioManager.AudioDeviceType.SPEAKER_PHONE);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(enumSetNoneOf, 10));
        Iterator it = enumSetNoneOf.iterator();
        while (it.hasNext()) {
            arrayList.add(getDeviceInfo((CallsAudioManager.AudioDeviceType) it.next()));
        }
        reportNewDeviceList(CollectionsKt.toSet(arrayList));
        this.logger.v("CallsAudioManagerV2", "updated devices: " + enumSetNoneOf);
    }

    private final CallsAudioDeviceInfo getDeviceInfo(CallsAudioManager.AudioDeviceType audioDeviceType) {
        return new CallsAudioDeviceInfo(audioDeviceType, getAudioDeviceReadableName(audioDeviceType));
    }

    private final void setAudioDeviceInternal(CallsAudioDeviceInfo callsAudioDeviceInfo) {
        this.logger.v("CallsAudioManagerV2", "Setting " + callsAudioDeviceInfo);
        if (this.isDestroyed) {
            return;
        }
        this.currentDevice = callsAudioDeviceInfo;
        boolean z = callsAudioDeviceInfo.getDeviceType() == CallsAudioManager.AudioDeviceType.SPEAKER_PHONE;
        AudioManager audioManager = this.audioManager;
        if (audioManager.isSpeakerphoneOn() != z) {
            audioManager.setSpeakerphoneOn(z);
        }
        updateProximityTrackingState(z);
    }

    private final String getAudioDeviceReadableName(CallsAudioManager.AudioDeviceType audioDeviceType) {
        int i = WhenMappings.$EnumSwitchMapping$1[audioDeviceType.ordinal()];
        if (i == 1) {
            return this.bluetoothManager.getConnectedDeviceName();
        }
        if (i == 2) {
            return this.wiredHeadsetManager.getConnectedDeviceName();
        }
        if (i == 3) {
            return "earpiece";
        }
        if (i == 4) {
            return "speakerphone";
        }
        return "";
    }

    private final long getAudioDeviceSwitchDelay() {
        return this.awaitDeviceChangeConfirmation ? 100L : 0L;
    }

    public static /* synthetic */ void doOnOwnThread$calls_audiomanager_release$default(CallsAudioManagerV2Impl callsAudioManagerV2Impl, String str, Function0 function0, Function1 function1, Function0 function02, int i, Object obj) {
        if ((i & 2) != 0) {
            function0 = null;
        }
        if ((i & 4) != 0) {
            function1 = null;
        }
        callsAudioManagerV2Impl.doOnOwnThread$calls_audiomanager_release(str, function0, function1, function02);
    }

    public final void doOnOwnThread$calls_audiomanager_release(final String action, final Function0 function0, final Function1 function1, final Function0 block) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(block, "block");
        if (this.isDestroyed) {
            return;
        }
        this.workerThreadHandler.post(new Runnable() { // from class: ru.ok.android.externcalls.sdk.audio.internal.impl.CallsAudioManagerV2Impl$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                CallsAudioManagerV2Impl.doOnOwnThread$lambda$8(this.f$0, block, function0, action, function1);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void doOnOwnThread$lambda$8(CallsAudioManagerV2Impl this$0, Function0 block, Function0 function0, String action, Function1 function1) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(block, "$block");
        Intrinsics.checkNotNullParameter(action, "$action");
        if (this$0.isDestroyed) {
            return;
        }
        try {
            block.invoke();
            if (function0 != null) {
                function0.invoke();
            }
        } catch (Throwable th) {
            this$0.logger.e("CallsAudioManagerV2", "Error executing an action " + action, th);
            if (function1 != null) {
                function1.invoke(th);
            }
        }
    }

    public final void doOnOwnThreadWithDelay$calls_audiomanager_release(final String action, final Function0 function0, final Function1 function1, long j, final Function0 block) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(block, "block");
        if (this.isDestroyed) {
            return;
        }
        this.workerThreadHandler.postDelayed(new Runnable() { // from class: ru.ok.android.externcalls.sdk.audio.internal.impl.CallsAudioManagerV2Impl$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                CallsAudioManagerV2Impl.doOnOwnThreadWithDelay$lambda$9(this.f$0, block, function0, action, function1);
            }
        }, j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void doOnOwnThreadWithDelay$lambda$9(CallsAudioManagerV2Impl this$0, Function0 block, Function0 function0, String action, Function1 function1) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(block, "$block");
        Intrinsics.checkNotNullParameter(action, "$action");
        if (this$0.isDestroyed) {
            return;
        }
        try {
            block.invoke();
            if (function0 != null) {
                function0.invoke();
            }
        } catch (Throwable th) {
            this$0.logger.e("CallsAudioManagerV2", "Error executing an action " + action, th);
            if (function1 != null) {
                function1.invoke(th);
            }
        }
    }

    /* JADX INFO: compiled from: CallsAudioManagerV2Impl.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
