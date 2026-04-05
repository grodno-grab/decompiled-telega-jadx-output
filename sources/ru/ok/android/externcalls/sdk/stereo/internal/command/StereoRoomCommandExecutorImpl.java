package ru.ok.android.externcalls.sdk.stereo.internal.command;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.sdk.signaling.SignalingProvider;
import ru.ok.android.webrtc.RTCLog;

/* JADX INFO: compiled from: StereoRoomCommandExecutorImpl.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class StereoRoomCommandExecutorImpl implements StereoRoomCommandExecutor {
    private final RTCLog log;
    private final SignalingProvider signalingProvider;

    public StereoRoomCommandExecutorImpl(SignalingProvider signalingProvider, RTCLog log) {
        Intrinsics.checkNotNullParameter(signalingProvider, "signalingProvider");
        Intrinsics.checkNotNullParameter(log, "log");
        this.signalingProvider = signalingProvider;
        this.log = log;
    }
}
