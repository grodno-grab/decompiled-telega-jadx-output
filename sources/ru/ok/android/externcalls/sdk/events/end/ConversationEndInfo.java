package ru.ok.android.externcalls.sdk.events.end;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConversationEndInfo.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class ConversationEndInfo {
    private final ConversationEndReason reason;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ConversationEndInfo) && Intrinsics.areEqual(this.reason, ((ConversationEndInfo) obj).reason);
    }

    public int hashCode() {
        return this.reason.hashCode();
    }

    public String toString() {
        return "ConversationEndInfo(reason=" + this.reason + ")";
    }

    public ConversationEndInfo(ConversationEndReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.reason = reason;
    }

    public final ConversationEndReason getReason() {
        return this.reason;
    }
}
