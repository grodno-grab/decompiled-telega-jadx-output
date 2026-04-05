package ru.ok.android.externcalls.sdk.feedback.internal.commands;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.sdk.signaling.SignalingProvider;

/* JADX INFO: compiled from: FeedbackCommandsExecutorImpl.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class FeedbackCommandsExecutorImpl implements FeedbackCommandsExecutor {
    private final SignalingProvider signalingProvider;

    public FeedbackCommandsExecutorImpl(SignalingProvider signalingProvider) {
        Intrinsics.checkNotNullParameter(signalingProvider, "signalingProvider");
        this.signalingProvider = signalingProvider;
    }
}
