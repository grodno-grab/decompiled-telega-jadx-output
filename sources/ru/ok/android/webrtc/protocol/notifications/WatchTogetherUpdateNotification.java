package ru.ok.android.webrtc.protocol.notifications;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.protocol.RtcNotification;
import ru.ok.android.webrtc.watch_together.MovieStateUpdates;

/* JADX INFO: loaded from: classes5.dex */
public final class WatchTogetherUpdateNotification implements RtcNotification {
    public final MovieStateUpdates a;

    public WatchTogetherUpdateNotification(MovieStateUpdates updates) {
        Intrinsics.checkNotNullParameter(updates, "updates");
        this.a = updates;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof WatchTogetherUpdateNotification) && Intrinsics.areEqual(this.a, ((WatchTogetherUpdateNotification) obj).a);
    }

    public final MovieStateUpdates getUpdates() {
        return this.a;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public String toString() {
        return "WatchTogetherUpdateNotification(updates=" + this.a + ")";
    }
}
