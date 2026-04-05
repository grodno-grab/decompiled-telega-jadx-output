package ru.ok.android.externcalls.sdk.audio.internal.impl;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.sdk.audio.CallsAudioManager;

/* JADX INFO: compiled from: CallsAudioManagerV2Impl.kt */
/* JADX INFO: loaded from: classes5.dex */
/* synthetic */ class CallsAudioManagerV2Impl$deviceSwitchHelper$1 extends FunctionReferenceImpl implements Function1 {
    CallsAudioManagerV2Impl$deviceSwitchHelper$1(Object obj) {
        super(1, obj, CallsAudioManagerV2Impl.class, "selectAudioDeviceImpl", "selectAudioDeviceImpl(Lru/ok/android/externcalls/sdk/audio/CallsAudioManager$AudioDeviceType;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((CallsAudioManager.AudioDeviceType) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(CallsAudioManager.AudioDeviceType p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((CallsAudioManagerV2Impl) this.receiver).selectAudioDeviceImpl(p0);
    }
}
