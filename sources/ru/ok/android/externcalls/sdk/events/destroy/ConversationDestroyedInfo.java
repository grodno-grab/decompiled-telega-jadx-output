package ru.ok.android.externcalls.sdk.events.destroy;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.sdk.events.end.ConversationEndReason;

/* JADX INFO: compiled from: ConversationDestroyedInfo.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class ConversationDestroyedInfo {
    private final ConversationEndReason reason;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ConversationDestroyedInfo) && Intrinsics.areEqual(this.reason, ((ConversationDestroyedInfo) obj).reason);
    }

    public int hashCode() {
        return this.reason.hashCode();
    }

    public String toString() {
        return "ConversationDestroyedInfo(reason=" + this.reason + ")";
    }

    public ConversationDestroyedInfo(ConversationEndReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.reason = reason;
    }
}
