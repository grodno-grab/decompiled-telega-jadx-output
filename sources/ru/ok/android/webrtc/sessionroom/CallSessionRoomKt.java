package ru.ok.android.webrtc.sessionroom;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public abstract class CallSessionRoomKt {
    public static final SessionRoom toSessionRoom(CallSessionRoom callSessionRoom) {
        Intrinsics.checkNotNullParameter(callSessionRoom, "<this>");
        return new SessionRoom(callSessionRoom.getId(), callSessionRoom.getName(), callSessionRoom.isActive(), callSessionRoom.getParticipantCount(), callSessionRoom.getParticipantIds(), callSessionRoom.getPinnedParticipantId(), callSessionRoom.getTimeoutMs());
    }
}
