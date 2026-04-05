package ru.ok.android.webrtc.listeners;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.sessionroom.SessionRoomId;
import ru.ok.android.webrtc.signaling.record.event.SignalingRecordInfo;

/* JADX INFO: loaded from: classes5.dex */
public interface CallSessionRoomRecordInfoListener {

    public static final class SessionRoomRecordInfoState {
        public final SignalingRecordInfo a;
        public final SessionRoomId.Room b;

        public SessionRoomRecordInfoState(SignalingRecordInfo signalingRecordInfo, SessionRoomId.Room sessionRoomId) {
            Intrinsics.checkNotNullParameter(sessionRoomId, "sessionRoomId");
            this.a = signalingRecordInfo;
            this.b = sessionRoomId;
        }

        public final SignalingRecordInfo getRecordInfo() {
            return this.a;
        }

        public final SessionRoomId.Room getSessionRoomId() {
            return this.b;
        }
    }

    void onSessionRoomRecordInfo(SessionRoomRecordInfoState sessionRoomRecordInfoState);
}
