package ru.ok.android.externcalls.sdk.audio.internal.impl;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothHeadset;
import android.bluetooth.BluetoothProfile;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.os.Build;
import android.os.Process;
import androidx.core.content.ContextCompat;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.sdk.audio.Logger;

/* JADX INFO: compiled from: CallsBluetoothManager.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class CallsBluetoothManager {
    private static final Companion Companion = new Companion(null);
    private final AudioManager audioManager;
    private BluetoothAdapter bluetoothAdapter;
    private final BroadcastReceiver bluetoothHeadsetReceiver;
    private volatile HeadsetState bluetoothHeadsetState;
    private final BluetoothProfile.ServiceListener bluetoothServiceListener;
    private final Runnable bluetoothTimeoutRunnable;
    private final CallsAudioManagerV2Impl callsAudioManager;
    private final Context context;
    private final Logger logger;
    private final Runnable updateAudioManagerRunnable;

    public CallsBluetoothManager(Context context, CallsAudioManagerV2Impl callsAudioManager, Logger logger) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callsAudioManager, "callsAudioManager");
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.callsAudioManager = callsAudioManager;
        this.logger = logger;
        Object systemService = context.getSystemService("audio");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        this.audioManager = (AudioManager) systemService;
        this.bluetoothHeadsetState = HeadsetState.None.INSTANCE;
        this.bluetoothServiceListener = new BluetoothServiceListener();
        this.bluetoothHeadsetReceiver = new BluetoothHeadsetBroadcastReceiver();
        this.bluetoothTimeoutRunnable = new Runnable() { // from class: ru.ok.android.externcalls.sdk.audio.internal.impl.CallsBluetoothManager$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                CallsBluetoothManager.bluetoothTimeoutRunnable$lambda$0(this.f$0);
            }
        };
        this.updateAudioManagerRunnable = new Runnable() { // from class: ru.ok.android.externcalls.sdk.audio.internal.impl.CallsBluetoothManager$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                CallsBluetoothManager.updateAudioManagerRunnable$lambda$1(this.f$0);
            }
        };
        this.context = context;
        logger.v("CallsBluetoothManager", "CAM BT is created");
    }

    /* JADX INFO: compiled from: CallsBluetoothManager.kt */
    private final class BluetoothServiceListener implements BluetoothProfile.ServiceListener {
        public BluetoothServiceListener() {
        }

        @Override // android.bluetooth.BluetoothProfile.ServiceListener
        public void onServiceConnected(final int i, final BluetoothProfile proxy) {
            Intrinsics.checkNotNullParameter(proxy, "proxy");
            CallsAudioManagerV2Impl callsAudioManagerV2Impl = CallsBluetoothManager.this.callsAudioManager;
            final CallsBluetoothManager callsBluetoothManager = CallsBluetoothManager.this;
            Function1 function1 = new Function1() { // from class: ru.ok.android.externcalls.sdk.audio.internal.impl.CallsBluetoothManager$BluetoothServiceListener$onServiceConnected$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((Throwable) obj);
                    return Unit.INSTANCE;
                }

                public final void invoke(Throwable ex) {
                    Intrinsics.checkNotNullParameter(ex, "ex");
                    callsBluetoothManager.logger.reportError("CallsBluetoothManager", "Error at onServiceConnected(" + i + ")", ex);
                }
            };
            final CallsBluetoothManager callsBluetoothManager2 = CallsBluetoothManager.this;
            CallsAudioManagerV2Impl.doOnOwnThread$calls_audiomanager_release$default(callsAudioManagerV2Impl, "bluetoothServiceConnected", null, function1, new Function0() { // from class: ru.ok.android.externcalls.sdk.audio.internal.impl.CallsBluetoothManager$BluetoothServiceListener$onServiceConnected$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m18459invoke();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m18459invoke() {
                    callsBluetoothManager2.onServiceConnectedImpl(i, proxy);
                }
            }, 2, null);
        }

        @Override // android.bluetooth.BluetoothProfile.ServiceListener
        public void onServiceDisconnected(final int i) {
            CallsAudioManagerV2Impl callsAudioManagerV2Impl = CallsBluetoothManager.this.callsAudioManager;
            final CallsBluetoothManager callsBluetoothManager = CallsBluetoothManager.this;
            Function1 function1 = new Function1() { // from class: ru.ok.android.externcalls.sdk.audio.internal.impl.CallsBluetoothManager$BluetoothServiceListener$onServiceDisconnected$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((Throwable) obj);
                    return Unit.INSTANCE;
                }

                public final void invoke(Throwable ex) {
                    Intrinsics.checkNotNullParameter(ex, "ex");
                    callsBluetoothManager.logger.reportError("CallsBluetoothManager", "Error at onServiceDisconnected(" + i + ")", ex);
                }
            };
            final CallsBluetoothManager callsBluetoothManager2 = CallsBluetoothManager.this;
            CallsAudioManagerV2Impl.doOnOwnThread$calls_audiomanager_release$default(callsAudioManagerV2Impl, "bluetoothServiceDisconnected", null, function1, new Function0() { // from class: ru.ok.android.externcalls.sdk.audio.internal.impl.CallsBluetoothManager$BluetoothServiceListener$onServiceDisconnected$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m18460invoke();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m18460invoke() {
                    callsBluetoothManager2.onServiceDisconnectedImpl(i);
                }
            }, 2, null);
        }
    }

    /* JADX INFO: compiled from: CallsBluetoothManager.kt */
    private final class BluetoothHeadsetBroadcastReceiver extends BroadcastReceiver {
        public BluetoothHeadsetBroadcastReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, final Intent intent) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(intent, "intent");
            CallsAudioManagerV2Impl callsAudioManagerV2Impl = CallsBluetoothManager.this.callsAudioManager;
            final CallsBluetoothManager callsBluetoothManager = CallsBluetoothManager.this;
            CallsAudioManagerV2Impl.doOnOwnThread$calls_audiomanager_release$default(callsAudioManagerV2Impl, "bluetoothBroadcastRecieved", null, null, new Function0() { // from class: ru.ok.android.externcalls.sdk.audio.internal.impl.CallsBluetoothManager$BluetoothHeadsetBroadcastReceiver$onReceive$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m18458invoke();
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m18458invoke() {
                    callsBluetoothManager.onBroadcastReceiveImpl(intent, this.isInitialStickyBroadcast());
                }
            }, 6, null);
        }
    }

    /* JADX INFO: compiled from: CallsBluetoothManager.kt */
    public interface HeadsetState {

        /* JADX INFO: compiled from: CallsBluetoothManager.kt */
        public static final class None implements HeadsetState {
            public static final None INSTANCE = new None();

            private None() {
            }

            public String toString() {
                return "Uninitialized";
            }
        }

        /* JADX INFO: compiled from: CallsBluetoothManager.kt */
        public static final class Available implements HeadsetState {
            private final ConnectionState connectionState;
            private final BluetoothHeadset headset;

            public static /* synthetic */ Available copy$default(Available available, BluetoothHeadset bluetoothHeadset, ConnectionState connectionState, int i, Object obj) {
                if ((i & 1) != 0) {
                    bluetoothHeadset = available.headset;
                }
                if ((i & 2) != 0) {
                    connectionState = available.connectionState;
                }
                return available.copy(bluetoothHeadset, connectionState);
            }

            public final Available copy(BluetoothHeadset headset, ConnectionState connectionState) {
                Intrinsics.checkNotNullParameter(headset, "headset");
                Intrinsics.checkNotNullParameter(connectionState, "connectionState");
                return new Available(headset, connectionState);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Available)) {
                    return false;
                }
                Available available = (Available) obj;
                return Intrinsics.areEqual(this.headset, available.headset) && Intrinsics.areEqual(this.connectionState, available.connectionState);
            }

            public int hashCode() {
                return (this.headset.hashCode() * 31) + this.connectionState.hashCode();
            }

            public Available(BluetoothHeadset headset, ConnectionState connectionState) {
                Intrinsics.checkNotNullParameter(headset, "headset");
                Intrinsics.checkNotNullParameter(connectionState, "connectionState");
                this.headset = headset;
                this.connectionState = connectionState;
            }

            public final BluetoothHeadset getHeadset() {
                return this.headset;
            }

            public final ConnectionState getConnectionState() {
                return this.connectionState;
            }

            public String toString() {
                return "Available(connection=" + this.connectionState + ")";
            }
        }

        /* JADX INFO: compiled from: CallsBluetoothManager.kt */
        public static final class Unavailable implements HeadsetState {
            public static final Unavailable INSTANCE = new Unavailable();

            private Unavailable() {
            }

            public String toString() {
                return "Unavailable";
            }
        }
    }

    /* JADX INFO: compiled from: CallsBluetoothManager.kt */
    public interface ConnectionState {

        /* JADX INFO: compiled from: CallsBluetoothManager.kt */
        public static final class Connected implements ConnectionState {
            private final SCOAudioState audioState;
            private final String deviceName;

            public static /* synthetic */ Connected copy$default(Connected connected, String str, SCOAudioState sCOAudioState, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = connected.deviceName;
                }
                if ((i & 2) != 0) {
                    sCOAudioState = connected.audioState;
                }
                return connected.copy(str, sCOAudioState);
            }

            public final Connected copy(String deviceName, SCOAudioState audioState) {
                Intrinsics.checkNotNullParameter(deviceName, "deviceName");
                Intrinsics.checkNotNullParameter(audioState, "audioState");
                return new Connected(deviceName, audioState);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Connected)) {
                    return false;
                }
                Connected connected = (Connected) obj;
                return Intrinsics.areEqual(this.deviceName, connected.deviceName) && Intrinsics.areEqual(this.audioState, connected.audioState);
            }

            public int hashCode() {
                return (this.deviceName.hashCode() * 31) + this.audioState.hashCode();
            }

            public Connected(String deviceName, SCOAudioState audioState) {
                Intrinsics.checkNotNullParameter(deviceName, "deviceName");
                Intrinsics.checkNotNullParameter(audioState, "audioState");
                this.deviceName = deviceName;
                this.audioState = audioState;
            }

            public final SCOAudioState getAudioState() {
                return this.audioState;
            }

            public final String getDeviceName() {
                return this.deviceName;
            }

            public String toString() {
                return "Connected(device=" + this.deviceName + ", audio=" + this.audioState + ")";
            }
        }

        /* JADX INFO: compiled from: CallsBluetoothManager.kt */
        public static final class Disconnected implements ConnectionState {
            public static final Disconnected INSTANCE = new Disconnected();

            private Disconnected() {
            }

            public String toString() {
                return "Disconnected";
            }
        }
    }

    /* JADX INFO: compiled from: CallsBluetoothManager.kt */
    public interface SCOAudioState {

        /* JADX INFO: compiled from: CallsBluetoothManager.kt */
        public static final class Connecting implements SCOAudioState {
            private final int connectionAttempt;

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Connecting) && this.connectionAttempt == ((Connecting) obj).connectionAttempt;
            }

            public int hashCode() {
                return Integer.hashCode(this.connectionAttempt);
            }

            public Connecting(int i) {
                this.connectionAttempt = i;
            }

            public final int getConnectionAttempt() {
                return this.connectionAttempt;
            }

            public String toString() {
                return "Connecting(attempt=" + this.connectionAttempt + ")";
            }
        }

        /* JADX INFO: compiled from: CallsBluetoothManager.kt */
        public static final class Connected implements SCOAudioState {
            public static final Connected INSTANCE = new Connected();

            private Connected() {
            }

            public String toString() {
                return "Connected";
            }
        }

        /* JADX INFO: compiled from: CallsBluetoothManager.kt */
        public static final class Disconnecting implements SCOAudioState {
            public static final Disconnecting INSTANCE = new Disconnecting();

            private Disconnecting() {
            }

            public String toString() {
                return "Disconnecting";
            }
        }

        /* JADX INFO: compiled from: CallsBluetoothManager.kt */
        public static final class Disconnected implements SCOAudioState {
            public static final Disconnected INSTANCE = new Disconnected();

            private Disconnected() {
            }

            public String toString() {
                return "Disconnected";
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bluetoothTimeoutRunnable$lambda$0(CallsBluetoothManager this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.bluetoothTimeout();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateAudioManagerRunnable$lambda$1(CallsBluetoothManager this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.updateAudioDeviceState();
    }

    public final boolean getHasBluetoothHeadset() {
        HeadsetState headsetState = this.bluetoothHeadsetState;
        if (headsetState instanceof HeadsetState.Available) {
            return ((HeadsetState.Available) headsetState).getConnectionState() instanceof ConnectionState.Connected;
        }
        return false;
    }

    public final boolean isBluetoothOn() {
        HeadsetState headsetState = this.bluetoothHeadsetState;
        if (!(headsetState instanceof HeadsetState.Available)) {
            return false;
        }
        HeadsetState.Available available = (HeadsetState.Available) headsetState;
        return (available.getConnectionState() instanceof ConnectionState.Connected) && (((ConnectionState.Connected) available.getConnectionState()).getAudioState() instanceof SCOAudioState.Connected);
    }

    public final String getConnectedDeviceName() {
        HeadsetState headsetState = this.bluetoothHeadsetState;
        if (!(headsetState instanceof HeadsetState.Available)) {
            return "";
        }
        HeadsetState.Available available = (HeadsetState.Available) headsetState;
        return available.getConnectionState() instanceof ConnectionState.Connected ? ((ConnectionState.Connected) available.getConnectionState()).getDeviceName() : "";
    }

    public final void start() {
        this.logger.v("CallsBluetoothManager", "start requested");
        if (!(this.bluetoothHeadsetState instanceof HeadsetState.None)) {
            this.logger.w("CallsBluetoothManager", "Unexpected start request when state is " + this.bluetoothHeadsetState);
            return;
        }
        if (!hasPermission()) {
            this.logger.e("CallsBluetoothManager", "Process (pid=" + Process.myPid() + ") lacks BLUETOOTH permission");
            return;
        }
        if (!this.audioManager.isBluetoothScoAvailableOffCall()) {
            this.logger.e("CallsBluetoothManager", "Bluetooth SCO audio is not available off call");
            return;
        }
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        if (defaultAdapter == null) {
            this.logger.w("CallsBluetoothManager", "Device does not support Bluetooth");
            return;
        }
        this.bluetoothAdapter = defaultAdapter;
        updateHeadsetState(HeadsetState.Unavailable.INSTANCE, false);
        if (!getBluetoothProfileProxy(this.context, this.bluetoothServiceListener, 1)) {
            this.logger.e("CallsBluetoothManager", "BluetoothAdapter.getProfileProxy(HEADSET) failed");
            return;
        }
        BroadcastReceiver broadcastReceiver = this.bluetoothHeadsetReceiver;
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED");
        intentFilter.addAction("android.bluetooth.headset.profile.action.AUDIO_STATE_CHANGED");
        Unit unit = Unit.INSTANCE;
        registerReceiver(broadcastReceiver, intentFilter);
    }

    public final void stop() {
        this.logger.v("CallsBluetoothManager", "stop requested");
        stopScoAudio();
        if (this.bluetoothHeadsetState instanceof HeadsetState.None) {
            return;
        }
        unregisterReceiver(this.bluetoothHeadsetReceiver);
        cancelTimer();
        updateHeadsetState(HeadsetState.None.INSTANCE, false);
        this.bluetoothAdapter = null;
    }

    private final void closeProfileProxy(BluetoothHeadset bluetoothHeadset) {
        BluetoothAdapter bluetoothAdapter = this.bluetoothAdapter;
        if (bluetoothAdapter != null) {
            this.logger.d("CallsBluetoothManager", "Close bluetooth profile proxy: " + bluetoothHeadset);
            bluetoothAdapter.closeProfileProxy(1, bluetoothHeadset);
        }
    }

    public final boolean startScoAudio() {
        return startScoAudio(1);
    }

    private final boolean startScoAudio(int i) {
        this.logger.v("CallsBluetoothManager", "start sco requested, state: " + this.bluetoothHeadsetState);
        HeadsetState headsetState = this.bluetoothHeadsetState;
        if (!(headsetState instanceof HeadsetState.Available)) {
            this.logger.e("CallsBluetoothManager", "BT SCO connection fails - no headset available");
            return false;
        }
        HeadsetState.Available available = (HeadsetState.Available) headsetState;
        ConnectionState connectionState = available.getConnectionState();
        if (!(connectionState instanceof ConnectionState.Connected)) {
            this.logger.e("CallsBluetoothManager", "BT SCO connection fails - headset is not connected yet");
            return false;
        }
        ConnectionState.Connected connected = (ConnectionState.Connected) connectionState;
        SCOAudioState audioState = connected.getAudioState();
        if (audioState instanceof SCOAudioState.Connected) {
            this.logger.v("CallsBluetoothManager", "BT SCO is already connected");
            return true;
        }
        if (audioState instanceof SCOAudioState.Connecting) {
            this.logger.v("CallsBluetoothManager", "BT SCO is about to connect, ignore this attempt");
            return true;
        }
        if (audioState instanceof SCOAudioState.Disconnecting) {
            this.logger.v("CallsBluetoothManager", "BT SCO is about to disconnect, ignore this attempt");
            return false;
        }
        this.logger.v("CallsBluetoothManager", "BT SCO connection condition satisfied, update state and request for connection");
        updateHeadsetState$default(this, HeadsetState.Available.copy$default(available, null, ConnectionState.Connected.copy$default(connected, null, new SCOAudioState.Connecting(i), 1, null), 1, null), false, 2, null);
        try {
            this.audioManager.startBluetoothSco();
            this.audioManager.setBluetoothScoOn(true);
            startTimer();
            return true;
        } catch (Throwable th) {
            this.logger.reportError("CallsBluetoothManager", "Error on startBluetoothSco()", th);
            updateCurrentConnectionState$default(this, available.getHeadset(), false, 2, null);
            return false;
        }
    }

    public final void stopScoAudio() {
        this.logger.v("CallsBluetoothManager", "stop sco requested; state: " + this.bluetoothHeadsetState);
        HeadsetState headsetState = this.bluetoothHeadsetState;
        if (!(headsetState instanceof HeadsetState.Available)) {
            this.logger.v("CallsBluetoothManager", "BT SCO disconnection ignored - no headset available");
            return;
        }
        HeadsetState.Available available = (HeadsetState.Available) headsetState;
        ConnectionState connectionState = available.getConnectionState();
        if (!(connectionState instanceof ConnectionState.Connected)) {
            this.logger.v("CallsBluetoothManager", "BT SCO disconnection ignored - no headset connected");
            return;
        }
        SCOAudioState audioState = ((ConnectionState.Connected) connectionState).getAudioState();
        if (audioState instanceof SCOAudioState.Disconnected) {
            this.logger.v("CallsBluetoothManager", "BT SCO is already disconnected. Ignore stop SCO request");
            return;
        }
        if (audioState instanceof SCOAudioState.Disconnecting) {
            this.logger.v("CallsBluetoothManager", "Disconnecting is in progress. Ignore stop SCO request");
            return;
        }
        cancelTimer();
        try {
            updateHeadsetState$default(this, HeadsetState.Available.copy$default((HeadsetState.Available) headsetState, null, ConnectionState.Connected.copy$default((ConnectionState.Connected) connectionState, null, SCOAudioState.Disconnecting.INSTANCE, 1, null), 1, null), false, 2, null);
            this.audioManager.stopBluetoothSco();
            this.audioManager.setBluetoothScoOn(false);
        } catch (Throwable th) {
            this.logger.reportError("CallsBluetoothManager", "Can't stop bluetooth sco", th);
            updateCurrentConnectionState$default(this, available.getHeadset(), false, 2, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onServiceConnectedImpl(int i, BluetoothProfile bluetoothProfile) {
        this.logger.v("CallsBluetoothManager", "connected " + i + ", our state is " + this.bluetoothHeadsetState);
        if (i != 1 || Intrinsics.areEqual(this.bluetoothHeadsetState, HeadsetState.None.INSTANCE)) {
            this.logger.v("CallsBluetoothManager", "Own state or connected profile don't match to expected one, ignore event");
        } else {
            Intrinsics.checkNotNull(bluetoothProfile, "null cannot be cast to non-null type android.bluetooth.BluetoothHeadset");
            updateCurrentConnectionState$default(this, (BluetoothHeadset) bluetoothProfile, false, 2, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onServiceDisconnectedImpl(int i) {
        this.logger.v("CallsBluetoothManager", "disconnected " + i + ", our state is " + this.bluetoothHeadsetState);
        if (i != 1 || Intrinsics.areEqual(this.bluetoothHeadsetState, HeadsetState.None.INSTANCE)) {
            this.logger.v("CallsBluetoothManager", "Own state or connected profile don't match to expected one, ignore event");
        } else {
            stopScoAudio();
            updateHeadsetState$default(this, HeadsetState.Unavailable.INSTANCE, false, 2, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onBroadcastReceiveImpl(Intent intent, boolean z) {
        this.logger.v("CallsBluetoothManager", "received " + intent + ", state is " + this.bluetoothHeadsetState);
        if (this.bluetoothHeadsetState instanceof HeadsetState.None) {
            this.logger.v("CallsBluetoothManager", "Our headset was not initialized yet, ignore broadcast event");
        }
        String action = intent.getAction();
        if (action != null) {
            int iHashCode = action.hashCode();
            if (iHashCode != -1435586571) {
                if (iHashCode == 545516589 && action.equals("android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED")) {
                    int intExtra = intent.getIntExtra("android.bluetooth.profile.extra.STATE", 0);
                    this.logger.v("CallsBluetoothManager", "intent action is ACTION_CONNECTION_STATE_CHANGED, connection state is " + intExtra);
                    if (intExtra == 0) {
                        onHeadsetDisconnected();
                        return;
                    } else {
                        if (intExtra != 2) {
                            return;
                        }
                        onHeadsetConnected();
                        return;
                    }
                }
                return;
            }
            if (action.equals("android.bluetooth.headset.profile.action.AUDIO_STATE_CHANGED")) {
                int intExtra2 = intent.getIntExtra("android.bluetooth.profile.extra.STATE", 10);
                this.logger.v("CallsBluetoothManager", "intent action is ACTION_AUDIO_STATE_CHANGED, audio state is " + intExtra2);
                switch (intExtra2) {
                    case 10:
                        onAudioDisconnected(z);
                        break;
                    case 11:
                        onAudioConnecting();
                        break;
                    case 12:
                        onAudioConnected();
                        break;
                }
            }
        }
    }

    private final void registerReceiver(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        this.logger.v("CallsBluetoothManager", "registering receiver");
        this.context.registerReceiver(broadcastReceiver, intentFilter);
    }

    private final void unregisterReceiver(BroadcastReceiver broadcastReceiver) {
        this.logger.v("CallsBluetoothManager", "unregistering receiver");
        this.context.unregisterReceiver(broadcastReceiver);
    }

    private final boolean getBluetoothProfileProxy(Context context, BluetoothProfile.ServiceListener serviceListener, int i) {
        try {
            BluetoothAdapter bluetoothAdapter = this.bluetoothAdapter;
            if (bluetoothAdapter == null) {
                return false;
            }
            return bluetoothAdapter.getProfileProxy(context, serviceListener, i);
        } catch (Throwable th) {
            this.logger.reportError("CallsBluetoothManager", "Can't get bluetooth profile proxy", th);
            return false;
        }
    }

    private final boolean hasPermission() {
        if (Build.VERSION.SDK_INT < 31) {
            if (ContextCompat.checkSelfPermission(this.context, "android.permission.BLUETOOTH") != 0) {
                return false;
            }
        } else if (ContextCompat.checkSelfPermission(this.context, "android.permission.BLUETOOTH_CONNECT") != 0) {
            return false;
        }
        return true;
    }

    private final void onHeadsetConnected() {
        this.logger.v("CallsBluetoothManager", "BT headset connected: " + this.bluetoothHeadsetState);
        HeadsetState headsetState = this.bluetoothHeadsetState;
        if (!(headsetState instanceof HeadsetState.Available)) {
            this.logger.e("CallsBluetoothManager", "Unexpected state when headset connected");
        } else {
            updateCurrentConnectionState$default(this, ((HeadsetState.Available) headsetState).getHeadset(), false, 2, null);
        }
    }

    private final void onAudioConnected() {
        this.logger.v("CallsBluetoothManager", "audio connected, state " + this.bluetoothHeadsetState);
        cancelTimer();
        HeadsetState headsetState = this.bluetoothHeadsetState;
        if (!(headsetState instanceof HeadsetState.Available)) {
            this.logger.v("CallsBluetoothManager", "Weird! audio connected notification while headset not available, ignore");
            return;
        }
        HeadsetState.Available available = (HeadsetState.Available) headsetState;
        ConnectionState connectionState = available.getConnectionState();
        if (!(connectionState instanceof ConnectionState.Connected)) {
            this.logger.w("CallsBluetoothManager", "Weird! audio connected notification while we are not even connected, ignore");
            return;
        }
        ConnectionState.Connected connected = (ConnectionState.Connected) connectionState;
        if (!(connected.getAudioState() instanceof SCOAudioState.Connecting)) {
            this.logger.w("CallsBluetoothManager", "Unexpected state for BluetoothHeadset.STATE_AUDIO_CONNECTED");
        }
        updateHeadsetState$default(this, HeadsetState.Available.copy$default(available, null, ConnectionState.Connected.copy$default(connected, null, SCOAudioState.Connected.INSTANCE, 1, null), 1, null), false, 2, null);
    }

    private final void onAudioConnecting() {
        this.logger.v("CallsBluetoothManager", "audio has started connecting, state " + this.bluetoothHeadsetState);
        HeadsetState headsetState = this.bluetoothHeadsetState;
        if (!(headsetState instanceof HeadsetState.Available)) {
            this.logger.w("CallsBluetoothManager", "Weird! audio connecting notification while headset not available, ignore");
            return;
        }
        HeadsetState.Available available = (HeadsetState.Available) headsetState;
        ConnectionState connectionState = available.getConnectionState();
        if (!(connectionState instanceof ConnectionState.Connected)) {
            this.logger.w("CallsBluetoothManager", "Weird! audio connecting notification while we are not even connected, ignore");
            return;
        }
        ConnectionState.Connected connected = (ConnectionState.Connected) connectionState;
        if (!(connected.getAudioState() instanceof SCOAudioState.Connecting)) {
            this.logger.v("CallsBluetoothManager", "Weird! our state is wrong? Reset to connecting");
            updateHeadsetState$default(this, HeadsetState.Available.copy$default(available, null, ConnectionState.Connected.copy$default(connected, null, new SCOAudioState.Connecting(0), 1, null), 1, null), false, 2, null);
        } else {
            this.logger.v("CallsBluetoothManager", "Since we are in connecting state, ignore event");
        }
    }

    static /* synthetic */ boolean updateCurrentConnectionState$default(CallsBluetoothManager callsBluetoothManager, BluetoothHeadset bluetoothHeadset, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        return callsBluetoothManager.updateCurrentConnectionState(bluetoothHeadset, z);
    }

    private final boolean updateCurrentConnectionState(BluetoothHeadset bluetoothHeadset, boolean z) {
        ConnectionState connected;
        this.logger.v("CallsBluetoothManager", "BT headset check begin: " + this.bluetoothHeadsetState);
        try {
            BluetoothDevice connectedBluetoothDevice = getConnectedBluetoothDevice(bluetoothHeadset);
            if (connectedBluetoothDevice != null && bluetoothHeadset.isAudioConnected(connectedBluetoothDevice)) {
                connected = new ConnectionState.Connected(getBluetoothDeviceName(connectedBluetoothDevice), SCOAudioState.Connected.INSTANCE);
            } else if (connectedBluetoothDevice != null) {
                connected = new ConnectionState.Connected(getBluetoothDeviceName(connectedBluetoothDevice), SCOAudioState.Disconnected.INSTANCE);
            } else {
                connected = ConnectionState.Disconnected.INSTANCE;
            }
            updateHeadsetState(new HeadsetState.Available(bluetoothHeadset, connected), z);
            this.logger.v("CallsBluetoothManager", "BT headset check completed: " + this.bluetoothHeadsetState);
            if (connected instanceof ConnectionState.Connected) {
                return ((ConnectionState.Connected) connected).getAudioState() instanceof SCOAudioState.Connected;
            }
            return false;
        } catch (SecurityException e) {
            this.logger.d("CallsBluetoothManager", "SecurityException: did you permit android.permission.BLUETOOTH_CONNECT?", e);
            closeProfileProxy(bluetoothHeadset);
            stop();
            return false;
        } catch (Throwable th) {
            this.logger.reportError("CallsBluetoothManager", "Error detecting remote audio device", th);
            return false;
        }
    }

    private final void onHeadsetDisconnected() {
        this.logger.v("CallsBluetoothManager", "BT headset disconnected");
        stopScoAudio();
        HeadsetState headsetState = this.bluetoothHeadsetState;
        if (headsetState instanceof HeadsetState.Available) {
            updateHeadsetState$default(this, HeadsetState.Available.copy$default((HeadsetState.Available) headsetState, null, ConnectionState.Disconnected.INSTANCE, 1, null), false, 2, null);
            return;
        }
        this.logger.e("CallsBluetoothManager", "BT headset disconnected came for unexpected state " + headsetState + ", ignore");
    }

    private final void onAudioDisconnected(boolean z) {
        this.logger.v("CallsBluetoothManager", "audio disconnected, state " + this.bluetoothHeadsetState);
        if (z) {
            return;
        }
        HeadsetState headsetState = this.bluetoothHeadsetState;
        if (headsetState instanceof HeadsetState.Available) {
            updateCurrentConnectionState$default(this, ((HeadsetState.Available) headsetState).getHeadset(), false, 2, null);
        } else {
            this.logger.w("CallsBluetoothManager", "Weird! Headset is not available when sco goes down");
        }
        this.logger.v("CallsBluetoothManager", "audio disconnected, state after update: " + this.bluetoothHeadsetState);
    }

    private final void startTimer() {
        this.logger.v("CallsBluetoothManager", "start connection timers");
        this.callsAudioManager.getWorkerThreadHandler$calls_audiomanager_release().postDelayed(this.bluetoothTimeoutRunnable, 2500L);
    }

    private final void cancelTimer() {
        this.logger.v("CallsBluetoothManager", "cancel timers");
        this.callsAudioManager.getWorkerThreadHandler$calls_audiomanager_release().removeCallbacks(this.bluetoothTimeoutRunnable);
    }

    private final void bluetoothTimeout() {
        this.logger.v("CallsBluetoothManager", "BT SCO timed out, state " + this.bluetoothHeadsetState);
        HeadsetState headsetState = this.bluetoothHeadsetState;
        if (!(headsetState instanceof HeadsetState.Available)) {
            this.logger.v("CallsBluetoothManager", "Ignore timeout event because headset not available");
            return;
        }
        HeadsetState.Available available = (HeadsetState.Available) headsetState;
        ConnectionState connectionState = available.getConnectionState();
        if (!(connectionState instanceof ConnectionState.Connected)) {
            this.logger.v("CallsBluetoothManager", "Ignore timeout event because headset is not connected");
            return;
        }
        SCOAudioState audioState = ((ConnectionState.Connected) connectionState).getAudioState();
        if (!(audioState instanceof SCOAudioState.Connecting)) {
            this.logger.v("CallsBluetoothManager", "Ignore timeout event because we are not connecting now");
            return;
        }
        if (updateCurrentConnectionState$default(this, available.getHeadset(), false, 2, null)) {
            return;
        }
        SCOAudioState.Connecting connecting = (SCOAudioState.Connecting) audioState;
        this.logger.w("CallsBluetoothManager", "BT failed to connect after timeout, attempt was " + connecting.getConnectionAttempt());
        int connectionAttempt = connecting.getConnectionAttempt();
        if (connectionAttempt < 3) {
            startScoAudio(connectionAttempt + 1);
        } else {
            this.callsAudioManager.selectPreferredAudioDevice$calls_audiomanager_release(false);
        }
    }

    private final BluetoothDevice getConnectedBluetoothDevice(BluetoothHeadset bluetoothHeadset) {
        this.logger.v("CallsBluetoothManager", "Looking for connected bluetooth device...");
        List<BluetoothDevice> connectedDevices = bluetoothHeadset.getConnectedDevices();
        if (connectedDevices.isEmpty()) {
            this.logger.v("CallsBluetoothManager", "No connected divice found...");
            return null;
        }
        for (BluetoothDevice bluetoothDevice : connectedDevices) {
            int connectionState = bluetoothHeadset.getConnectionState(bluetoothDevice);
            Intrinsics.checkNotNull(bluetoothDevice);
            String bluetoothDeviceName = getBluetoothDeviceName(bluetoothDevice);
            if (connectionState == 0) {
                this.logger.v("CallsBluetoothManager", "Disconnected device found: " + bluetoothDeviceName);
            } else if (connectionState == 1) {
                this.logger.v("CallsBluetoothManager", "Connected device found: " + bluetoothDeviceName);
            } else {
                if (connectionState == 2) {
                    this.logger.v("CallsBluetoothManager", "Connected device found: " + bluetoothDeviceName);
                    return bluetoothDevice;
                }
                if (connectionState == 3) {
                    this.logger.v("CallsBluetoothManager", "Disconnecting device found: " + bluetoothDeviceName);
                }
            }
        }
        return null;
    }

    private final String getBluetoothDeviceName(BluetoothDevice bluetoothDevice) {
        if (Build.VERSION.SDK_INT < 30) {
            String name = bluetoothDevice.getName();
            Intrinsics.checkNotNull(name);
            return name;
        }
        String alias = bluetoothDevice.getAlias();
        String name2 = alias == null ? bluetoothDevice.getName() : alias;
        Intrinsics.checkNotNull(name2);
        return name2;
    }

    static /* synthetic */ void updateHeadsetState$default(CallsBluetoothManager callsBluetoothManager, HeadsetState headsetState, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        callsBluetoothManager.updateHeadsetState(headsetState, z);
    }

    private final void updateHeadsetState(HeadsetState headsetState, boolean z) {
        HeadsetState headsetState2 = this.bluetoothHeadsetState;
        if ((headsetState2 instanceof HeadsetState.Available) && !(headsetState instanceof HeadsetState.Available)) {
            closeProfileProxy(((HeadsetState.Available) headsetState2).getHeadset());
        }
        this.bluetoothHeadsetState = headsetState;
        this.logger.v("CallsBluetoothManager", "BT state did change to: " + headsetState);
        if (z) {
            this.callsAudioManager.getWorkerThreadHandler$calls_audiomanager_release().removeCallbacks(this.updateAudioManagerRunnable);
            this.logger.v("CallsBluetoothManager", "Scheduling update CAM state because of BT state change");
            this.callsAudioManager.getWorkerThreadHandler$calls_audiomanager_release().post(this.updateAudioManagerRunnable);
        }
    }

    private final void updateAudioDeviceState() {
        this.logger.v("CallsBluetoothManager", "Calling update CAM state because of BT state change");
        this.callsAudioManager.updateAudioDeviceState$calls_audiomanager_release();
    }

    /* JADX INFO: compiled from: CallsBluetoothManager.kt */
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
