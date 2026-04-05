package ru.ok.android.externcalls.sdk.asr.internal;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.sdk.asr.AsrManager;
import ru.ok.android.externcalls.sdk.asr.internal.commands.AsrCommandsExecutor;
import ru.ok.android.externcalls.sdk.asr.internal.listeners.AsrListenerManager;

/* JADX INFO: compiled from: AsrManagerImpl.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class AsrManagerImpl implements AsrManager, AsrCommandsExecutor, AsrListenerManager {
    private final AsrCommandsExecutor commandExecutor;
    private final AsrListenerManager listenerManager;

    public AsrManagerImpl(AsrCommandsExecutor commandExecutor, AsrListenerManager listenerManager) {
        Intrinsics.checkNotNullParameter(commandExecutor, "commandExecutor");
        Intrinsics.checkNotNullParameter(listenerManager, "listenerManager");
        this.commandExecutor = commandExecutor;
        this.listenerManager = listenerManager;
    }
}
