package ru.ok.android.webrtc.listeners;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.sessionroom.SessionRoomId;
import ru.ok.android.webrtc.signaling.asr.CallAsrInfo;

/* JADX INFO: loaded from: classes5.dex */
public interface CallSessionRoomAsrRecordListener {

    public static final class SessionRoomAsrRecordState {
        public final CallAsrInfo a;
        public final SessionRoomId.Room b;

        public SessionRoomAsrRecordState(CallAsrInfo callAsrInfo, SessionRoomId.Room sessionRoomId) {
            Intrinsics.checkNotNullParameter(sessionRoomId, "sessionRoomId");
            this.a = callAsrInfo;
            this.b = sessionRoomId;
        }

        public final CallAsrInfo getCallAsrInfo() {
            return this.a;
        }

        public final SessionRoomId.Room getSessionRoomId() {
            return this.b;
        }
    }

    void onSessionRoomAsrRecordInfo(SessionRoomAsrRecordState sessionRoomAsrRecordState);
}
