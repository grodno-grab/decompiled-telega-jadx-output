package ru.ok.android.externcalls.sdk.audio.internal.impl;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.os.Build;
import android.view.KeyEvent;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.telegram.messenger.voip.VoIPService;
import ru.ok.android.externcalls.sdk.audio.Logger;

/* JADX INFO: compiled from: CallsWiredHeadsetManager.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class CallsWiredHeadsetManager {
    public static final Companion Companion = new Companion(null);
    private final AudioManager audioManager;
    private final CallsAudioManagerV2Impl callsAudioManager;
    private final Context context;
    private final BroadcastReceiver headsetReceiver;
    private final Logger logger;
    private volatile WiredHeadsetState wiredHeadsetState;

    public CallsWiredHeadsetManager(Context context, CallsAudioManagerV2Impl callsAudioManager, Logger logger) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callsAudioManager, "callsAudioManager");
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.context = context;
        this.callsAudioManager = callsAudioManager;
        this.logger = logger;
        this.wiredHeadsetState = WiredHeadsetState.None.INSTANCE;
        Object systemService = context.getSystemService("audio");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        this.audioManager = (AudioManager) systemService;
        this.headsetReceiver = new BroadcastReceiver() { // from class: ru.ok.android.externcalls.sdk.audio.internal.impl.CallsWiredHeadsetManager$headsetReceiver$1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                Intrinsics.checkNotNullParameter(context2, "context");
                Intrinsics.checkNotNullParameter(intent, "intent");
                this.this$0.onReceiveBroadcast(this, intent);
            }
        };
    }

    /* JADX INFO: compiled from: CallsWiredHeadsetManager.kt */
    private interface WiredHeadsetState {

        /* JADX INFO: compiled from: CallsWiredHeadsetManager.kt */
        public static final class Plugged implements WiredHeadsetState {
            private final String name;

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Plugged) && Intrinsics.areEqual(this.name, ((Plugged) obj).name);
            }

            public int hashCode() {
                return this.name.hashCode();
            }

            public Plugged(String name) {
                Intrinsics.checkNotNullParameter(name, "name");
                this.name = name;
            }

            public final String getName() {
                return this.name;
            }

            public String toString() {
                return "Plugged(name=" + this.name + ")";
            }
        }

        /* JADX INFO: compiled from: CallsWiredHeadsetManager.kt */
        public static final class None implements WiredHeadsetState {
            public static final None INSTANCE = new None();

            private None() {
            }

            public String toString() {
                return "Uninitialized";
            }
        }

        /* JADX INFO: compiled from: CallsWiredHeadsetManager.kt */
        public static final class Unplugged implements WiredHeadsetState {
            public static final Unplugged INSTANCE = new Unplugged();

            private Unplugged() {
            }

            public String toString() {
                return "Unplugged";
            }
        }
    }

    public final String getConnectedDeviceName() {
        WiredHeadsetState wiredHeadsetState = this.wiredHeadsetState;
        return wiredHeadsetState instanceof WiredHeadsetState.Plugged ? ((WiredHeadsetState.Plugged) wiredHeadsetState).getName() : "";
    }

    public final boolean isWiredHeadsetPlugged() {
        return this.wiredHeadsetState instanceof WiredHeadsetState.Plugged;
    }

    public final void start() {
        this.logger.v("CallsWiredHeadsetManager", "start tracking headset");
        if (!(this.wiredHeadsetState instanceof WiredHeadsetState.None)) {
            this.logger.e("CallsWiredHeadsetManager", "already started, ignore");
        } else {
            this.wiredHeadsetState = WiredHeadsetState.Unplugged.INSTANCE;
            this.context.registerReceiver(this.headsetReceiver, new IntentFilter(VoIPService.ACTION_HEADSET_PLUG), null, this.callsAudioManager.getWorkerThreadHandler$calls_audiomanager_release());
        }
    }

    public final void stop() {
        this.logger.v("CallsWiredHeadsetManager", "stop tracking headset");
        if (this.wiredHeadsetState instanceof WiredHeadsetState.None) {
            this.logger.e("CallsWiredHeadsetManager", "already stopped, ignore");
        } else {
            this.wiredHeadsetState = WiredHeadsetState.None.INSTANCE;
            this.context.unregisterReceiver(this.headsetReceiver);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onReceiveBroadcast(BroadcastReceiver broadcastReceiver, Intent intent) {
        KeyEvent keyEvent;
        this.logger.v("CallsWiredHeadsetManager", "CAM got " + intent);
        String action = intent.getAction();
        if (Intrinsics.areEqual(VoIPService.ACTION_HEADSET_PLUG, action)) {
            handleHeadsetPlugAction(intent);
            return;
        }
        if (Intrinsics.areEqual("android.intent.action.MEDIA_BUTTON", action) && (keyEvent = (KeyEvent) intent.getParcelableExtra("android.intent.extra.KEY_EVENT")) != null && keyEvent.getAction() == 1) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode == 5 || keyCode == 6 || keyCode == 79 || keyCode == 126 || keyCode == 127) {
                try {
                    broadcastReceiver.abortBroadcast();
                } catch (Exception e) {
                    this.logger.e("CallsWiredHeadsetManager", "onReceiveBroadcast: failed to abort broadcast, e: " + e);
                }
            }
        }
    }

    private final void handleHeadsetPlugAction(Intent intent) {
        int intExtra = intent.getIntExtra("state", -1);
        if (intExtra != 0 && intExtra != 1) {
            this.logger.e("CallsWiredHeadsetManager", "unknown headset state received");
        } else {
            updateWiredHeadsetState(intExtra == 1, intent);
        }
    }

    private final void updateWiredHeadsetState(boolean z, Intent intent) {
        WiredHeadsetState wiredHeadsetStateSdk28;
        String stringExtra = intent.getStringExtra("name");
        String stringExtra2 = intent.getStringExtra("portName");
        boolean z2 = intent.getIntExtra("microphone", 0) == 1;
        if (z) {
            this.logger.v("CallsWiredHeadsetManager", "Wired device plugged: name=" + stringExtra + " port=" + stringExtra2 + " hasMic=" + z2);
        } else {
            this.logger.v("CallsWiredHeadsetManager", "Wired device unplugged: name=" + stringExtra + " port=" + stringExtra2 + " hasMic=" + z2);
        }
        if (Build.VERSION.SDK_INT < 28) {
            wiredHeadsetStateSdk28 = getWiredHeadsetStateSdk27();
        } else {
            if (!z) {
                stringExtra2 = null;
            }
            wiredHeadsetStateSdk28 = getWiredHeadsetStateSdk28(stringExtra2);
        }
        this.wiredHeadsetState = wiredHeadsetStateSdk28;
        if (this.wiredHeadsetState instanceof WiredHeadsetState.Plugged) {
            this.callsAudioManager.setSpeakerEnabled$calls_audiomanager_release(false, false);
        } else {
            CallsAudioManagerV2Impl.selectPreferredAudioDevice$calls_audiomanager_release$default(this.callsAudioManager, false, 1, null);
        }
    }

    private final WiredHeadsetState getWiredHeadsetStateSdk27() {
        if (this.audioManager.isWiredHeadsetOn()) {
            return new WiredHeadsetState.Plugged("");
        }
        return WiredHeadsetState.Unplugged.INSTANCE;
    }

    private final WiredHeadsetState getWiredHeadsetStateSdk28(String str) {
        String deviceNameByPortName;
        try {
            AudioDeviceInfo[] devices = this.audioManager.getDevices(2);
            Intrinsics.checkNotNull(devices);
            boolean z = false;
            boolean z2 = false;
            boolean z3 = false;
            for (AudioDeviceInfo audioDeviceInfo : devices) {
                int type = audioDeviceInfo.getType();
                if (type == 3) {
                    z2 = true;
                } else if (type == 4) {
                    z3 = true;
                } else if (type == 11 || type == 22) {
                    z = true;
                }
                if (z && z2 && z3) {
                    break;
                }
            }
            this.logger.v("CallsWiredHeadsetManager", "Wired device connectivity check: usb=" + z + " headset=" + z2 + " phones=" + z3);
            if (!z && !z3 && !z2) {
                return WiredHeadsetState.Unplugged.INSTANCE;
            }
            if ((z2 || z3) && z) {
                deviceNameByPortName = getDeviceNameByPortName(str, devices);
            } else if (z) {
                deviceNameByPortName = "usb headset";
            } else if (z2) {
                deviceNameByPortName = "wired headset";
            } else {
                deviceNameByPortName = "wired headphones";
            }
            return new WiredHeadsetState.Plugged(deviceNameByPortName);
        } catch (Throwable th) {
            this.logger.reportError("CallsWiredHeadsetManager", "Can't detect audio device name", th);
            return WiredHeadsetState.Unplugged.INSTANCE;
        }
    }

    private final String getDeviceNameByPortName(String str, AudioDeviceInfo[] audioDeviceInfoArr) {
        String str2 = "wired headphones";
        if (str == null) {
            return "wired headphones";
        }
        this.logger.v("CallsWiredHeadsetManager", "Looking for a used wired device using port name " + str);
        int length = audioDeviceInfoArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            AudioDeviceInfo audioDeviceInfo = audioDeviceInfoArr[i];
            if (Intrinsics.areEqual(audioDeviceInfo.getProductName(), str)) {
                int type = audioDeviceInfo.getType();
                if (type == 3) {
                    str2 = "wired headset";
                } else if (type == 11 || type == 22) {
                    str2 = "usb headset";
                }
                this.logger.v("CallsWiredHeadsetManager", "Matching device found " + audioDeviceInfo);
            } else {
                i++;
            }
        }
        return str2;
    }

    /* JADX INFO: compiled from: CallsWiredHeadsetManager.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
