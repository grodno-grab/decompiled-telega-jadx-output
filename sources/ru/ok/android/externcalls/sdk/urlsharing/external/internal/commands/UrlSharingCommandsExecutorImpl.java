package ru.ok.android.externcalls.sdk.urlsharing.external.internal.commands;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.sdk.signaling.SignalingProvider;

/* JADX INFO: compiled from: UrlSharingCommandsExecutorImpl.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class UrlSharingCommandsExecutorImpl implements UrlSharingCommandsExecutor {
    private final SignalingProvider signalingProvider;

    public UrlSharingCommandsExecutorImpl(SignalingProvider signalingProvider) {
        Intrinsics.checkNotNullParameter(signalingProvider, "signalingProvider");
        this.signalingProvider = signalingProvider;
    }
}
