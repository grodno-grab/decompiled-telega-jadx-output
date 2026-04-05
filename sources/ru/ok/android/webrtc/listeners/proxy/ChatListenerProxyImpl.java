package ru.ok.android.webrtc.listeners.proxy;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.chat.message.InboundMessage;
import ru.ok.android.webrtc.listeners.CallChatListener;
import ru.ok.android.webrtc.listeners.collection.ChatListenerCollection;

/* JADX INFO: loaded from: classes5.dex */
public final class ChatListenerProxyImpl implements ChatListenerProxy, ChatListenerCollection {
    public final CopyOnWriteArraySet a = new CopyOnWriteArraySet();

    @Override // ru.ok.android.webrtc.listeners.collection.ChatListenerCollection
    public void addChatListener(CallChatListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a.add(listener);
    }

    @Override // ru.ok.android.webrtc.listeners.CallChatListener
    public void onNewMessage(InboundMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((CallChatListener) it.next()).onNewMessage(message);
        }
    }
}
