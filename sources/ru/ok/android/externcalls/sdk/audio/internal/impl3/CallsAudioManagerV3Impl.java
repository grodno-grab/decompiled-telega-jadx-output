package ru.ok.android.externcalls.sdk.audio.internal.impl3;

import android.content.Context;
import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.media.AudioManager$OnCommunicationDeviceChangedListener;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import androidx.appcompat.app.WindowDecorActionBar$$ExternalSyntheticThrowCCEIfNotNull0;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.sdk.audio.AudioDeviceSelector;
import ru.ok.android.externcalls.sdk.audio.CallsAudioDeviceInfo;
import ru.ok.android.externcalls.sdk.audio.CallsAudioManager;
import ru.ok.android.externcalls.sdk.audio.Logger;
import ru.ok.android.externcalls.sdk.audio.ProximityTracker;
import ru.ok.android.externcalls.sdk.audio.VideoTracker;
import ru.ok.android.externcalls.sdk.audio.internal.AudioFocusRequestHelper;
import ru.ok.android.externcalls.sdk.audio.internal.DeviceSwitchHelper;

/* JADX INFO: compiled from: CallsAudioManagerV3Impl.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class CallsAudioManagerV3Impl extends AudioDeviceCallback implements CallsAudioManager, AudioManager$OnCommunicationDeviceChangedListener {
    private static final Companion Companion = new Companion(null);
    private static final CallsAudioDeviceInfo NO_DEVICE = new CallsAudioDeviceInfo(CallsAudioManager.AudioDeviceType.NONE, "");
    private final Map audioDeviceByCallsDevice;
    private final AudioDeviceSelector audioDeviceSelector;
    private int audioDeviceSyncCount;
    private final AudioFocusRequestHelper audioFocusRequestHelper;
    private final AudioManager audioManager;
    private final boolean awaitDeviceChangeConfirmation;
    private final HandlerThread backgroundHandlerThread;
    private final List callsAudioDevices;
    private final DeviceSwitchHelper deviceSwitchHelper;
    private final CallsAudioManager.DisabledAudioDeviceUsagePolicy disabledAudioDeviceUsagePolicy;
    private boolean disabledBluetoothOnce;
    private boolean disabledSpeakerOnce;
    private boolean isDestroyed;
    private boolean isInCall;
    private boolean isStarted;
    private CallsAudioManager.AudioDeviceType lastKnownAudioDeviceType;
    private final Logger logger;
    private final Handler mainHandler;
    private volatile CallsAudioManager.OnAudioDeviceInfoChangeListener onAudioDeviceChangeListener;
    private final CopyOnWriteArrayList onAudioDeviceListChangeListeners;
    private final ProximityTracker proximityTracker;
    private final Runnable recoverDeviceByTypeRunnable;
    private CallsAudioDeviceInfo reportedAudioDevice;
    private boolean savedIsMicrophoneMute;
    private boolean savedIsSpeakerPhoneOn;
    private boolean savedPreviousState;
    private CallsAudioManager.State state;
    private final Runnable syncWithSystemCommunicationDeviceRunnable;
    private final boolean trackProximityWhenSpeakerEnabled;
    private final Runnable tryAgainRunnable;
    private CallsAudioDeviceInfo usedDevice;
    private final VideoTracker videoTracker;
    private final Handler workerThreadHandler;

    /* JADX INFO: compiled from: CallsAudioManagerV3Impl.kt */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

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
        }
    }

    public CallsAudioManagerV3Impl(Context context, ProximityTracker proximityTracker, boolean z, VideoTracker videoTracker, AudioDeviceSelector audioDeviceSelector, CallsAudioManager.DisabledAudioDeviceUsagePolicy disabledAudioDeviceUsagePolicy, CallsAudioManager.OnMuteListener onMuteListener, Logger logger, boolean z2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(proximityTracker, "proximityTracker");
        Intrinsics.checkNotNullParameter(videoTracker, "videoTracker");
        Intrinsics.checkNotNullParameter(audioDeviceSelector, "audioDeviceSelector");
        Intrinsics.checkNotNullParameter(disabledAudioDeviceUsagePolicy, "disabledAudioDeviceUsagePolicy");
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.proximityTracker = proximityTracker;
        this.trackProximityWhenSpeakerEnabled = z;
        this.videoTracker = videoTracker;
        this.audioDeviceSelector = audioDeviceSelector;
        this.disabledAudioDeviceUsagePolicy = disabledAudioDeviceUsagePolicy;
        this.logger = logger;
        this.awaitDeviceChangeConfirmation = z2;
        HandlerThread handlerThread = new HandlerThread("CallsAudioManagerV3Thread");
        this.backgroundHandlerThread = handlerThread;
        this.lastKnownAudioDeviceType = CallsAudioManager.AudioDeviceType.NONE;
        this.callsAudioDevices = new ArrayList();
        this.audioDeviceByCallsDevice = new LinkedHashMap();
        CallsAudioDeviceInfo.Companion companion = CallsAudioDeviceInfo.Companion;
        this.usedDevice = companion.getNONE();
        this.reportedAudioDevice = companion.getNONE();
        this.onAudioDeviceListChangeListeners = new CopyOnWriteArrayList();
        this.recoverDeviceByTypeRunnable = new Runnable() { // from class: ru.ok.android.externcalls.sdk.audio.internal.impl3.CallsAudioManagerV3Impl$$ExternalSyntheticLambda7
            @Override // java.lang.Runnable
            public final void run() {
                CallsAudioManagerV3Impl.recoverDeviceByTypeRunnable$lambda$0(this.f$0);
            }
        };
        this.syncWithSystemCommunicationDeviceRunnable = new Runnable() { // from class: ru.ok.android.externcalls.sdk.audio.internal.impl3.CallsAudioManagerV3Impl$$ExternalSyntheticLambda8
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.syncWithSystemCommunicationDevice();
            }
        };
        this.tryAgainRunnable = new Runnable() { // from class: ru.ok.android.externcalls.sdk.audio.internal.impl3.CallsAudioManagerV3Impl$$ExternalSyntheticLambda9
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.trySetCommunicationDeviceAgain();
            }
        };
        this.state = CallsAudioManager.State.IDLE;
        this.deviceSwitchHelper = new DeviceSwitchHelper(z2, logger, "CallsAudioManagerV3Impl", new CallsAudioManagerV3Impl$deviceSwitchHelper$1(this));
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        this.workerThreadHandler = handler;
        Handler handler2 = new Handler(Looper.getMainLooper()) { // from class: ru.ok.android.externcalls.sdk.audio.internal.impl3.CallsAudioManagerV3Impl.1
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                if (msg.what == 311) {
                    Object obj = msg.obj;
                    CallsAudioDeviceInfo callsAudioDeviceInfo = obj instanceof CallsAudioDeviceInfo ? (CallsAudioDeviceInfo) obj : null;
                    if (callsAudioDeviceInfo != null) {
                        CallsAudioManagerV3Impl.this.reportAudioDeviceOnMainThreadImpl(callsAudioDeviceInfo);
                    }
                }
            }
        };
        this.mainHandler = handler2;
        Object systemService = context.getSystemService("audio");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        AudioManager audioManager = (AudioManager) systemService;
        this.audioManager = audioManager;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(this);
        this.audioFocusRequestHelper = new AudioFocusRequestHelper(audioManager, onMuteListener, handler2, handler, new Function0() { // from class: ru.ok.android.externcalls.sdk.audio.internal.impl3.CallsAudioManagerV3Impl.4
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                return Boolean.valueOf(CallsAudioManagerV3Impl.this.isDestroyed);
            }
        }, logger, new AnonymousClass3(this), anonymousClass2);
    }

    private final boolean getHasWiredHeadset() {
        return firstOfType(CallsAudioManager.AudioDeviceType.WIRED_HEADSET) != null;
    }

    private final boolean getHasEarpiece() {
        return firstOfType(CallsAudioManager.AudioDeviceType.EARPIECE) != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void recoverDeviceByTypeRunnable$lambda$0(CallsAudioManagerV3Impl this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        try {
            this$0.recoverPreviouslyUtilizedDeviceType();
        } catch (Throwable th) {
            this$0.logger.e("CallsAudioManagerV3Impl", "Error on device recovery", th);
        }
    }

    /* JADX INFO: renamed from: ru.ok.android.externcalls.sdk.audio.internal.impl3.CallsAudioManagerV3Impl$2, reason: invalid class name */
    /* JADX INFO: compiled from: CallsAudioManagerV3Impl.kt */
    /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function0 {
        AnonymousClass2(Object obj) {
            super(0, obj, CallsAudioManagerV3Impl.class, "maybeRecoverUtilizedDeviceType", "maybeRecoverUtilizedDeviceType()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m18463invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m18463invoke() {
            ((CallsAudioManagerV3Impl) this.receiver).maybeRecoverUtilizedDeviceType();
        }
    }

    /* JADX INFO: renamed from: ru.ok.android.externcalls.sdk.audio.internal.impl3.CallsAudioManagerV3Impl$3, reason: invalid class name */
    /* JADX INFO: compiled from: CallsAudioManagerV3Impl.kt */
    /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements Function0 {
        AnonymousClass3(Object obj) {
            super(0, obj, CallsAudioManagerV3Impl.class, "rememberUtilizedDeviceType", "rememberUtilizedDeviceType()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m18464invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m18464invoke() {
            ((CallsAudioManagerV3Impl) this.receiver).rememberUtilizedDeviceType();
        }
    }

    @Override // ru.ok.android.externcalls.sdk.audio.CallsAudioManager
    public List getAvailableAudioDevices() {
        return this.callsAudioDevices;
    }

    @Override // ru.ok.android.externcalls.sdk.audio.CallsAudioManager
    public CallsAudioDeviceInfo getCurrentDevice() {
        return this.usedDevice;
    }

    @Override // android.media.AudioDeviceCallback
    public void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
        this.logger.d("CallsAudioManagerV3Impl", "Audio devices were added, update list");
        updateAvailableDeviceList$default(this, false, 1, null);
    }

    @Override // android.media.AudioDeviceCallback
    public void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
        this.logger.d("CallsAudioManagerV3Impl", "Audio devices were removed, update list");
        updateAvailableDeviceList$default(this, false, 1, null);
    }

    public void onCommunicationDeviceChanged(final AudioDeviceInfo audioDeviceInfo) {
        doOnOwnThread$default(this, "onCommunicationDeviceChanged", new Function0() { // from class: ru.ok.android.externcalls.sdk.audio.internal.impl3.CallsAudioManagerV3Impl.onCommunicationDeviceChanged.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m18466invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m18466invoke() {
                CallsAudioManagerV3Impl.this.cancelScheduledSyncWithSystemCommunicationDevice();
                CallsAudioDeviceInfo deviceForAndroidDevice = CallsAudioManagerV3Impl.this.getDeviceForAndroidDevice(audioDeviceInfo);
                if (deviceForAndroidDevice != null) {
                    CallsAudioManager.AudioDeviceType deviceType = deviceForAndroidDevice.getDeviceType();
                    CallsAudioManager.AudioDeviceType audioDeviceType = CallsAudioManager.AudioDeviceType.BLUETOOTH;
                    if (deviceType != audioDeviceType && CallsAudioManagerV3Impl.this.usedDevice.getDeviceType() == audioDeviceType) {
                        Logger logger = CallsAudioManagerV3Impl.this.logger;
                        AudioDeviceInfo audioDeviceInfo2 = audioDeviceInfo;
                        Integer numValueOf = audioDeviceInfo2 != null ? Integer.valueOf(audioDeviceInfo2.getId()) : null;
                        AudioDeviceInfo audioDeviceInfo3 = audioDeviceInfo;
                        Integer numValueOf2 = audioDeviceInfo3 != null ? Integer.valueOf(audioDeviceInfo3.getType()) : null;
                        AudioDeviceInfo audioDeviceInfo4 = audioDeviceInfo;
                        logger.d("CallsAudioManagerV3Impl", "Unexpected device reported by system " + numValueOf + StringUtils.PROCESS_POSTFIX_DELIMITER + numValueOf2 + StringUtils.PROCESS_POSTFIX_DELIMITER + ((Object) (audioDeviceInfo4 != null ? audioDeviceInfo4.getProductName() : null)));
                        CallsAudioManagerV3Impl.this.scheduleSyncWithSystemCommunicationDevice();
                        return;
                    }
                }
                CallsAudioManagerV3Impl.this.cancelScheduledTrySetCommunicationDeviceAgain();
                Logger logger2 = CallsAudioManagerV3Impl.this.logger;
                AudioDeviceInfo audioDeviceInfo5 = audioDeviceInfo;
                Integer numValueOf3 = audioDeviceInfo5 != null ? Integer.valueOf(audioDeviceInfo5.getId()) : null;
                AudioDeviceInfo audioDeviceInfo6 = audioDeviceInfo;
                Integer numValueOf4 = audioDeviceInfo6 != null ? Integer.valueOf(audioDeviceInfo6.getType()) : null;
                AudioDeviceInfo audioDeviceInfo7 = audioDeviceInfo;
                logger2.d("CallsAudioManagerV3Impl", "Communication device did change to " + numValueOf3 + StringUtils.PROCESS_POSTFIX_DELIMITER + numValueOf4 + StringUtils.PROCESS_POSTFIX_DELIMITER + ((Object) (audioDeviceInfo7 != null ? audioDeviceInfo7.getProductName() : null)));
                CallsAudioManagerV3Impl.this.handleCurrentCommunicationDevice(audioDeviceInfo);
            }
        }, null, null, 12, null);
    }

    @Override // ru.ok.android.externcalls.sdk.audio.CallsAudioManager
    public void changeStateAsync(final CallsAudioManager.State state, Function0 function0, Function1 function1) {
        Intrinsics.checkNotNullParameter(state, "state");
        doOnOwnThread("changeStateAsync", new Function0() { // from class: ru.ok.android.externcalls.sdk.audio.internal.impl3.CallsAudioManagerV3Impl.changeStateAsync.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m18465invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m18465invoke() {
                CallsAudioManagerV3Impl.this.changeState(state);
            }
        }, function0, function1);
    }

    @Override // ru.ok.android.externcalls.sdk.audio.CallsAudioManager
    public void setAudioDeviceTypeAsync(final CallsAudioManager.AudioDeviceType audioDevice, Function0 function0, Function1 function1) {
        Intrinsics.checkNotNullParameter(audioDevice, "audioDevice");
        doOnOwnThread("setAudioDeviceAsync", new Function0() { // from class: ru.ok.android.externcalls.sdk.audio.internal.impl3.CallsAudioManagerV3Impl.setAudioDeviceTypeAsync.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m18467invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m18467invoke() {
                CallsAudioDeviceInfo callsAudioDeviceInfoFirstOfType = CallsAudioManagerV3Impl.this.firstOfType(audioDevice);
                if (callsAudioDeviceInfoFirstOfType != null) {
                    CallsAudioManagerV3Impl.this.setAudioDevice(callsAudioDeviceInfoFirstOfType);
                    return;
                }
                CallsAudioManagerV3Impl.this.logger.e("CallsAudioManagerV3Impl", "Device not found for type " + audioDevice);
            }
        }, function0, function1);
    }

    @Override // ru.ok.android.externcalls.sdk.audio.CallsAudioManager
    public void setOnAudioDeviceChangeListener(final CallsAudioManager.OnAudioDeviceInfoChangeListener onAudioDeviceInfoChangeListener) {
        doOnOwnThread$default(this, "setOnAudioDeviceChangeListener", new Function0() { // from class: ru.ok.android.externcalls.sdk.audio.internal.impl3.CallsAudioManagerV3Impl.setOnAudioDeviceChangeListener.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m18468invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m18468invoke() {
                CallsAudioManagerV3Impl.this.setOnAudioDeviceChangeListenerImpl(onAudioDeviceInfoChangeListener);
            }
        }, null, null, 12, null);
    }

    @Override // ru.ok.android.externcalls.sdk.audio.CallsAudioManager
    public void setSpeakerEnabledAsync(final boolean z, final boolean z2, Function0 function0, Function1 function1) {
        doOnOwnThread("setSpeakerEnabledAsync", new Function0() { // from class: ru.ok.android.externcalls.sdk.audio.internal.impl3.CallsAudioManagerV3Impl.setSpeakerEnabledAsync.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m18469invoke();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m18469invoke() {
                CallsAudioManagerV3Impl.this.setSpeakerEnabled(z, z2);
            }
        }, function0, function1);
    }

    static /* synthetic */ boolean updateAvailableDeviceList$default(CallsAudioManagerV3Impl callsAudioManagerV3Impl, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return callsAudioManagerV3Impl.updateAvailableDeviceList(z);
    }

    private final boolean updateAvailableDeviceList(boolean z) {
        CallsAudioManager.AudioDeviceType audioDeviceType = CallsAudioManager.AudioDeviceType.WIRED_HEADSET;
        boolean z2 = firstOfType(audioDeviceType) != null;
        CallsAudioManager.AudioDeviceType audioDeviceType2 = CallsAudioManager.AudioDeviceType.BLUETOOTH;
        boolean z3 = firstOfType(audioDeviceType2) != null;
        this.logger.d("CallsAudioManagerV3Impl", "update audio device list, had bt before=" + z3 + ", had headphones before=" + z2);
        syncAudioDeviceList();
        Object obj = null;
        CallsAudioDeviceInfo callsAudioDeviceInfoFirstOfType = !z2 ? firstOfType(audioDeviceType) : null;
        CallsAudioDeviceInfo callsAudioDeviceInfoFirstOfType2 = !z3 ? firstOfType(audioDeviceType2) : null;
        Iterator it = this.callsAudioDevices.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (Intrinsics.areEqual((CallsAudioDeviceInfo) next, this.usedDevice)) {
                obj = next;
                break;
            }
        }
        if (obj == null || z) {
            CallsAudioDeviceInfo preferredAudioDevice = getPreferredAudioDevice(true, !z);
            if (z) {
                this.logger.d("CallsAudioManagerV3Impl", "Current device " + this.usedDevice + " replaced by " + preferredAudioDevice + " because of stop ringing");
            } else {
                this.logger.d("CallsAudioManagerV3Impl", "Current device " + this.usedDevice + " disappeared, select " + preferredAudioDevice + " instead");
            }
            selectAudioDevice(preferredAudioDevice, "auto select. stop ringing=" + z);
        } else {
            if (callsAudioDeviceInfoFirstOfType != null && this.usedDevice.getDeviceType() != CallsAudioManager.AudioDeviceType.WIRED_HEADSET) {
                this.logger.d("CallsAudioManagerV3Impl", "Wired headset did appear: " + callsAudioDeviceInfoFirstOfType + ", let us try to select it");
                selectAudioDevice(callsAudioDeviceInfoFirstOfType, "wired headset appeared");
                return true;
            }
            if (callsAudioDeviceInfoFirstOfType2 != null && !this.usedDevice.getDeviceType().isHeadsetDevice()) {
                if (this.disabledBluetoothOnce && !this.disabledAudioDeviceUsagePolicy.isAvailableForAutoSelect(CallsAudioManager.AudioDeviceType.BLUETOOTH)) {
                    this.logger.d("CallsAudioManagerV3Impl", "Will not try to select bluetooth because user disable it once already");
                    return true;
                }
                this.logger.d("CallsAudioManagerV3Impl", "Bluetooth headset did appear: " + callsAudioDeviceInfoFirstOfType2 + ", let us try to select it");
                selectAudioDevice(callsAudioDeviceInfoFirstOfType2, "bt headset appeared");
                return true;
            }
        }
        return false;
    }

    private final void maybeSyncAudioDeviceList() {
        if (this.audioDeviceSyncCount > 0) {
            return;
        }
        syncAudioDeviceList();
    }

    private final void syncAudioDeviceList() {
        this.logger.d("CallsAudioManagerV3Impl", " Sync audio device list (" + this.audioDeviceSyncCount + "). List before update: " + CollectionsKt.joinToString$default(this.callsAudioDevices, null, null, null, 0, null, new Function1() { // from class: ru.ok.android.externcalls.sdk.audio.internal.impl3.CallsAudioManagerV3Impl.syncAudioDeviceList.1
            @Override // kotlin.jvm.functions.Function1
            public final CharSequence invoke(CallsAudioDeviceInfo it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return it.toString();
            }
        }, 31, null));
        this.audioDeviceByCallsDevice.clear();
        try {
            List availableDevices = getAvailableDevices();
            List list = availableDevices;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add((CallsAudioDeviceInfo) ((Pair) it.next()).getFirst());
            }
            MapsKt.putAll(this.audioDeviceByCallsDevice, availableDevices);
            reportNewDeviceList(arrayList);
        } catch (Throwable th) {
            this.logger.e("CallsAudioManagerV3Impl", "Error while getting available communication devices", th);
        }
        this.logger.d("CallsAudioManagerV3Impl", " Sync audio device list (" + this.audioDeviceSyncCount + "). List after update: " + CollectionsKt.joinToString$default(this.callsAudioDevices, null, null, null, 0, null, new Function1() { // from class: ru.ok.android.externcalls.sdk.audio.internal.impl3.CallsAudioManagerV3Impl.syncAudioDeviceList.2
            @Override // kotlin.jvm.functions.Function1
            public final CharSequence invoke(CallsAudioDeviceInfo it2) {
                Intrinsics.checkNotNullParameter(it2, "it");
                return it2.toString();
            }
        }, 31, null));
        this.audioDeviceSyncCount = this.audioDeviceSyncCount + 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void changeState(CallsAudioManager.State state) {
        if (this.isDestroyed) {
            return;
        }
        this.logger.v("CallsAudioManagerV3Impl", "requested " + state);
        onCallStateChangedInternal(state);
    }

    private final void onCallStateChangedInternal(CallsAudioManager.State state) {
        if (this.isDestroyed) {
            return;
        }
        boolean z = this.state == CallsAudioManager.State.RINGING && state == CallsAudioManager.State.CONVERSATION;
        this.isInCall = state == CallsAudioManager.State.CONVERSATION;
        this.state = state;
        int i = WhenMappings.$EnumSwitchMapping$0[state.ordinal()];
        if (i == 1) {
            release();
            return;
        }
        if (i == 2 || i == 3 || i == 4) {
            start();
            if (z) {
                updateAvailableDeviceList(true);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setSpeakerEnabled(boolean z, boolean z2) {
        if (this.isDestroyed) {
            return;
        }
        this.logger.v("CallsAudioManagerV3Impl", "requested speaker enable=" + z + " by video=" + z2);
        if (z) {
            if (z2 || !this.disabledSpeakerOnce || this.disabledAudioDeviceUsagePolicy.isAvailableForAutoSelect(CallsAudioManager.AudioDeviceType.SPEAKER_PHONE)) {
                CallsAudioDeviceInfo callsAudioDeviceInfo = this.usedDevice;
                CallsAudioManager.AudioDeviceType audioDeviceType = CallsAudioManager.AudioDeviceType.EARPIECE;
                CallsAudioManager.AudioDeviceType audioDeviceType2 = CallsAudioManager.AudioDeviceType.SPEAKER_PHONE;
                if (callsAudioDeviceInfo.oneOf$calls_audiomanager_release(audioDeviceType, audioDeviceType2) && this.proximityTracker.getCanUseSpeaker()) {
                    CallsAudioDeviceInfo callsAudioDeviceInfoFirstOfType = firstOfType(audioDeviceType2);
                    if (callsAudioDeviceInfoFirstOfType != null) {
                        selectAudioDevice(callsAudioDeviceInfoFirstOfType, "set speaker enabled");
                        return;
                    } else {
                        this.logger.e("CallsAudioManagerV3Impl", "No speaker found");
                        return;
                    }
                }
                return;
            }
            return;
        }
        selectAudioDevice(getPreferredAudioDevice(true, false), "set speaker disabled, state=" + this.state);
    }

    private final void startTrackingAudioDevices() {
        AudioManager audioManager = this.audioManager;
        audioManager.registerAudioDeviceCallback(this, this.workerThreadHandler);
        audioManager.addOnCommunicationDeviceChangedListener(new Executor() { // from class: ru.ok.android.externcalls.sdk.audio.internal.impl3.CallsAudioManagerV3Impl$$ExternalSyntheticLambda10
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                CallsAudioManagerV3Impl.startTrackingAudioDevices$lambda$4$lambda$3(this.f$0, runnable);
            }
        }, CallsAudioManagerV3Impl$$ExternalSyntheticApiModelOutline1.m(this));
        updateAvailableDeviceList$default(this, false, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startTrackingAudioDevices$lambda$4$lambda$3(CallsAudioManagerV3Impl this$0, Runnable runnable) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.workerThreadHandler.post(runnable);
    }

    private final void selectAudioDevice(CallsAudioDeviceInfo callsAudioDeviceInfo, String str) {
        this.logger.d("CallsAudioManagerV3Impl", "Request to select devices " + callsAudioDeviceInfo + ", by " + str);
        this.deviceSwitchHelper.onDeviceSwitchRequested(callsAudioDeviceInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void selectAudioDeviceImpl(CallsAudioDeviceInfo callsAudioDeviceInfo) {
        cancelUtilizedDeviceTypeRecovery();
        this.logger.d("CallsAudioManagerV3Impl", "Selecting " + callsAudioDeviceInfo);
        if (Intrinsics.areEqual(this.usedDevice, callsAudioDeviceInfo)) {
            this.logger.d("CallsAudioManagerV3Impl", "An attempt to select same device " + this.usedDevice + ", ignore");
            this.deviceSwitchHelper.onDeviceSwitched();
            return;
        }
        AudioDeviceInfo audioDeviceInfo = getAudioDeviceInfo(callsAudioDeviceInfo);
        if (audioDeviceInfo == null) {
            this.logger.d("CallsAudioManagerV3Impl", "No known android device matches requested device " + callsAudioDeviceInfo);
            this.audioManager.clearCommunicationDevice();
            this.deviceSwitchHelper.onDeviceSwitched();
            return;
        }
        if (callsAudioDeviceInfo.getDeviceType() == CallsAudioManager.AudioDeviceType.NONE) {
            this.logger.d("CallsAudioManagerV3Impl", "Empty device type, clear communication device");
            this.audioManager.clearCommunicationDevice();
            reportCurrentCallsAudioDevice(callsAudioDeviceInfo);
            this.deviceSwitchHelper.onDeviceSwitched();
            return;
        }
        if (Intrinsics.areEqual(audioDeviceInfo, this.audioManager.getCommunicationDevice())) {
            this.logger.d("CallsAudioManagerV3Impl", "Device " + callsAudioDeviceInfo + " mapped to currently used communication device");
            handleCurrentCommunicationDevice(audioDeviceInfo);
            return;
        }
        this.logger.d("CallsAudioManagerV3Impl", "Submit request to set current communication device to " + callsAudioDeviceInfo);
        try {
            this.logger.d("CallsAudioManagerV3Impl", "Apply device " + callsAudioDeviceInfo + " (just a promise to use)");
            applyCurrentDevice(callsAudioDeviceInfo);
            if (setCommunicationDevice(audioDeviceInfo)) {
                return;
            }
            this.logger.d("CallsAudioManagerV3Impl", "Can't set " + androidDeviceToString(audioDeviceInfo) + ": setCommunicationDevice() returned false");
            syncWithSystemCommunicationDevice();
        } catch (Throwable th) {
            this.logger.e("CallsAudioManagerV3Impl", "Error setting communication device", new IllegalArgumentException("Proposed device was not able to set as current " + callsAudioDeviceInfo + " (" + androidDeviceToString(audioDeviceInfo) + "), details: " + getAudioManagerStateDetails(), th));
            syncWithSystemCommunicationDevice();
        }
    }

    private final boolean setCommunicationDevice(AudioDeviceInfo audioDeviceInfo) {
        if (audioDeviceInfo == null) {
            this.audioManager.clearCommunicationDevice();
            return true;
        }
        if (!this.audioManager.setCommunicationDevice(audioDeviceInfo)) {
            return false;
        }
        scheduleTryToSetCommunicationDeviceAgain();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void cancelScheduledTrySetCommunicationDeviceAgain() {
        this.workerThreadHandler.removeCallbacks(this.tryAgainRunnable);
    }

    private final void scheduleTryToSetCommunicationDeviceAgain() {
        if (this.isDestroyed) {
            return;
        }
        cancelScheduledTrySetCommunicationDeviceAgain();
        this.logger.d("CallsAudioManagerV3Impl", "Schedule try again with current device in 2000ms");
        try {
            this.workerThreadHandler.postDelayed(this.tryAgainRunnable, 2000L);
        } catch (Throwable th) {
            this.logger.e("CallsAudioManagerV3Impl", "Unable to post try again runnable", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void trySetCommunicationDeviceAgain() {
        try {
            trySetCommunicationDeviceAgainUnsafe();
        } catch (Throwable th) {
            this.logger.e("CallsAudioManagerV3Impl", "Failed to set communication device again", th);
            syncWithSystemCommunicationDevice();
        }
    }

    private final void trySetCommunicationDeviceAgainUnsafe() {
        if (this.isDestroyed) {
            return;
        }
        this.logger.d("CallsAudioManagerV3Impl", "Try again with " + androidDeviceToString(getAudioDeviceInfo(this.usedDevice)));
        this.audioManager.clearCommunicationDevice();
        AudioDeviceInfo audioDeviceInfo = getAudioDeviceInfo(this.usedDevice);
        if (audioDeviceInfo == null) {
            this.logger.d("CallsAudioManagerV3Impl", "No current device, ignore try again attempt, sync with system device instead");
            syncWithSystemCommunicationDevice();
            return;
        }
        if (!this.audioManager.setCommunicationDevice(audioDeviceInfo)) {
            this.logger.d("CallsAudioManagerV3Impl", "Try again with " + androidDeviceToString(audioDeviceInfo) + " did fail. Sync with system device immediately");
            syncWithSystemCommunicationDevice();
            return;
        }
        this.logger.d("CallsAudioManagerV3Impl", "Try again with " + androidDeviceToString(audioDeviceInfo) + " passed, wait for a system confirmation or rollback in 2000ms");
        scheduleSyncWithSystemCommunicationDevice();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void cancelScheduledSyncWithSystemCommunicationDevice() {
        this.workerThreadHandler.removeCallbacks(this.syncWithSystemCommunicationDeviceRunnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void scheduleSyncWithSystemCommunicationDevice() {
        if (this.isDestroyed) {
            return;
        }
        cancelScheduledSyncWithSystemCommunicationDevice();
        try {
            this.workerThreadHandler.postDelayed(this.syncWithSystemCommunicationDeviceRunnable, 2000L);
        } catch (Throwable th) {
            this.logger.d("CallsAudioManagerV3Impl", "Can't schedule sync with system communication device", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void syncWithSystemCommunicationDevice() {
        if (this.isDestroyed) {
            return;
        }
        this.logger.d("CallsAudioManagerV3Impl", "Try to recover actual device audio device state");
        try {
            handleCurrentCommunicationDevice(this.audioManager.getCommunicationDevice());
        } catch (Throwable unused) {
            this.logger.e("CallsAudioManagerV3Impl", "Can't recover current communication device from system state");
        }
    }

    private final String getAudioManagerStateDetails() {
        try {
            List availableCommunicationDevices = this.audioManager.getAvailableCommunicationDevices();
            Intrinsics.checkNotNullExpressionValue(availableCommunicationDevices, "getAvailableCommunicationDevices(...)");
            return CollectionsKt.joinToString$default(availableCommunicationDevices, StringUtils.COMMA, null, null, 0, null, new Function1() { // from class: ru.ok.android.externcalls.sdk.audio.internal.impl3.CallsAudioManagerV3Impl.getAudioManagerStateDetails.1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final CharSequence invoke(AudioDeviceInfo audioDeviceInfo) {
                    return CallsAudioManagerV3Impl.this.androidDeviceToString(audioDeviceInfo);
                }
            }, 30, null);
        } catch (Throwable th) {
            return "audio manager error: " + th.getMessage();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String androidDeviceToString(AudioDeviceInfo audioDeviceInfo) {
        if (audioDeviceInfo == null) {
            return "null";
        }
        try {
            return audioDeviceInfo.getId() + StringUtils.PROCESS_POSTFIX_DELIMITER + audioDeviceInfo.getType() + StringUtils.PROCESS_POSTFIX_DELIMITER + ((Object) audioDeviceInfo.getProductName());
        } catch (Throwable th) {
            return "error: " + th.getMessage();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CallsAudioDeviceInfo getDeviceForAndroidDevice(AudioDeviceInfo audioDeviceInfo) {
        Object next;
        Object next2;
        if (audioDeviceInfo != null) {
            Iterator it = this.callsAudioDevices.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (Intrinsics.areEqual(getAudioDeviceInfo((CallsAudioDeviceInfo) next), audioDeviceInfo)) {
                    break;
                }
            }
            CallsAudioDeviceInfo callsAudioDeviceInfo = (CallsAudioDeviceInfo) next;
            if (callsAudioDeviceInfo == null) {
                this.logger.e("CallsAudioManagerV3Impl", "Not having a mirror for current communication device");
                syncAudioDeviceList();
                Iterator it2 = this.callsAudioDevices.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it2.next();
                    if (Intrinsics.areEqual(getAudioDeviceInfo((CallsAudioDeviceInfo) next2), audioDeviceInfo)) {
                        break;
                    }
                }
                callsAudioDeviceInfo = (CallsAudioDeviceInfo) next2;
            }
            if (callsAudioDeviceInfo == null) {
                this.logger.e("CallsAudioManagerV3Impl", "After double-check still not having a mirror for current communication device");
                return null;
            }
            this.logger.d("CallsAudioManagerV3Impl", "Device " + audioDeviceInfo.getId() + StringUtils.PROCESS_POSTFIX_DELIMITER + audioDeviceInfo.getType() + StringUtils.PROCESS_POSTFIX_DELIMITER + ((Object) audioDeviceInfo.getProductName()) + " mirrored to " + callsAudioDeviceInfo);
            return callsAudioDeviceInfo;
        }
        this.logger.d("CallsAudioManagerV3Impl", "NULL device mapped to null");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleCurrentCommunicationDevice(AudioDeviceInfo audioDeviceInfo) {
        CallsAudioDeviceInfo deviceForAndroidDevice = getDeviceForAndroidDevice(audioDeviceInfo);
        if (deviceForAndroidDevice == null) {
            return;
        }
        this.logger.d("CallsAudioManagerV3Impl", "Apply device " + deviceForAndroidDevice + " confirmed by system");
        applyCurrentDevice(deviceForAndroidDevice);
        this.deviceSwitchHelper.onDeviceSwitched();
    }

    private final void applyCurrentDevice(CallsAudioDeviceInfo callsAudioDeviceInfo) {
        this.logger.d("CallsAudioManagerV3Impl", "Cancel try again schedule because of used device change to " + callsAudioDeviceInfo);
        cancelScheduledTrySetCommunicationDeviceAgain();
        this.usedDevice = callsAudioDeviceInfo;
        reportCurrentCallsAudioDevice(callsAudioDeviceInfo);
    }

    private final void reportCurrentCallsAudioDevice(CallsAudioDeviceInfo callsAudioDeviceInfo) {
        reportAudioDeviceOnMainThread(callsAudioDeviceInfo);
        updateProximityTrackingState(callsAudioDeviceInfo.getDeviceType() == CallsAudioManager.AudioDeviceType.SPEAKER_PHONE);
    }

    private final void reportNewDeviceList(List list) {
        if (Intrinsics.areEqual(list, this.callsAudioDevices)) {
            return;
        }
        this.callsAudioDevices.clear();
        this.callsAudioDevices.addAll(list);
        Iterator it = this.onAudioDeviceListChangeListeners.iterator();
        if (it.hasNext()) {
            WindowDecorActionBar$$ExternalSyntheticThrowCCEIfNotNull0.m(it.next());
            throw null;
        }
    }

    private final void start() {
        if (this.isStarted) {
            this.logger.d("CallsAudioManagerV3Impl", "Already started, ignore");
            return;
        }
        this.logger.d("CallsAudioManagerV3Impl", "Starting...");
        this.isStarted = true;
        savePreviousState();
        requestAudioFocus();
        startTrackingAudioDevices();
        setAudioManagerModeSafe(3);
        selectAudioDevice(getPreferredAudioDevice(true, false), "start");
    }

    private final void requestAudioFocus() {
        this.audioFocusRequestHelper.requestFocus();
    }

    private final void releaseAudioFocus() {
        this.audioFocusRequestHelper.releaseFocus();
    }

    private final void setAudioManagerModeSafe(int i) {
        try {
            this.audioManager.setMode(i);
        } catch (Throwable th) {
            this.logger.reportError("CallsAudioManagerV3Impl", "Can't set audio manager mode", th);
        }
    }

    private final void release() {
        if (this.isDestroyed) {
            this.logger.d("CallsAudioManagerV3Impl", "Already released, ignore");
            return;
        }
        this.isDestroyed = true;
        AudioManager audioManager = this.audioManager;
        audioManager.unregisterAudioDeviceCallback(this);
        try {
            audioManager.removeOnCommunicationDeviceChangedListener(CallsAudioManagerV3Impl$$ExternalSyntheticApiModelOutline1.m(this));
        } catch (IllegalArgumentException unused) {
        }
        audioManager.clearCommunicationDevice();
        this.logger.d("CallsAudioManagerV3Impl", "Audio manager cleanup completed");
        releaseAudioFocus();
        restorePreviousAudioState();
        this.backgroundHandlerThread.quit();
        this.onAudioDeviceChangeListener = null;
        this.onAudioDeviceListChangeListeners.clear();
        this.logger.d("CallsAudioManagerV3Impl", "Release completed");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void rememberUtilizedDeviceType() {
        cancelUtilizedDeviceTypeRecovery();
        this.lastKnownAudioDeviceType = this.usedDevice.getDeviceType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void maybeRecoverUtilizedDeviceType() {
        if (this.lastKnownAudioDeviceType == CallsAudioManager.AudioDeviceType.NONE) {
            this.logger.d("CallsAudioManagerV3Impl", "Previously used device type is not known, will not try to recover");
        }
        if (this.usedDevice.getDeviceType() == this.lastKnownAudioDeviceType) {
            this.logger.d("CallsAudioManagerV3Impl", "Used device type matches type of device used before audio focus was lost. Nothing to do here");
            return;
        }
        this.logger.d("CallsAudioManagerV3Impl", "Schedule previously utilized device recovery in 3000 ms");
        try {
            this.workerThreadHandler.postDelayed(this.recoverDeviceByTypeRunnable, 3000L);
        } catch (Throwable th) {
            this.logger.e("CallsAudioManagerV3Impl", "Unable to post recovery runnable", th);
        }
    }

    private final void cancelUtilizedDeviceTypeRecovery() {
        this.logger.d("CallsAudioManagerV3Impl", "Cancelling audio device recovery by type " + this.lastKnownAudioDeviceType + " (maybe)");
        this.workerThreadHandler.removeCallbacks(this.recoverDeviceByTypeRunnable);
    }

    private final void recoverPreviouslyUtilizedDeviceType() {
        if (this.isDestroyed) {
            return;
        }
        if (this.usedDevice.getDeviceType() != this.lastKnownAudioDeviceType) {
            this.logger.d("CallsAudioManagerV3Impl", "It seems previously used device has been recovered by system. Nothing to do here");
            return;
        }
        if (updateAvailableDeviceList$default(this, false, 1, null)) {
            this.logger.d("CallsAudioManagerV3Impl", "It seems better option was found during device list update. Keep it as it is");
            return;
        }
        CallsAudioDeviceInfo callsAudioDeviceInfoFirstOfType = firstOfType(this.lastKnownAudioDeviceType);
        if (callsAudioDeviceInfoFirstOfType == null) {
            this.logger.d("CallsAudioManagerV3Impl", "No device found by requested type " + this.lastKnownAudioDeviceType);
            return;
        }
        this.logger.d("CallsAudioManagerV3Impl", "Submitting request to select " + callsAudioDeviceInfoFirstOfType + " as current (recovery)");
        selectAudioDevice(callsAudioDeviceInfoFirstOfType, "recover");
    }

    static /* synthetic */ void doOnOwnThread$default(CallsAudioManagerV3Impl callsAudioManagerV3Impl, String str, Function0 function0, Function0 function02, Function1 function1, int i, Object obj) {
        if ((i & 4) != 0) {
            function02 = null;
        }
        if ((i & 8) != 0) {
            function1 = null;
        }
        callsAudioManagerV3Impl.doOnOwnThread(str, function0, function02, function1);
    }

    private final void doOnOwnThread(String str, Function0 function0, Function0 function02, Function1 function1) {
        try {
            doOnOwnThreadUnsafe(str, function0, function02, function1);
        } catch (Throwable th) {
            this.logger.e("CallsAudioManagerV3Impl", "error posting action " + str + " for execution", th);
        }
    }

    private final void doOnOwnThreadUnsafe(final String str, final Function0 function0, final Function0 function02, final Function1 function1) {
        this.workerThreadHandler.post(new Runnable() { // from class: ru.ok.android.externcalls.sdk.audio.internal.impl3.CallsAudioManagerV3Impl$$ExternalSyntheticLambda11
            @Override // java.lang.Runnable
            public final void run() {
                CallsAudioManagerV3Impl.doOnOwnThreadUnsafe$lambda$9(function0, function02, this, str, function1);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void doOnOwnThreadUnsafe$lambda$9(Function0 block, Function0 function0, CallsAudioManagerV3Impl this$0, String action, Function1 function1) {
        Intrinsics.checkNotNullParameter(block, "$block");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(action, "$action");
        try {
            block.invoke();
            if (function0 != null) {
                function0.invoke();
            }
        } catch (Throwable th) {
            this$0.logger.e("CallsAudioManagerV3Impl", "error on executing action " + action, th);
            if (function1 != null) {
                function1.invoke(th);
            }
        }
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
        reportAudioDeviceOnMainThread(this.usedDevice);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setAudioDevice(CallsAudioDeviceInfo callsAudioDeviceInfo) {
        CallsAudioManager.AudioDeviceType deviceType;
        if (this.isDestroyed || (deviceType = this.usedDevice.getDeviceType()) == callsAudioDeviceInfo.getDeviceType()) {
            return;
        }
        CallsAudioManager.State state = this.state;
        if (state == CallsAudioManager.State.RINGING) {
            this.logger.d("CallsAudioManagerV3Impl", "Avoid audio device update in state " + state);
            return;
        }
        boolean z = this.disabledBluetoothOnce;
        CallsAudioManager.AudioDeviceType audioDeviceType = CallsAudioManager.AudioDeviceType.BLUETOOTH;
        this.disabledBluetoothOnce = z | (deviceType == audioDeviceType);
        boolean z2 = this.disabledSpeakerOnce;
        CallsAudioManager.AudioDeviceType audioDeviceType2 = CallsAudioManager.AudioDeviceType.SPEAKER_PHONE;
        this.disabledSpeakerOnce = z2 | (deviceType == audioDeviceType2);
        this.logger.d("CallsAudioManagerV3Impl", "Set audio device by external request: " + callsAudioDeviceInfo);
        if (callsAudioDeviceInfo.oneOf$calls_audiomanager_release(audioDeviceType2, CallsAudioManager.AudioDeviceType.WIRED_HEADSET, CallsAudioManager.AudioDeviceType.EARPIECE, audioDeviceType)) {
            selectAudioDevice(callsAudioDeviceInfo, "user request");
        }
    }

    private final void reportAudioDeviceOnMainThread(CallsAudioDeviceInfo callsAudioDeviceInfo) {
        this.mainHandler.removeMessages(311);
        Handler handler = this.mainHandler;
        handler.sendMessage(handler.obtainMessage(311, callsAudioDeviceInfo));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void reportAudioDeviceOnMainThreadImpl(CallsAudioDeviceInfo callsAudioDeviceInfo) {
        CallsAudioManager.OnAudioDeviceInfoChangeListener onAudioDeviceInfoChangeListener = this.onAudioDeviceChangeListener;
        if (!Intrinsics.areEqual(this.reportedAudioDevice, callsAudioDeviceInfo) && onAudioDeviceInfoChangeListener != null) {
            this.logger.v("CallsAudioManagerV3Impl", "reporting device change " + this.reportedAudioDevice + " -> " + callsAudioDeviceInfo);
            onAudioDeviceInfoChangeListener.onAudioDeviceChanged(new CallsAudioManager.AudioDeviceInfoChangedEvent(this.reportedAudioDevice, callsAudioDeviceInfo));
            this.reportedAudioDevice = callsAudioDeviceInfo;
            return;
        }
        Logger logger = this.logger;
        CallsAudioDeviceInfo callsAudioDeviceInfo2 = this.reportedAudioDevice;
        logger.d("CallsAudioManagerV3Impl", "Will not report audio device change from " + callsAudioDeviceInfo2 + " to " + callsAudioDeviceInfo + " because of same device=" + Intrinsics.areEqual(callsAudioDeviceInfo2, callsAudioDeviceInfo) + ", has listener=" + (onAudioDeviceInfoChangeListener != null));
    }

    private final void updateProximityTrackingState(boolean z) {
        final boolean z2 = this.usedDevice.getDeviceType() == CallsAudioManager.AudioDeviceType.BLUETOOTH || this.usedDevice.getDeviceType() == CallsAudioManager.AudioDeviceType.WIRED_HEADSET || (z && !this.trackProximityWhenSpeakerEnabled);
        this.logger.v("CallsAudioManagerV3Impl", "proximity disabled? " + z2 + ", speaker? " + z);
        this.mainHandler.post(new Runnable() { // from class: ru.ok.android.externcalls.sdk.audio.internal.impl3.CallsAudioManagerV3Impl$$ExternalSyntheticLambda12
            @Override // java.lang.Runnable
            public final void run() {
                CallsAudioManagerV3Impl.updateProximityTrackingState$lambda$10(z2, this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateProximityTrackingState$lambda$10(boolean z, CallsAudioManagerV3Impl this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        try {
            if (z) {
                this$0.proximityTracker.stopTrackingProximity();
            } else {
                this$0.proximityTracker.startTrackingProximity();
            }
        } catch (Throwable th) {
            this$0.logger.e("CallsAudioManagerV3Impl", "Proximity tracker error", th);
        }
    }

    private final CallsAudioDeviceInfo getPreferredAudioDevice(boolean z, boolean z2) {
        maybeSyncAudioDeviceList();
        AudioDeviceSelector audioDeviceSelector = this.audioDeviceSelector;
        CallsAudioManager.State state = this.state;
        boolean hasWiredHeadset = getHasWiredHeadset();
        boolean hasEarpiece = getHasEarpiece();
        boolean z3 = this.disabledSpeakerOnce && !this.disabledAudioDeviceUsagePolicy.isAvailableForAutoSelect(CallsAudioManager.AudioDeviceType.SPEAKER_PHONE);
        boolean z4 = this.disabledBluetoothOnce && !this.disabledAudioDeviceUsagePolicy.isAvailableForAutoSelect(CallsAudioManager.AudioDeviceType.BLUETOOTH);
        List list = this.callsAudioDevices;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((CallsAudioDeviceInfo) it.next()).getDeviceType());
        }
        CallsAudioDeviceInfo callsAudioDeviceInfoFirstOfType = firstOfType(audioDeviceSelector.selectPreferableDevice(state, z, z2, hasWiredHeadset, hasEarpiece, z3, z4, CollectionsKt.toSet(arrayList), this.usedDevice.getDeviceType(), this.videoTracker, this.proximityTracker));
        return callsAudioDeviceInfoFirstOfType == null ? CallsAudioDeviceInfo.Companion.getNONE() : callsAudioDeviceInfoFirstOfType;
    }

    private final void savePreviousState() {
        if (this.savedPreviousState) {
            return;
        }
        this.logger.v("CallsAudioManagerV3Impl", "saving state");
        try {
            AudioManager audioManager = this.audioManager;
            this.savedIsMicrophoneMute = audioManager.isMicrophoneMute();
            AudioDeviceInfo communicationDevice = audioManager.getCommunicationDevice();
            boolean z = false;
            if (communicationDevice != null && communicationDevice.getType() == 2) {
                z = true;
            }
            this.savedIsSpeakerPhoneOn = z;
            this.savedPreviousState = true;
        } catch (Exception e) {
            this.logger.e("CallsAudioManagerV3Impl", "savePreviousState: failed", e);
        }
    }

    private final void restorePreviousAudioState() {
        Object next;
        if (this.savedPreviousState) {
            this.logger.v("CallsAudioManagerV3Impl", "restoring state");
            this.savedPreviousState = false;
            try {
                AudioManager audioManager = this.audioManager;
                if (this.savedIsSpeakerPhoneOn) {
                    List availableCommunicationDevices = audioManager.getAvailableCommunicationDevices();
                    Intrinsics.checkNotNullExpressionValue(availableCommunicationDevices, "getAvailableCommunicationDevices(...)");
                    Iterator it = availableCommunicationDevices.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        } else {
                            next = it.next();
                            if (((AudioDeviceInfo) next).getType() == 2) {
                                break;
                            }
                        }
                    }
                    AudioDeviceInfo audioDeviceInfo = (AudioDeviceInfo) next;
                    if (audioDeviceInfo != null) {
                        audioManager.setCommunicationDevice(audioDeviceInfo);
                    }
                }
                audioManager.setMicrophoneMute(this.savedIsMicrophoneMute);
            } catch (Exception e) {
                this.logger.e("CallsAudioManagerV3Impl", "restorePreviousAudioState: failed", e);
            }
        }
    }

    private final Pair mapAndroidDeviceToCallsDevice(AudioDeviceInfo audioDeviceInfo) {
        CallsAudioDeviceInfo callsAudioDeviceInfo;
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        String string6;
        String string7;
        String string8;
        int type = audioDeviceInfo.getType();
        if (type == 1) {
            CallsAudioManager.AudioDeviceType audioDeviceType = CallsAudioManager.AudioDeviceType.EARPIECE;
            CharSequence productName = audioDeviceInfo.getProductName();
            if (productName == null || (string = productName.toString()) == null) {
                string = "earpiece";
            }
            callsAudioDeviceInfo = new CallsAudioDeviceInfo(audioDeviceType, string);
        } else if (type == 2) {
            CallsAudioManager.AudioDeviceType audioDeviceType2 = CallsAudioManager.AudioDeviceType.SPEAKER_PHONE;
            CharSequence productName2 = audioDeviceInfo.getProductName();
            if (productName2 == null || (string2 = productName2.toString()) == null) {
                string2 = "speakerphone";
            }
            callsAudioDeviceInfo = new CallsAudioDeviceInfo(audioDeviceType2, string2);
        } else if (type == 3) {
            CallsAudioManager.AudioDeviceType audioDeviceType3 = CallsAudioManager.AudioDeviceType.WIRED_HEADSET;
            CharSequence productName3 = audioDeviceInfo.getProductName();
            if (productName3 == null || (string3 = productName3.toString()) == null) {
                string3 = "wired headset";
            }
            callsAudioDeviceInfo = new CallsAudioDeviceInfo(audioDeviceType3, string3);
        } else if (type != 4) {
            String str = "wireless headset";
            if (type == 7) {
                CallsAudioManager.AudioDeviceType audioDeviceType4 = CallsAudioManager.AudioDeviceType.BLUETOOTH;
                CharSequence productName4 = audioDeviceInfo.getProductName();
                if (productName4 != null && (string5 = productName4.toString()) != null) {
                    str = string5;
                }
                callsAudioDeviceInfo = new CallsAudioDeviceInfo(audioDeviceType4, str);
            } else if (type == 8) {
                CallsAudioManager.AudioDeviceType audioDeviceType5 = CallsAudioManager.AudioDeviceType.BLUETOOTH;
                CharSequence productName5 = audioDeviceInfo.getProductName();
                if (productName5 != null && (string6 = productName5.toString()) != null) {
                    str = string6;
                }
                callsAudioDeviceInfo = new CallsAudioDeviceInfo(audioDeviceType5, str);
            } else if (type == 22) {
                CallsAudioManager.AudioDeviceType audioDeviceType6 = CallsAudioManager.AudioDeviceType.WIRED_HEADSET;
                CharSequence productName6 = audioDeviceInfo.getProductName();
                if (productName6 == null || (string7 = productName6.toString()) == null) {
                    string7 = "usb headset";
                }
                callsAudioDeviceInfo = new CallsAudioDeviceInfo(audioDeviceType6, string7);
            } else if (type == 26) {
                CallsAudioManager.AudioDeviceType audioDeviceType7 = CallsAudioManager.AudioDeviceType.BLUETOOTH;
                CharSequence productName7 = audioDeviceInfo.getProductName();
                if (productName7 != null && (string8 = productName7.toString()) != null) {
                    str = string8;
                }
                callsAudioDeviceInfo = new CallsAudioDeviceInfo(audioDeviceType7, str);
            } else {
                this.logger.d("CallsAudioManagerV3Impl", "Unknown available audio device " + audioDeviceInfo.getType() + StringUtils.PROCESS_POSTFIX_DELIMITER + ((Object) audioDeviceInfo.getProductName()));
                callsAudioDeviceInfo = null;
            }
        } else {
            CallsAudioManager.AudioDeviceType audioDeviceType8 = CallsAudioManager.AudioDeviceType.WIRED_HEADSET;
            CharSequence productName8 = audioDeviceInfo.getProductName();
            if (productName8 == null || (string4 = productName8.toString()) == null) {
                string4 = "wired headphones";
            }
            callsAudioDeviceInfo = new CallsAudioDeviceInfo(audioDeviceType8, string4);
        }
        this.logger.d("CallsAudioManagerV3Impl", "Map " + audioDeviceInfo.getId() + StringUtils.PROCESS_POSTFIX_DELIMITER + audioDeviceInfo.getType() + StringUtils.PROCESS_POSTFIX_DELIMITER + ((Object) audioDeviceInfo.getProductName()) + " -> " + callsAudioDeviceInfo);
        if (callsAudioDeviceInfo != null) {
            return TuplesKt.to(callsAudioDeviceInfo, audioDeviceInfo);
        }
        return null;
    }

    private final List getAvailableDevices() {
        List availableCommunicationDevices = this.audioManager.getAvailableCommunicationDevices();
        Intrinsics.checkNotNullExpressionValue(availableCommunicationDevices, "getAvailableCommunicationDevices(...)");
        ArrayList arrayList = new ArrayList();
        Iterator it = availableCommunicationDevices.iterator();
        while (it.hasNext()) {
            Pair pairMapAndroidDeviceToCallsDevice = mapAndroidDeviceToCallsDevice((AudioDeviceInfo) it.next());
            if (pairMapAndroidDeviceToCallsDevice != null) {
                arrayList.add(pairMapAndroidDeviceToCallsDevice);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CallsAudioDeviceInfo firstOfType(CallsAudioManager.AudioDeviceType audioDeviceType) {
        Object next;
        Iterator it = this.callsAudioDevices.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((CallsAudioDeviceInfo) next).getDeviceType() == audioDeviceType) {
                break;
            }
        }
        return (CallsAudioDeviceInfo) next;
    }

    private final AudioDeviceInfo getAudioDeviceInfo(CallsAudioDeviceInfo callsAudioDeviceInfo) {
        return (AudioDeviceInfo) this.audioDeviceByCallsDevice.get(callsAudioDeviceInfo);
    }

    /* JADX INFO: compiled from: CallsAudioManagerV3Impl.kt */
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
