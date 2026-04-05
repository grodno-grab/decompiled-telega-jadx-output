package ru.ok.android.externcalls.sdk.media.mute.internal;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.sdk.media.mute.internal.command.MediaMuteCommandExecutor;
import ru.ok.android.externcalls.sdk.media.mute.internal.listener.MediaMuteListenerManager;

/* JADX INFO: compiled from: MediaMuteManagerImpl.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class MediaMuteManagerImpl implements MediaMuteCommandExecutor, MediaMuteListenerManager {
    private final MediaMuteCommandExecutor commandExecutor;
    private final MediaMuteListenerManager listenerManager;

    public MediaMuteManagerImpl(MediaMuteCommandExecutor commandExecutor, MediaMuteListenerManager listenerManager) {
        Intrinsics.checkNotNullParameter(commandExecutor, "commandExecutor");
        Intrinsics.checkNotNullParameter(listenerManager, "listenerManager");
        this.commandExecutor = commandExecutor;
        this.listenerManager = listenerManager;
    }
}
