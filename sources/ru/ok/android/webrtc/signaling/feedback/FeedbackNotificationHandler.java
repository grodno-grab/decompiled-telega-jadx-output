package ru.ok.android.webrtc.signaling.feedback;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.listeners.CallFeedbackListener;
import ru.ok.android.webrtc.listeners.proxy.FeedbackListenerProxy;
import ru.ok.android.webrtc.signaling.sessionroom.SessionRoomCommonParser;

/* JADX INFO: loaded from: classes5.dex */
public final class FeedbackNotificationHandler {
    public final RTCLog a;
    public final FeedbackParser b;
    public final SessionRoomCommonParser c;
    public final FeedbackListenerProxy d;

    public FeedbackNotificationHandler(RTCLog rtcLog, FeedbackParser feedbackParser, SessionRoomCommonParser sessionRoomCommonParser, FeedbackListenerProxy feedbackListenerProxy) {
        Intrinsics.checkNotNullParameter(rtcLog, "rtcLog");
        Intrinsics.checkNotNullParameter(feedbackParser, "feedbackParser");
        Intrinsics.checkNotNullParameter(sessionRoomCommonParser, "sessionRoomCommonParser");
        Intrinsics.checkNotNullParameter(feedbackListenerProxy, "feedbackListenerProxy");
        this.a = rtcLog;
        this.b = feedbackParser;
        this.c = sessionRoomCommonParser;
        this.d = feedbackListenerProxy;
    }

    public final void handleFeedbackUpdated(JSONObject notification) {
        Intrinsics.checkNotNullParameter(notification, "notification");
        try {
            JSONArray jSONArrayOptJSONArray = notification.optJSONArray("feedback");
            if (jSONArrayOptJSONArray == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject = jSONArrayOptJSONArray.getJSONObject(i);
                if (jSONObject != null) {
                    arrayList.add(this.b.parseFeedback(jSONObject));
                }
            }
            this.d.onFeedback(new CallFeedbackListener.Feedback(this.c.parseRoomIdUnsafe(notification), arrayList));
        } catch (JSONException e) {
            this.a.logException("FeedbackNotificationHandler", "Can't parse feedback", e);
        }
    }
}
