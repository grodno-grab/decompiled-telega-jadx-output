package ru.ok.android.externcalls.sdk.asr_online.internal.commands;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.sdk.signaling.SignalingProvider;
import ru.ok.android.webrtc.Call;

/* JADX INFO: compiled from: AsrOnlineCommandsExecutorImpl.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class AsrOnlineCommandsExecutorImpl implements AsrOnlineCommandsExecutor {
    private final Function0 getCall;
    private boolean isAsrOnlineEnabled;
    private final SignalingProvider signalingProvider;

    public AsrOnlineCommandsExecutorImpl(Function0 getCall, SignalingProvider signalingProvider) {
        Intrinsics.checkNotNullParameter(getCall, "getCall");
        Intrinsics.checkNotNullParameter(signalingProvider, "signalingProvider");
        this.getCall = getCall;
        this.signalingProvider = signalingProvider;
    }

    @Override // ru.ok.android.externcalls.sdk.asr_online.internal.commands.AsrOnlineCommandsExecutor
    public void onMigratedToServerCallTopology() {
        Call call;
        if (!this.isAsrOnlineEnabled || (call = (Call) this.getCall.invoke()) == null) {
            return;
        }
        call.requestAsr(this.isAsrOnlineEnabled);
    }
}
