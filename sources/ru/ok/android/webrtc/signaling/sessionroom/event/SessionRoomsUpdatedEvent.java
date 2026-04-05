package ru.ok.android.webrtc.signaling.sessionroom.event;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class SessionRoomsUpdatedEvent {
    public final List a;

    public SessionRoomsUpdatedEvent(List updates) {
        Intrinsics.checkNotNullParameter(updates, "updates");
        this.a = updates;
    }

    public final List getUpdates() {
        return this.a;
    }
}
