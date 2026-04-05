package ru.ok.android.webrtc;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public abstract class CidExtKt {
    public static final void update(ConversationIdProvider conversationIdProvider, String cid) {
        Intrinsics.checkNotNullParameter(conversationIdProvider, "<this>");
        Intrinsics.checkNotNullParameter(cid, "cid");
        if (conversationIdProvider instanceof ConversationIdProviderImpl) {
            ((ConversationIdProviderImpl) conversationIdProvider).setConversationId(cid);
        }
    }
}
