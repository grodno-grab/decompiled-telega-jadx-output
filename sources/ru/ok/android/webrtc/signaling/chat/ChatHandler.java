package ru.ok.android.webrtc.signaling.chat;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import ru.ok.android.webrtc.chat.message.InboundMessage;
import ru.ok.android.webrtc.listeners.proxy.ChatListenerProxy;

/* JADX INFO: loaded from: classes5.dex */
public final class ChatHandler {
    public final ChatListenerProxy a;
    public final ChatParser b;

    public ChatHandler(ChatListenerProxy chatListenerProxy, ChatParser parser) {
        Intrinsics.checkNotNullParameter(chatListenerProxy, "chatListenerProxy");
        Intrinsics.checkNotNullParameter(parser, "parser");
        this.a = chatListenerProxy;
        this.b = parser;
    }

    public final void handleChatMessageFromObject(JSONObject json) {
        Intrinsics.checkNotNullParameter(json, "json");
        InboundMessage chatMessageFromParent = this.b.parseChatMessageFromParent(json);
        if (chatMessageFromParent == null) {
            return;
        }
        this.a.onNewMessage(chatMessageFromParent);
    }
}
