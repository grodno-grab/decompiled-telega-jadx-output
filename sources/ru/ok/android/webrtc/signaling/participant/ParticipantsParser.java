package ru.ok.android.webrtc.signaling.participant;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.participant.CallParticipant;

/* JADX INFO: loaded from: classes5.dex */
public final class ParticipantsParser {
    public final RTCLog a;

    public ParticipantsParser(RTCLog logger) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.a = logger;
    }

    public final CallParticipant.ParticipantId a(JSONObject jSONObject) {
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("GRID");
            if (jSONObjectOptJSONObject == null) {
                return null;
            }
            return CallParticipant.ParticipantId.fromStringValue(jSONObjectOptJSONObject.getString("id"));
        } catch (JSONException e) {
            this.a.logException("ParticipantParser", "Can't parse id from " + jSONObject, e);
            return null;
        }
    }

    public final List parseParticipantIds(JSONArray array) throws JSONException {
        Intrinsics.checkNotNullParameter(array, "array");
        ArrayList arrayList = new ArrayList();
        int length = array.length();
        for (int i = 0; i < length; i++) {
            String string = array.getString(i);
            try {
                CallParticipant.ParticipantId participantIdFromStringValue = CallParticipant.ParticipantId.fromStringValue(string);
                Intrinsics.checkNotNullExpressionValue(participantIdFromStringValue, "fromStringValue(...)");
                arrayList.add(participantIdFromStringValue);
            } catch (Throwable th) {
                this.a.logException("ParticipantParser", "Can't parse id " + string, th);
            }
        }
        return arrayList;
    }

    public final List parseParticipantIdsFromMarkers(JSONArray array) throws JSONException {
        Intrinsics.checkNotNullParameter(array, "array");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int length = array.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObject = array.getJSONObject(i);
            Intrinsics.checkNotNullExpressionValue(jSONObject, "getJSONObject(...)");
            CallParticipant.ParticipantId participantIdA = a(jSONObject);
            if (participantIdA != null) {
                linkedHashSet.add(participantIdA);
            }
        }
        return CollectionsKt.toList(linkedHashSet);
    }
}
