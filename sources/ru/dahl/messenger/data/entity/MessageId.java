package ru.dahl.messenger.data.entity;

/* JADX INFO: compiled from: MessageId.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class MessageId {
    private final int mId;
    private final long uId;

    public static /* synthetic */ MessageId copy$default(MessageId messageId, long j, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j = messageId.uId;
        }
        if ((i2 & 2) != 0) {
            i = messageId.mId;
        }
        return messageId.copy(j, i);
    }

    public final long component1() {
        return this.uId;
    }

    public final int component2() {
        return this.mId;
    }

    public final MessageId copy(long j, int i) {
        return new MessageId(j, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MessageId)) {
            return false;
        }
        MessageId messageId = (MessageId) obj;
        return this.uId == messageId.uId && this.mId == messageId.mId;
    }

    public int hashCode() {
        return (Long.hashCode(this.uId) * 31) + Integer.hashCode(this.mId);
    }

    public String toString() {
        return "MessageId(uId=" + this.uId + ", mId=" + this.mId + ")";
    }

    public MessageId(long j, int i) {
        this.uId = j;
        this.mId = i;
    }

    public final long getUId() {
        return this.uId;
    }

    public final int getMId() {
        return this.mId;
    }
}
