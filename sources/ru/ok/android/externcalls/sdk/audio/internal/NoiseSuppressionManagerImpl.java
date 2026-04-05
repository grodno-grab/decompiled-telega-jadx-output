package ru.ok.android.externcalls.sdk.audio.internal;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.sdk.audio.NoiseSuppressionManager;
import ru.ok.android.webrtc.Call;

/* JADX INFO: compiled from: NoiseSuppressionManagerImpl.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class NoiseSuppressionManagerImpl implements NoiseSuppressionManager {
    private final Call call;

    public NoiseSuppressionManagerImpl(Call call) {
        Intrinsics.checkNotNullParameter(call, "call");
        this.call = call;
    }
}
