package ru.ok.android.externcalls.sdk.chat.internal.listener;

import androidx.appcompat.app.WindowDecorActionBar$$ExternalSyntheticThrowCCEIfNotNull0;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.sdk.chat.message.InboundMessageMapper;
import ru.ok.android.externcalls.sdk.participant.collection.ParticipantStore;
import ru.ok.android.webrtc.chat.message.InboundMessage;
import ru.ok.android.webrtc.listeners.CallChatListener;

/* JADX INFO: compiled from: ChatListenerManagerImpl.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class ChatListenerManagerImpl implements ChatListenerManager, CallChatListener {
    private final CopyOnWriteArraySet listeners;
    private final ParticipantStore participantStore;

    public ChatListenerManagerImpl(ParticipantStore participantStore) {
        Intrinsics.checkNotNullParameter(participantStore, "participantStore");
        this.participantStore = participantStore;
        this.listeners = new CopyOnWriteArraySet();
    }

    @Override // ru.ok.android.webrtc.listeners.CallChatListener
    public void onNewMessage(InboundMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        Iterator it = this.listeners.iterator();
        if (it.hasNext()) {
            WindowDecorActionBar$$ExternalSyntheticThrowCCEIfNotNull0.m(it.next());
            InboundMessageMapper.INSTANCE.fromInternal(message, this.participantStore);
            throw null;
        }
    }
}
