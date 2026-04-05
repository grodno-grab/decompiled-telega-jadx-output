package ru.ok.android.externcalls.sdk.audio.internal.impl;

import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.os.Handler;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CallsBluethoothDeviceScanner.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class CallsBluethoothDeviceScanner {
    public static final Companion Companion = new Companion(null);
    private AudioManager audioManager;
    private final Handler audioManagerHandler;
    private final Lazy callback$delegate;
    private final Listener listener;

    /* JADX INFO: compiled from: CallsBluethoothDeviceScanner.kt */
    public interface Listener {
        boolean onDeviceAvailable(BluetoothDeviceIntent bluetoothDeviceIntent);

        boolean onDeviceUnavailable(BluetoothDeviceIntent bluetoothDeviceIntent);
    }

    public CallsBluethoothDeviceScanner(Handler audioManagerHandler, Listener listener) {
        Intrinsics.checkNotNullParameter(audioManagerHandler, "audioManagerHandler");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.audioManagerHandler = audioManagerHandler;
        this.listener = listener;
        this.callback$delegate = LazyKt.lazy(new Function0() { // from class: ru.ok.android.externcalls.sdk.audio.internal.impl.CallsBluethoothDeviceScanner$callback$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final AudioDeviceCallback invoke() {
                return this.this$0.createCallback();
            }
        });
    }

    /* JADX INFO: compiled from: CallsBluethoothDeviceScanner.kt */
    public static final class BluetoothDeviceIntent {
        private final int id;
        private final String name;

        public BluetoothDeviceIntent(int i, String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            this.id = i;
            this.name = name;
        }

        public String toString() {
            return this.id + StringUtils.PROCESS_POSTFIX_DELIMITER + this.name;
        }
    }

    private final AudioDeviceCallback getCallback() {
        return (AudioDeviceCallback) this.callback$delegate.getValue();
    }

    public final void start(AudioManager audioManager) {
        if (!Companion.isSupported() || audioManager == null) {
            return;
        }
        startApiM(audioManager);
    }

    public final void stop() {
        if (Companion.isSupported()) {
            stopApiM();
        }
    }

    private final void startApiM(AudioManager audioManager) {
        AudioDeviceCallback callback = getCallback();
        if (callback != null) {
            audioManager.registerAudioDeviceCallback(callback, this.audioManagerHandler);
        }
        this.audioManager = audioManager;
    }

    private final void stopApiM() {
        AudioManager audioManager;
        AudioDeviceCallback callback = getCallback();
        if (callback != null && (audioManager = this.audioManager) != null) {
            audioManager.unregisterAudioDeviceCallback(callback);
        }
        this.audioManager = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AudioDeviceCallback createCallback() {
        if (Companion.isSupported()) {
            return createCallbackM();
        }
        return null;
    }

    private final AudioDeviceCallback createCallbackM() {
        return new AudioDeviceCallback() { // from class: ru.ok.android.externcalls.sdk.audio.internal.impl.CallsBluethoothDeviceScanner.createCallbackM.1
            @Override // android.media.AudioDeviceCallback
            public void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
                if (audioDeviceInfoArr != null) {
                    CallsBluethoothDeviceScanner callsBluethoothDeviceScanner = CallsBluethoothDeviceScanner.this;
                    for (AudioDeviceInfo audioDeviceInfo : audioDeviceInfoArr) {
                        if (audioDeviceInfo.getType() == 7) {
                            callsBluethoothDeviceScanner.listener.onDeviceAvailable(new BluetoothDeviceIntent(audioDeviceInfo.getId(), audioDeviceInfo.getProductName().toString()));
                        }
                    }
                }
            }

            @Override // android.media.AudioDeviceCallback
            public void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
                if (audioDeviceInfoArr != null) {
                    CallsBluethoothDeviceScanner callsBluethoothDeviceScanner = CallsBluethoothDeviceScanner.this;
                    for (AudioDeviceInfo audioDeviceInfo : audioDeviceInfoArr) {
                        if (audioDeviceInfo.getType() == 7) {
                            callsBluethoothDeviceScanner.listener.onDeviceUnavailable(new BluetoothDeviceIntent(audioDeviceInfo.getId(), audioDeviceInfo.getProductName().toString()));
                        }
                    }
                }
            }
        };
    }

    /* JADX INFO: compiled from: CallsBluethoothDeviceScanner.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean isSupported() {
            return true;
        }

        private Companion() {
        }
    }
}
