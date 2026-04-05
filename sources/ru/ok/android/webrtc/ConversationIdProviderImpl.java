package ru.ok.android.webrtc;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class ConversationIdProviderImpl implements ConversationIdProvider {
    public String a;

    public ConversationIdProviderImpl(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        this.a = conversationId;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ConversationIdProviderImpl) && Intrinsics.areEqual(this.a, ((ConversationIdProviderImpl) obj).a);
    }

    @Override // ru.ok.android.webrtc.ConversationIdProvider
    public String getConversationId() {
        return this.a;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public void setConversationId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.a = str;
    }

    public String toString() {
        return "ConversationIdProviderImpl(conversationId=" + this.a + ")";
    }
}
