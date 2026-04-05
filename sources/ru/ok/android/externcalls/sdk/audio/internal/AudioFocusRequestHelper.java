package ru.ok.android.externcalls.sdk.audio.internal;

import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Build;
import android.os.Handler;
import com.google.android.exoplayer2.AudioFocusManager$$ExternalSyntheticApiModelOutline6;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.sdk.audio.CallsAudioManager;
import ru.ok.android.externcalls.sdk.audio.Logger;

/* JADX INFO: compiled from: AudioFocusRequestHelper.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class AudioFocusRequestHelper {
    private static final Companion Companion = new Companion(null);
    private AudioManager.OnAudioFocusChangeListener audioFocusListener;
    private AudioFocusRequest audioFocusRequest;
    private final AudioManager audioManager;
    private final Function0 isDestroyed;
    private boolean isFocusGained;
    private final Logger logger;
    private final Handler mainThreadHandler;
    private final Function0 onFocusGained;
    private final Function0 onFocusLost;
    private final Handler workerThreadHandler;

    public AudioFocusRequestHelper(AudioManager audioManager, CallsAudioManager.OnMuteListener onMuteListener, Handler mainThreadHandler, Handler workerThreadHandler, Function0 isDestroyed, Logger logger, Function0 onFocusLost, Function0 onFocusGained) {
        Intrinsics.checkNotNullParameter(audioManager, "audioManager");
        Intrinsics.checkNotNullParameter(mainThreadHandler, "mainThreadHandler");
        Intrinsics.checkNotNullParameter(workerThreadHandler, "workerThreadHandler");
        Intrinsics.checkNotNullParameter(isDestroyed, "isDestroyed");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(onFocusLost, "onFocusLost");
        Intrinsics.checkNotNullParameter(onFocusGained, "onFocusGained");
        this.audioManager = audioManager;
        this.mainThreadHandler = mainThreadHandler;
        this.workerThreadHandler = workerThreadHandler;
        this.isDestroyed = isDestroyed;
        this.logger = logger;
        this.onFocusLost = onFocusLost;
        this.onFocusGained = onFocusGained;
    }

    public /* synthetic */ AudioFocusRequestHelper(AudioManager audioManager, CallsAudioManager.OnMuteListener onMuteListener, Handler handler, Handler handler2, Function0 function0, Logger logger, Function0 function02, Function0 function03, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(audioManager, onMuteListener, handler, handler2, function0, logger, (i & 64) != 0 ? new Function0() { // from class: ru.ok.android.externcalls.sdk.audio.internal.AudioFocusRequestHelper.1
            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m18449invoke() {
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m18449invoke();
                return Unit.INSTANCE;
            }
        } : function02, (i & 128) != 0 ? new Function0() { // from class: ru.ok.android.externcalls.sdk.audio.internal.AudioFocusRequestHelper.2
            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m18450invoke() {
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m18450invoke();
                return Unit.INSTANCE;
            }
        } : function03);
    }

    public final void requestFocus() {
        if (this.isFocusGained) {
            this.logger.d("AudioFocusRequestHelper", "Focus is already gained, ignore request");
            return;
        }
        Logger logger = this.logger;
        int i = Build.VERSION.SDK_INT;
        logger.d("AudioFocusRequestHelper", "Request audio focus. O+=" + (i >= 26));
        releaseFocus();
        AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener = new AudioManager.OnAudioFocusChangeListener() { // from class: ru.ok.android.externcalls.sdk.audio.internal.AudioFocusRequestHelper$$ExternalSyntheticLambda3
            @Override // android.media.AudioManager.OnAudioFocusChangeListener
            public final void onAudioFocusChange(int i2) {
                AudioFocusRequestHelper.requestFocus$lambda$0(this.f$0, i2);
            }
        };
        if (i >= 26) {
            AudioFocusRequest audioFocusRequestBuild = AudioFocusManager$$ExternalSyntheticApiModelOutline6.m(2).setAcceptsDelayedFocusGain(false).setAudioAttributes(new AudioAttributes.Builder().setUsage(2).setContentType(1).build()).setOnAudioFocusChangeListener(onAudioFocusChangeListener, this.workerThreadHandler).build();
            this.audioFocusRequest = AudioFocusRequestHelper$$ExternalSyntheticApiModelOutline2.m(handleAudioFocusRequestResult(audioFocusRequestBuild, this.audioManager.requestAudioFocus(audioFocusRequestBuild)));
        } else {
            this.audioFocusListener = (AudioManager.OnAudioFocusChangeListener) handleAudioFocusRequestResult(onAudioFocusChangeListener, this.audioManager.requestAudioFocus(onAudioFocusChangeListener, 0, 2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void requestFocus$lambda$0(AudioFocusRequestHelper this$0, int i) {
        String strValueOf;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Logger logger = this$0.logger;
        if (i == -3) {
            strValueOf = "AUDIOFOCUS_LOSS_TRANSIENT_CAN_DUCK";
        } else if (i == -2) {
            strValueOf = "AUDIOFOCUS_LOSS_TRANSIENT";
        } else if (i == -1) {
            strValueOf = "AUDIOFOCUS_LOSS";
        } else if (i == 1) {
            strValueOf = "AUDIOFOCUS_GAIN";
        } else {
            strValueOf = String.valueOf(i);
        }
        logger.d("AudioFocusRequestHelper", strValueOf);
        if (i == -3 || i == -2) {
            handleFocusUpdate$default(this$0, false, false, 2, null);
            return;
        }
        if (i == -1) {
            this$0.handleFocusUpdate(false, true);
            return;
        }
        if (i == 1) {
            handleFocusUpdate$default(this$0, true, false, 2, null);
            return;
        }
        this$0.logger.e("AudioFocusRequestHelper", "Unexpected audio focus change " + i);
    }

    public final void releaseFocus() {
        this.logger.d("AudioFocusRequestHelper", "Release audio focus");
        try {
            if (Build.VERSION.SDK_INT >= 26) {
                AudioFocusRequest audioFocusRequest = this.audioFocusRequest;
                if (audioFocusRequest != null) {
                    this.audioManager.abandonAudioFocusRequest(audioFocusRequest);
                }
            } else {
                this.audioManager.abandonAudioFocus(this.audioFocusListener);
            }
        } catch (Throwable th) {
            this.logger.e("AudioFocusRequestHelper", "Error while releasing audio focus request", th);
        }
        this.audioFocusRequest = null;
        this.audioFocusListener = null;
        this.isFocusGained = false;
    }

    private final Object handleAudioFocusRequestResult(Object obj, int i) {
        Object obj2 = null;
        try {
            if (i == 1) {
                handleFocusUpdate$default(this, true, false, 2, null);
                this.logger.d("AudioFocusRequestHelper", "Audio focus request granted");
            } else {
                this.workerThreadHandler.postDelayed(new Runnable() { // from class: ru.ok.android.externcalls.sdk.audio.internal.AudioFocusRequestHelper$$ExternalSyntheticLambda4
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.requestFocus();
                    }
                }, 2000L);
                this.logger.d("AudioFocusRequestHelper", "Audio focus request failed");
                handleFocusUpdate$default(this, false, false, 2, null);
                obj = null;
            }
            obj2 = obj;
            return obj2;
        } catch (Throwable th) {
            this.logger.e("AudioFocusRequestHelper", "Audio focus request failed with error", th);
            handleFocusUpdate$default(this, false, false, 2, obj2);
            return obj2;
        }
    }

    private final void mute() {
        if (((Boolean) this.isDestroyed.invoke()).booleanValue()) {
            return;
        }
        this.mainThreadHandler.post(new Runnable() { // from class: ru.ok.android.externcalls.sdk.audio.internal.AudioFocusRequestHelper$$ExternalSyntheticLambda6
            @Override // java.lang.Runnable
            public final void run() {
                AudioFocusRequestHelper.mute$lambda$4(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void mute$lambda$4(AudioFocusRequestHelper this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.getClass();
    }

    private final void muteForever() {
        if (((Boolean) this.isDestroyed.invoke()).booleanValue()) {
            return;
        }
        this.mainThreadHandler.post(new Runnable() { // from class: ru.ok.android.externcalls.sdk.audio.internal.AudioFocusRequestHelper$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                AudioFocusRequestHelper.muteForever$lambda$6(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void muteForever$lambda$6(AudioFocusRequestHelper this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.getClass();
    }

    private final void unmute() {
        if (((Boolean) this.isDestroyed.invoke()).booleanValue()) {
            return;
        }
        this.mainThreadHandler.post(new Runnable() { // from class: ru.ok.android.externcalls.sdk.audio.internal.AudioFocusRequestHelper$$ExternalSyntheticLambda7
            @Override // java.lang.Runnable
            public final void run() {
                AudioFocusRequestHelper.unmute$lambda$8(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void unmute$lambda$8(AudioFocusRequestHelper this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.getClass();
    }

    static /* synthetic */ void handleFocusUpdate$default(AudioFocusRequestHelper audioFocusRequestHelper, boolean z, boolean z2, int i, Object obj) {
        if ((i & 2) != 0) {
            z2 = false;
        }
        audioFocusRequestHelper.handleFocusUpdate(z, z2);
    }

    private final void handleFocusUpdate(boolean z, boolean z2) {
        if (this.isFocusGained == z) {
            this.logger.d("AudioFocusRequestHelper", "Focus state didn't change, ignore update to " + z);
            return;
        }
        this.isFocusGained = z;
        if (z) {
            this.onFocusGained.invoke();
            unmute();
            return;
        }
        this.onFocusLost.invoke();
        if (z2) {
            muteForever();
        } else {
            mute();
        }
    }

    /* JADX INFO: compiled from: AudioFocusRequestHelper.kt */
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
