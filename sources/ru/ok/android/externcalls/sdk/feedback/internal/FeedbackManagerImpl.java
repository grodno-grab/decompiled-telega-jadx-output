package ru.ok.android.externcalls.sdk.feedback.internal;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.sdk.feedback.FeedbackManager;
import ru.ok.android.externcalls.sdk.feedback.internal.commands.FeedbackCommandsExecutor;
import ru.ok.android.externcalls.sdk.feedback.internal.listeners.FeedbackListenerManager;

/* JADX INFO: compiled from: FeedbackManagerImpl.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class FeedbackManagerImpl implements FeedbackManager, FeedbackCommandsExecutor, FeedbackListenerManager {
    private final FeedbackCommandsExecutor commandExecutor;
    private final FeedbackListenerManager listenerManager;

    public FeedbackManagerImpl(FeedbackCommandsExecutor commandExecutor, FeedbackListenerManager listenerManager) {
        Intrinsics.checkNotNullParameter(commandExecutor, "commandExecutor");
        Intrinsics.checkNotNullParameter(listenerManager, "listenerManager");
        this.commandExecutor = commandExecutor;
        this.listenerManager = listenerManager;
    }
}
