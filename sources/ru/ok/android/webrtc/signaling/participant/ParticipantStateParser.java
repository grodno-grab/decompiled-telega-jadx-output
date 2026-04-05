package ru.ok.android.webrtc.signaling.participant;

import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.participant.CallParticipant;
import ru.ok.android.webrtc.signaling.api.SignalingProtocol;

/* JADX INFO: loaded from: classes5.dex */
public final class ParticipantStateParser {
    public final RTCLog a;

    public ParticipantStateParser(RTCLog logger) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.a = logger;
    }

    public final List a(JSONArray jSONArray) {
        CallParticipant.ParticipantState participantStateA;
        int length = jSONArray.length();
        ArrayList arrayList = new ArrayList(length);
        for (int i = 0; i < length; i++) {
            try {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                CallParticipant.ParticipantId participantIdFromStringValue = CallParticipant.ParticipantId.fromStringValue(jSONObject.getString("id"));
                Intrinsics.checkNotNullExpressionValue(participantIdFromStringValue, "fromStringValue(...)");
                Intrinsics.checkNotNull(jSONObject);
                participantStateA = a(participantIdFromStringValue, jSONObject);
            } catch (JSONException e) {
                this.a.logException("ParticipantStateParser", "Can't parse one state with index=" + i + " from participantList=" + jSONArray, e);
                participantStateA = null;
            }
            arrayList.add(participantStateA);
        }
        return CollectionsKt.filterNotNull(arrayList);
    }

    public final List parseParticipantListState(JSONObject participantList) {
        Intrinsics.checkNotNullParameter(participantList, "participantList");
        try {
            JSONArray jSONArray = participantList.getJSONArray("participants");
            Intrinsics.checkNotNullExpressionValue(jSONArray, "getJSONArray(...)");
            return a(jSONArray);
        } catch (JSONException e) {
            this.a.logException("ParticipantStateParser", "Can't parse state from participantList " + participantList, e);
            return CollectionsKt.emptyList();
        }
    }

    public final CallParticipant.ParticipantState parseParticipantState(JSONObject participant) {
        Intrinsics.checkNotNullParameter(participant, "participant");
        try {
            CallParticipant.ParticipantId participantIdExtractParticipantIdFromAny = SignalingProtocol.extractParticipantIdFromAny(participant);
            if (participantIdExtractParticipantIdFromAny.id == 0) {
                participantIdExtractParticipantIdFromAny = SignalingProtocol.extractParticipantIdFromParticipant(participant);
            }
            Intrinsics.checkNotNull(participantIdExtractParticipantIdFromAny);
            return a(participantIdExtractParticipantIdFromAny, participant);
        } catch (JSONException e) {
            this.a.logException("ParticipantStateParser", "Can't parse state from " + participant, e);
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.util.HashMap] */
    public static CallParticipant.ParticipantState a(CallParticipant.ParticipantId participantId, JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        ?? EmptyMap;
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("participantState");
        CallParticipant.ParticipantState participantState = new CallParticipant.ParticipantState(participantId);
        if (jSONObjectOptJSONObject2 == null) {
            participantState.add("hand", CommonUrlParts.Values.FALSE_INTEGER, 0L);
            return participantState;
        }
        JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("state");
        if (jSONObjectOptJSONObject3 == null || (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("stateUpdateTs")) == null) {
            return null;
        }
        Iterator<String> itKeys = jSONObjectOptJSONObject3.keys();
        if (itKeys.hasNext()) {
            EmptyMap = new HashMap(jSONObjectOptJSONObject3.length());
            do {
                String next = itKeys.next();
                EmptyMap.put(next, jSONObjectOptJSONObject3.optString(next));
            } while (itKeys.hasNext());
        } else {
            EmptyMap = MapsKt.emptyMap();
        }
        Iterator<String> itKeys2 = jSONObjectOptJSONObject.keys();
        if (itKeys2.hasNext()) {
            do {
                String next2 = itKeys2.next();
                String str = (String) EmptyMap.get(next2);
                if (str != null) {
                    long jOptLong = jSONObjectOptJSONObject.optLong(next2);
                    Intrinsics.checkNotNull(next2);
                    participantState.add(next2, str, jOptLong);
                }
            } while (itKeys2.hasNext());
        }
        return participantState;
    }
}
