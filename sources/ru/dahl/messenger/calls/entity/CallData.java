package ru.dahl.messenger.calls.entity;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import ru.dahl.messenger.utils.TelegaPushHandler;

/* JADX INFO: compiled from: CallData.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class CallData {

    @SerializedName(TelegaPushHandler.KEY_CALL_ID)
    private final String callId;

    @SerializedName("chat_id")
    private final long chatId;

    @SerializedName("creator_user")
    private final long creatorUser;

    @SerializedName("join_link")
    private final String joinLink;

    @SerializedName("participants")
    private final List<CallParticipant> participants;

    @SerializedName("started_at")
    private final String startedAt;

    public final String component1() {
        return this.callId;
    }

    public final long component2() {
        return this.chatId;
    }

    public final String component3() {
        return this.joinLink;
    }

    public final long component4() {
        return this.creatorUser;
    }

    public final String component5() {
        return this.startedAt;
    }

    public final List<CallParticipant> component6() {
        return this.participants;
    }

    public final CallData copy(String callId, long j, String joinLink, long j2, String startedAt, List<CallParticipant> participants) {
        Intrinsics.checkNotNullParameter(callId, "callId");
        Intrinsics.checkNotNullParameter(joinLink, "joinLink");
        Intrinsics.checkNotNullParameter(startedAt, "startedAt");
        Intrinsics.checkNotNullParameter(participants, "participants");
        return new CallData(callId, j, joinLink, j2, startedAt, participants);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CallData)) {
            return false;
        }
        CallData callData = (CallData) obj;
        return Intrinsics.areEqual(this.callId, callData.callId) && this.chatId == callData.chatId && Intrinsics.areEqual(this.joinLink, callData.joinLink) && this.creatorUser == callData.creatorUser && Intrinsics.areEqual(this.startedAt, callData.startedAt) && Intrinsics.areEqual(this.participants, callData.participants);
    }

    public int hashCode() {
        return (((((((((this.callId.hashCode() * 31) + Long.hashCode(this.chatId)) * 31) + this.joinLink.hashCode()) * 31) + Long.hashCode(this.creatorUser)) * 31) + this.startedAt.hashCode()) * 31) + this.participants.hashCode();
    }

    public String toString() {
        return "CallData(callId=" + this.callId + ", chatId=" + this.chatId + ", joinLink=" + this.joinLink + ", creatorUser=" + this.creatorUser + ", startedAt=" + this.startedAt + ", participants=" + this.participants + ")";
    }

    public CallData(String callId, long j, String joinLink, long j2, String startedAt, List<CallParticipant> participants) {
        Intrinsics.checkNotNullParameter(callId, "callId");
        Intrinsics.checkNotNullParameter(joinLink, "joinLink");
        Intrinsics.checkNotNullParameter(startedAt, "startedAt");
        Intrinsics.checkNotNullParameter(participants, "participants");
        this.callId = callId;
        this.chatId = j;
        this.joinLink = joinLink;
        this.creatorUser = j2;
        this.startedAt = startedAt;
        this.participants = participants;
    }

    public final String getCallId() {
        return this.callId;
    }

    public final long getChatId() {
        return this.chatId;
    }

    public final String getJoinLink() {
        return this.joinLink;
    }

    public final long getCreatorUser() {
        return this.creatorUser;
    }

    public final String getStartedAt() {
        return this.startedAt;
    }

    public final List<CallParticipant> getParticipants() {
        return this.participants;
    }
}
