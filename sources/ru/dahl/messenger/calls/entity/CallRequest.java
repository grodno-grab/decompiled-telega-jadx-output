package ru.dahl.messenger.calls.entity;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: compiled from: CallRequest.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class CallRequest {

    @SerializedName("chat_id")
    private final long chatId;

    @SerializedName("is_video")
    private final boolean isVideo;

    public static /* synthetic */ CallRequest copy$default(CallRequest callRequest, long j, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            j = callRequest.chatId;
        }
        if ((i & 2) != 0) {
            z = callRequest.isVideo;
        }
        return callRequest.copy(j, z);
    }

    public final long component1() {
        return this.chatId;
    }

    public final boolean component2() {
        return this.isVideo;
    }

    public final CallRequest copy(long j, boolean z) {
        return new CallRequest(j, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CallRequest)) {
            return false;
        }
        CallRequest callRequest = (CallRequest) obj;
        return this.chatId == callRequest.chatId && this.isVideo == callRequest.isVideo;
    }

    public int hashCode() {
        return (Long.hashCode(this.chatId) * 31) + Boolean.hashCode(this.isVideo);
    }

    public String toString() {
        return "CallRequest(chatId=" + this.chatId + ", isVideo=" + this.isVideo + ")";
    }

    public CallRequest(long j, boolean z) {
        this.chatId = j;
        this.isVideo = z;
    }

    public final long getChatId() {
        return this.chatId;
    }

    public final boolean isVideo() {
        return this.isVideo;
    }
}
