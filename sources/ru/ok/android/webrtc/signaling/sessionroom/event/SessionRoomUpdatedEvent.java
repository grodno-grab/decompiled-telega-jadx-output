package ru.ok.android.webrtc.signaling.sessionroom.event;

import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class SessionRoomUpdatedEvent {
    public final Set a;
    public final int b;
    public final SignalingSessionRoom c;
    public final boolean d;

    public SessionRoomUpdatedEvent(Set events, int i, SignalingSessionRoom signalingSessionRoom, boolean z) {
        Intrinsics.checkNotNullParameter(events, "events");
        this.a = events;
        this.b = i;
        this.c = signalingSessionRoom;
        this.d = z;
    }

    public final boolean getDeactivate() {
        return this.d;
    }

    public final Set getEvents() {
        return this.a;
    }

    public final SignalingSessionRoom getRoom() {
        return this.c;
    }

    public final int getRoomId() {
        return this.b;
    }
}
