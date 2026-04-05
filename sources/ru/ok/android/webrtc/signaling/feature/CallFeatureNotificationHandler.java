package ru.ok.android.webrtc.signaling.feature;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import ru.ok.android.webrtc.CallEvents;
import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.features.CallFeature;
import ru.ok.android.webrtc.participant.CallParticipant;
import ru.ok.android.webrtc.signaling.feature.event.CallFeatureSetChangedEvent;
import ru.ok.android.webrtc.signaling.feature.event.CallFeaturesPerRoleChangedEvent;
import ru.ok.android.webrtc.signaling.roles.CallParticipantRolesParser;

/* JADX INFO: loaded from: classes5.dex */
public final class CallFeatureNotificationHandler {
    public final Function2 a;
    public final RTCLog b;
    public final CallFeatureParser c;
    public final CallParticipantRolesParser d;

    public CallFeatureNotificationHandler(Function2 eventSender, RTCLog rtcLog, CallFeatureParser callFeatureParser, CallParticipantRolesParser rolesParser) {
        Intrinsics.checkNotNullParameter(eventSender, "eventSender");
        Intrinsics.checkNotNullParameter(rtcLog, "rtcLog");
        Intrinsics.checkNotNullParameter(callFeatureParser, "callFeatureParser");
        Intrinsics.checkNotNullParameter(rolesParser, "rolesParser");
        this.a = eventSender;
        this.b = rtcLog;
        this.c = callFeatureParser;
        this.d = rolesParser;
    }

    public final LinkedHashSet a(JSONObject jSONObject) throws JSONException {
        JSONArray jSONArray = jSONObject.getJSONArray("features");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            String string = jSONArray.getString(i);
            CallFeatureParser callFeatureParser = this.c;
            Intrinsics.checkNotNull(string);
            CallFeature featureFromValue = callFeatureParser.getFeatureFromValue(string);
            if (featureFromValue != null) {
                linkedHashSet.add(featureFromValue);
            } else {
                this.b.log("CallFeatureNotificationHandler", "warning: unknown feature: " + string);
            }
        }
        return linkedHashSet;
    }

    public final Map b(JSONObject jSONObject) {
        Set setEmptySet;
        CallParticipant.Role role;
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("featuresPerRole");
        if (jSONObjectOptJSONObject == null) {
            return MapsKt.emptyMap();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            CallFeatureParser callFeatureParser = this.c;
            Intrinsics.checkNotNull(next);
            CallFeature featureFromValue = callFeatureParser.getFeatureFromValue(next);
            if (featureFromValue == null) {
                this.b.log("CallFeatureNotificationHandler", "warning: unknown feature: " + next);
            } else {
                JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray(next);
                if (jSONArrayOptJSONArray == null) {
                    setEmptySet = SetsKt.emptySet();
                } else {
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    int length = jSONArrayOptJSONArray.length();
                    for (int i = 0; i < length; i++) {
                        String strOptString = jSONArrayOptJSONArray.optString(i);
                        if (strOptString != null && (role = this.d.parseRole(strOptString)) != null) {
                            linkedHashSet.add(role);
                        }
                    }
                    setEmptySet = linkedHashSet;
                }
                linkedHashMap.put(featureFromValue, setEmptySet);
            }
        }
        return linkedHashMap;
    }

    public final void onFeatureSetChanged(JSONObject notification) {
        Intrinsics.checkNotNullParameter(notification, "notification");
        try {
            this.a.invoke(CallEvents.FEATURE_SET_CHANGED, new CallFeatureSetChangedEvent(a(notification)));
        } catch (JSONException e) {
            this.b.logException("CallFeatureNotificationHandler", "feature set changed notification parsing error", e);
        }
    }

    public final void onFeaturesPerRoleChanged(JSONObject notification) {
        Intrinsics.checkNotNullParameter(notification, "notification");
        try {
            this.a.invoke(CallEvents.FEATURES_PER_ROLE_CHANGED, new CallFeaturesPerRoleChangedEvent(b(notification)));
        } catch (JSONException e) {
            this.b.logException("CallFeatureNotificationHandler", "features per role changed notification parsing error", e);
        }
    }
}
