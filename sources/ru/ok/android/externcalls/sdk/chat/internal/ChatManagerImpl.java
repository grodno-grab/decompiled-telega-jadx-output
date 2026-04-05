package ru.ok.android.externcalls.sdk.chat.internal;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.sdk.chat.internal.command.ChatCommandExecutor;
import ru.ok.android.externcalls.sdk.chat.internal.listener.ChatListenerManager;

/* JADX INFO: compiled from: ChatManagerImpl.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class ChatManagerImpl implements ChatCommandExecutor, ChatListenerManager {
    private final ChatCommandExecutor commandExecutor;
    private final ChatListenerManager listenerManager;

    public ChatManagerImpl(ChatCommandExecutor commandExecutor, ChatListenerManager listenerManager) {
        Intrinsics.checkNotNullParameter(commandExecutor, "commandExecutor");
        Intrinsics.checkNotNullParameter(listenerManager, "listenerManager");
        this.commandExecutor = commandExecutor;
        this.listenerManager = listenerManager;
    }
}
