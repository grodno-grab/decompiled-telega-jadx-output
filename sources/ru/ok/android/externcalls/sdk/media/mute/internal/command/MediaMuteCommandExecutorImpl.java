package ru.ok.android.externcalls.sdk.media.mute.internal.command;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.sdk.signaling.SignalingProvider;
import ru.ok.android.webrtc.signaling.mediaoptions.MediaOptionsCommandParamsCreator;

/* JADX INFO: compiled from: MediaMuteCommandExecutorImpl.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class MediaMuteCommandExecutorImpl implements MediaMuteCommandExecutor {
    private final Function0 getActiveRoomId;
    private final Function0 getCall;
    private final Function1 getInternalId;
    private final MediaOptionsCommandParamsCreator paramsCreator;
    private final SignalingProvider signalingProvider;

    public MediaMuteCommandExecutorImpl(SignalingProvider signalingProvider, Function0 getCall, Function1 getInternalId, Function0 getActiveRoomId) {
        Intrinsics.checkNotNullParameter(signalingProvider, "signalingProvider");
        Intrinsics.checkNotNullParameter(getCall, "getCall");
        Intrinsics.checkNotNullParameter(getInternalId, "getInternalId");
        Intrinsics.checkNotNullParameter(getActiveRoomId, "getActiveRoomId");
        this.signalingProvider = signalingProvider;
        this.getCall = getCall;
        this.getInternalId = getInternalId;
        this.getActiveRoomId = getActiveRoomId;
        this.paramsCreator = new MediaOptionsCommandParamsCreator();
    }
}
