package ru.ok.android.externcalls.sdk.urlsharing.external.internal;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.sdk.urlsharing.external.internal.commands.UrlSharingCommandsExecutor;
import ru.ok.android.externcalls.sdk.urlsharing.external.internal.listener.UrlSharingListenerManager;

/* JADX INFO: compiled from: UrlSharingManagerImpl.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class UrlSharingManagerImpl implements UrlSharingCommandsExecutor, UrlSharingListenerManager {
    private final UrlSharingCommandsExecutor commandsExecutor;
    private final UrlSharingListenerManager listenerManager;

    public UrlSharingManagerImpl(UrlSharingCommandsExecutor commandsExecutor, UrlSharingListenerManager listenerManager) {
        Intrinsics.checkNotNullParameter(commandsExecutor, "commandsExecutor");
        Intrinsics.checkNotNullParameter(listenerManager, "listenerManager");
        this.commandsExecutor = commandsExecutor;
        this.listenerManager = listenerManager;
    }
}
