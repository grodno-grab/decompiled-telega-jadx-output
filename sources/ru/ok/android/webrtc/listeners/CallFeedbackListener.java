package ru.ok.android.webrtc.listeners;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.sessionroom.SessionRoomId;

/* JADX INFO: loaded from: classes5.dex */
public interface CallFeedbackListener {

    public static final class Feedback {
        public final SessionRoomId a;
        public final List b;

        public Feedback(SessionRoomId roomId, List feedbacks) {
            Intrinsics.checkNotNullParameter(roomId, "roomId");
            Intrinsics.checkNotNullParameter(feedbacks, "feedbacks");
            this.a = roomId;
            this.b = feedbacks;
        }

        public final List getFeedbacks() {
            return this.b;
        }

        public final SessionRoomId getRoomId() {
            return this.a;
        }
    }

    void onFeedback(Feedback feedback);
}
