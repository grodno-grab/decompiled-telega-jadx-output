package ru.ok.android.webrtc.signaling.feedback;

import java.util.ArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;
import ru.ok.android.webrtc.feedback.CallFeedback;
import ru.ok.android.webrtc.participant.CallParticipant;

/* JADX INFO: loaded from: classes5.dex */
public final class FeedbackParser {
    public final CallFeedback parseFeedback(JSONObject json) {
        String strOptString;
        CallParticipant.ParticipantId participantIdFromStringValueSafe;
        Intrinsics.checkNotNullParameter(json, "json");
        String strOptString2 = json.optString("key");
        int i = 0;
        int iOptInt = json.optInt("totalCount", 0);
        JSONArray jSONArrayOptJSONArray = json.optJSONArray("items");
        if (jSONArrayOptJSONArray == null) {
            Intrinsics.checkNotNull(strOptString2);
            return new CallFeedback(iOptInt, strOptString2, CollectionsKt.emptyList());
        }
        ArrayList arrayList = new ArrayList();
        int length = jSONArrayOptJSONArray.length();
        if (length >= 0) {
            while (true) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null && (strOptString = jSONObjectOptJSONObject.optString("participantId")) != null && (participantIdFromStringValueSafe = CallParticipant.ParticipantId.fromStringValueSafe(strOptString)) != null) {
                    arrayList.add(participantIdFromStringValueSafe);
                }
                if (i == length) {
                    break;
                }
                i++;
            }
        }
        Intrinsics.checkNotNull(strOptString2);
        return new CallFeedback(iOptInt, strOptString2, arrayList);
    }
}
