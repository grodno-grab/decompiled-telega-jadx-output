package ru.ok.android.webrtc.participant.talking;

import android.os.Handler;
import android.os.Looper;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.sdk.AudioLevelListener;

/* JADX INFO: loaded from: classes5.dex */
public final class VoiceAudioLevelListener extends AudioLevelListener {
    public final Listener a;

    public interface Listener {
        void onVoiceDetected();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VoiceAudioLevelListener(final Listener listener) {
        super((short) 500, new Handler(Looper.getMainLooper()), new Runnable() { // from class: ru.ok.android.webrtc.participant.talking.VoiceAudioLevelListener$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                listener.onVoiceDetected();
            }
        });
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a = listener;
    }
}
