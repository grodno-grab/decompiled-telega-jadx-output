package ru.ok.android.externcalls.sdk.audio.internal.impl3;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.sdk.audio.CallsAudioDeviceInfo;

/* JADX INFO: compiled from: CallsAudioManagerV3Impl.kt */
/* JADX INFO: loaded from: classes5.dex */
/* synthetic */ class CallsAudioManagerV3Impl$deviceSwitchHelper$1 extends FunctionReferenceImpl implements Function1 {
    CallsAudioManagerV3Impl$deviceSwitchHelper$1(Object obj) {
        super(1, obj, CallsAudioManagerV3Impl.class, "selectAudioDeviceImpl", "selectAudioDeviceImpl(Lru/ok/android/externcalls/sdk/audio/CallsAudioDeviceInfo;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((CallsAudioDeviceInfo) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(CallsAudioDeviceInfo p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((CallsAudioManagerV3Impl) this.receiver).selectAudioDeviceImpl(p0);
    }
}
