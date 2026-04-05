package ru.ok.android.externcalls.sdk.feature.internal.commands;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.sdk.signaling.SignalingProvider;
import ru.ok.android.webrtc.signaling.feature.CallFeatureCommandParamsCreator;

/* JADX INFO: compiled from: ConversationFeatureCommandExecutorImpl.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class ConversationFeatureCommandExecutorImpl implements ConversationFeatureCommandExecutor {
    private final CallFeatureCommandParamsCreator paramsCreator;
    private final SignalingProvider signalingProvider;

    public ConversationFeatureCommandExecutorImpl(SignalingProvider signalingProvider) {
        Intrinsics.checkNotNullParameter(signalingProvider, "signalingProvider");
        this.signalingProvider = signalingProvider;
        this.paramsCreator = new CallFeatureCommandParamsCreator();
    }
}
