package ru.ok.android.externcalls.sdk.feature;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.sdk.feature.internal.commands.ConversationFeatureCommandExecutor;
import ru.ok.android.externcalls.sdk.feature.internal.listener.ConversationFeatureListeners;

/* JADX INFO: compiled from: ConversationFeatureManagerImpl.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class ConversationFeatureManagerImpl implements ConversationFeatureCommandExecutor, ConversationFeatureListeners {
    private final ConversationFeatureCommandExecutor commandExecutor;
    private final ConversationFeatureListeners featureListeners;

    public ConversationFeatureManagerImpl(ConversationFeatureCommandExecutor commandExecutor, ConversationFeatureListeners featureListeners) {
        Intrinsics.checkNotNullParameter(commandExecutor, "commandExecutor");
        Intrinsics.checkNotNullParameter(featureListeners, "featureListeners");
        this.commandExecutor = commandExecutor;
        this.featureListeners = featureListeners;
    }
}
