package ru.ok.android.webrtc.signaling.record.event;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.sessionroom.SessionRoomId;

/* JADX INFO: loaded from: classes5.dex */
public final class SignalingRecordStartEvent {
    public final SignalingRecordInfo a;
    public final SessionRoomId b;

    public SignalingRecordStartEvent(SignalingRecordInfo recordInfo, SessionRoomId sessionRoomId) {
        Intrinsics.checkNotNullParameter(recordInfo, "recordInfo");
        Intrinsics.checkNotNullParameter(sessionRoomId, "sessionRoomId");
        this.a = recordInfo;
        this.b = sessionRoomId;
    }

    public final SignalingRecordInfo getRecordInfo() {
        return this.a;
    }

    public final SessionRoomId getSessionRoomId() {
        return this.b;
    }
}
