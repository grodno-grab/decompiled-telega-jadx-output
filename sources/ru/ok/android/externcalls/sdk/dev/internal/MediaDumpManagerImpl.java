package ru.ok.android.externcalls.sdk.dev.internal;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.sdk.signaling.SignalingProvider;
import ru.ok.android.webrtc.Call;

/* JADX INFO: compiled from: MediaDumpManagerImpl.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class MediaDumpManagerImpl {
    private final Call call;
    private final SignalingProvider signalingProvider;

    public MediaDumpManagerImpl(Call call, SignalingProvider signalingProvider) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(signalingProvider, "signalingProvider");
        this.call = call;
        this.signalingProvider = signalingProvider;
    }
}
