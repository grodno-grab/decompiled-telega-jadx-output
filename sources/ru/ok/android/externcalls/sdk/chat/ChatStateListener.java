package ru.ok.android.externcalls.sdk.chat;

/* JADX INFO: compiled from: ChatStateListener.kt */
/* JADX INFO: loaded from: classes5.dex */
public interface ChatStateListener {
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final ChatStateListener EMPTY = new ChatStateListener() { // from class: ru.ok.android.externcalls.sdk.chat.ChatStateListener$Companion$EMPTY$1
    };

    default void onChatCreated(long j) {
    }

    default void onChatUpdated(long j) {
    }

    /* JADX INFO: compiled from: ChatStateListener.kt */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }
    }
}
