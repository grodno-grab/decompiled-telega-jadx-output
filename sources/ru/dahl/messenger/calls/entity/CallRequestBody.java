package ru.dahl.messenger.calls.entity;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CallRequestBody.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class CallRequestBody {

    @SerializedName("chat_id")
    private final long chatId;

    @SerializedName("conversation_id")
    private final String conversationId;

    @SerializedName("is_video")
    private final boolean isVideo;

    @SerializedName("recipient_id")
    private final Long recipientId;

    public static /* synthetic */ CallRequestBody copy$default(CallRequestBody callRequestBody, long j, Long l, String str, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            j = callRequestBody.chatId;
        }
        long j2 = j;
        if ((i & 2) != 0) {
            l = callRequestBody.recipientId;
        }
        Long l2 = l;
        if ((i & 4) != 0) {
            str = callRequestBody.conversationId;
        }
        String str2 = str;
        if ((i & 8) != 0) {
            z = callRequestBody.isVideo;
        }
        return callRequestBody.copy(j2, l2, str2, z);
    }

    public final long component1() {
        return this.chatId;
    }

    public final Long component2() {
        return this.recipientId;
    }

    public final String component3() {
        return this.conversationId;
    }

    public final boolean component4() {
        return this.isVideo;
    }

    public final CallRequestBody copy(long j, Long l, String str, boolean z) {
        return new CallRequestBody(j, l, str, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CallRequestBody)) {
            return false;
        }
        CallRequestBody callRequestBody = (CallRequestBody) obj;
        return this.chatId == callRequestBody.chatId && Intrinsics.areEqual(this.recipientId, callRequestBody.recipientId) && Intrinsics.areEqual(this.conversationId, callRequestBody.conversationId) && this.isVideo == callRequestBody.isVideo;
    }

    public int hashCode() {
        int iHashCode = Long.hashCode(this.chatId) * 31;
        Long l = this.recipientId;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        String str = this.conversationId;
        return ((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31) + Boolean.hashCode(this.isVideo);
    }

    public String toString() {
        return "CallRequestBody(chatId=" + this.chatId + ", recipientId=" + this.recipientId + ", conversationId=" + this.conversationId + ", isVideo=" + this.isVideo + ")";
    }

    public CallRequestBody(long j, Long l, String str, boolean z) {
        this.chatId = j;
        this.recipientId = l;
        this.conversationId = str;
        this.isVideo = z;
    }

    public /* synthetic */ CallRequestBody(long j, Long l, String str, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, (i & 2) != 0 ? null : l, (i & 4) != 0 ? null : str, z);
    }

    public final long getChatId() {
        return this.chatId;
    }

    public final Long getRecipientId() {
        return this.recipientId;
    }

    public final String getConversationId() {
        return this.conversationId;
    }

    public final boolean isVideo() {
        return this.isVideo;
    }
}
