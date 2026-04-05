package ru.ok.android.webrtc.signaling.waitingroom;

import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okcalls.r3;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.chatroom.CallWaitingRoomEvent;
import ru.ok.android.webrtc.signaling.feedback.FeedbackParser;
import ru.ok.android.webrtc.signaling.participant.ParticipantsParser;

/* JADX INFO: loaded from: classes5.dex */
public final class WaitingRoomNotificationParser {
    public static final Companion Companion = new Companion(null);
    public final RTCLog a;
    public final FeedbackParser b;
    public final ParticipantsParser c;

    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public WaitingRoomNotificationParser(RTCLog logger, FeedbackParser feedbackParser, ParticipantsParser participantsParser) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(feedbackParser, "feedbackParser");
        Intrinsics.checkNotNullParameter(participantsParser, "participantsParser");
        this.a = logger;
        this.b = feedbackParser;
        this.c = participantsParser;
    }

    public final CallWaitingRoomEvent parseChatRoomUpdated(JSONObject notification) {
        List listEmptyList;
        List listEmptyList2;
        List listEmptyList3;
        List listEmptyList4;
        Intrinsics.checkNotNullParameter(notification, "notification");
        try {
            String string = notification.getString("eventType");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            int iOrdinal = r3.valueOf(string).ordinal();
            if (iOrdinal == 0) {
                int iOptInt = notification.optInt("totalCount");
                JSONArray jSONArrayOptJSONArray = notification.optJSONArray("addedParticipantIds");
                if (jSONArrayOptJSONArray == null || (listEmptyList = this.c.parseParticipantIds(jSONArrayOptJSONArray)) == null) {
                    listEmptyList = CollectionsKt.emptyList();
                }
                JSONArray jSONArrayOptJSONArray2 = notification.optJSONArray("removedParticipantIds");
                if (jSONArrayOptJSONArray2 == null || (listEmptyList2 = this.c.parseParticipantIds(jSONArrayOptJSONArray2)) == null) {
                    listEmptyList2 = CollectionsKt.emptyList();
                }
                return new CallWaitingRoomEvent.Attendee(iOptInt, listEmptyList, listEmptyList2);
            }
            if (iOrdinal != 1) {
                if (iOrdinal != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                if (!notification.has("feedback")) {
                    return null;
                }
                FeedbackParser feedbackParser = this.b;
                JSONObject jSONObject = notification.getJSONObject("feedback");
                Intrinsics.checkNotNullExpressionValue(jSONObject, "getJSONObject(...)");
                return new CallWaitingRoomEvent.Feedback(feedbackParser.parseFeedback(jSONObject));
            }
            int i = notification.getInt("totalCount");
            JSONArray jSONArrayOptJSONArray3 = notification.optJSONArray("addedParticipantIds");
            if (jSONArrayOptJSONArray3 == null || (listEmptyList3 = this.c.parseParticipantIds(jSONArrayOptJSONArray3)) == null) {
                listEmptyList3 = CollectionsKt.emptyList();
            }
            JSONArray jSONArrayOptJSONArray4 = notification.optJSONArray("removedParticipantIds");
            if (jSONArrayOptJSONArray4 == null || (listEmptyList4 = this.c.parseParticipantIds(jSONArrayOptJSONArray4)) == null) {
                listEmptyList4 = CollectionsKt.emptyList();
            }
            return new CallWaitingRoomEvent.HandUp(i, listEmptyList3, listEmptyList4);
        } catch (JSONException e) {
            this.a.logException("WaitingRoomNotificationParser", "Can't parse chat room notification", e);
            return null;
        }
    }

    public final CallWaitingRoomEvent.PromotionApproved parsePromotionApproved(JSONObject notification) {
        Intrinsics.checkNotNullParameter(notification, "notification");
        try {
            return new CallWaitingRoomEvent.PromotionApproved(!notification.optBoolean("disprove", false));
        } catch (JSONException e) {
            this.a.logException("WaitingRoomNotificationParser", "Can't parse promotion approved", e);
            return null;
        }
    }
}
