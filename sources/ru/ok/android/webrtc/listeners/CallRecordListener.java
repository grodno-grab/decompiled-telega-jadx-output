package ru.ok.android.webrtc.listeners;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.participant.CallParticipant;
import ru.ok.android.webrtc.record.CallRecordDescription;
import ru.ok.android.webrtc.sessionroom.SessionRoomId;

/* JADX INFO: loaded from: classes5.dex */
public interface CallRecordListener {

    public static final class RecordErrorInfo {
        public final String a;

        public RecordErrorInfo(String error) {
            Intrinsics.checkNotNullParameter(error, "error");
            this.a = error;
        }

        public final String getError() {
            return this.a;
        }
    }

    public static final class RecordStartInfo {
        public final SessionRoomId a;
        public final CallRecordDescription b;

        public RecordStartInfo(SessionRoomId sessionRoomId, CallRecordDescription recordDescription) {
            Intrinsics.checkNotNullParameter(sessionRoomId, "sessionRoomId");
            Intrinsics.checkNotNullParameter(recordDescription, "recordDescription");
            this.a = sessionRoomId;
            this.b = recordDescription;
        }

        public final CallRecordDescription getRecordDescription() {
            return this.b;
        }

        public final SessionRoomId getSessionRoomId() {
            return this.a;
        }
    }

    public static final class RecordStopInfo {
        public final SessionRoomId a;
        public final CallParticipant.ParticipantId b;

        public RecordStopInfo(SessionRoomId sessionRoomId, CallParticipant.ParticipantId participantId) {
            Intrinsics.checkNotNullParameter(sessionRoomId, "sessionRoomId");
            this.a = sessionRoomId;
            this.b = participantId;
        }

        public final SessionRoomId getSessionRoomId() {
            return this.a;
        }

        public final CallParticipant.ParticipantId getStoppedBy() {
            return this.b;
        }
    }

    void onRecordStarted(RecordStartInfo recordStartInfo);

    void onRecordStopped(RecordStopInfo recordStopInfo);
}
