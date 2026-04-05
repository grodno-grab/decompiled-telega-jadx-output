package ru.ok.android.externcalls.sdk.audio.internal;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.external.sdk.MicSampleListener;
import ru.ok.android.externcalls.sdk.audio.MicrophoneManager;
import ru.ok.android.webrtc.Call;

/* JADX INFO: compiled from: MicrophoneManagerImpl.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class MicrophoneManagerImpl implements MicrophoneManager {
    private final Call call;
    private final Function0 isPrepared;

    public MicrophoneManagerImpl(Call call, Function0 isPrepared) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(isPrepared, "isPrepared");
        this.call = call;
        this.isPrepared = isPrepared;
    }

    @Override // ru.ok.android.externcalls.sdk.audio.MicrophoneManager
    public boolean isMicEnabled() {
        return !this.call.isMuted();
    }

    @Override // ru.ok.android.externcalls.sdk.audio.MicrophoneManager
    public void setMicEnabled(boolean z) {
        if (((Boolean) this.isPrepared.invoke()).booleanValue()) {
            this.call.setMuted(!z);
        }
    }

    @Override // ru.ok.android.externcalls.sdk.audio.MicrophoneManager
    public void registerAudioSampleCallback(long j, MicSampleListener callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.call.registerAudioSampleCallback(callback, j);
    }

    @Override // ru.ok.android.externcalls.sdk.audio.MicrophoneManager
    public void removeAudioSampleCallback(MicSampleListener callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.call.removeAudioSampleCallback(callback);
    }
}
