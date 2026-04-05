package ru.ok.android.webrtc.signaling.api;

import android.text.TextUtils;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.messenger.ImageLoader;
import org.webrtc.IceCandidate;
import org.webrtc.SessionDescription;
import ru.dahl.messenger.utils.Tracker;
import ru.ok.android.webrtc.MutableMediaSettings;
import ru.ok.android.webrtc.PeerConnectionClient$$ExternalSyntheticBackport0;
import ru.ok.android.webrtc.PeerVideoSettings;
import ru.ok.android.webrtc.PeerVideoSettingsBitrateTable;
import ru.ok.android.webrtc.layout.internal.ServerDisplayLayoutItem;
import ru.ok.android.webrtc.media_options.MediaOption;
import ru.ok.android.webrtc.media_options.MediaOptionState;
import ru.ok.android.webrtc.participant.CallExternalId;
import ru.ok.android.webrtc.participant.CallParticipant;
import ru.ok.android.webrtc.participant.Peer;
import ru.ok.android.webrtc.participant.movie.MovieId;
import ru.ok.android.webrtc.participant.waiting.CallWaitingParticipantId;
import ru.ok.android.webrtc.signaling.command.GenericCommand;
import ru.ok.android.webrtc.signaling.command.SignalingCommand;
import ru.ok.android.webrtc.signaling.command.SignalingCommandChangeMediaSettings;
import ru.ok.android.webrtc.signaling.media_settings.SignalingMediaSettings;
import ru.ok.android.webrtc.utils.HangupInfo;
import ru.ok.android.webrtc.utils.MiscHelper;
import ru.ok.android.webrtc.videotracks.CallVideoTrackParticipantKey;
import ru.ok.android.webrtc.videotracks.VideoTrackType;

/* JADX INFO: loaded from: classes5.dex */
public abstract class SignalingProtocol {
    public static GenericCommand a(JSONObject jSONObject, Boolean bool, boolean z) throws JSONException {
        if (bool != null && bool.booleanValue()) {
            jSONObject.put("unban", true);
        }
        if (z) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("show_chat_history", true);
            jSONObject.put("payload", jSONObject2.toString());
        }
        return a("add-participant", jSONObject);
    }

    public static SignalingCommand createAcceptCallCommand(SignalingMediaSettings signalingMediaSettings) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("command", "accept-call");
            jSONObject.put("mediaSettings", createMediaSettingsParams(signalingMediaSettings, false, false));
            return new GenericCommand(jSONObject);
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }

    public static SignalingCommand createAddParticipants(Collection collection, Boolean bool, boolean z) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            CallParticipant.ParticipantId participantId = (CallParticipant.ParticipantId) it.next();
            jSONArray.put(participantId.type.toString() + participantId.id);
        }
        jSONObject.put("participantIds", jSONArray);
        return a(jSONObject, bool, z);
    }

    public static SignalingCommand createAddParticipantsExtIds(Collection collection, Boolean bool, boolean z) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            jSONArray.put(((CallExternalId) it.next()).getId());
        }
        jSONObject.put("externalIds", jSONArray);
        return a(jSONObject, bool, z);
    }

    public static SignalingCommand createChangeMediaSettingsCommand(SignalingMediaSettings signalingMediaSettings, boolean z, boolean z2) {
        return new SignalingCommandChangeMediaSettings(signalingMediaSettings, z, z2);
    }

    public static SignalingCommand createChangeParticipantState(Map map, CallParticipant.ParticipantId participantId) {
        try {
            GenericCommand genericCommandPut = a("change-participant-state", null).put("participantState", new JSONObject().put("state", new JSONObject(map)));
            if (participantId == null) {
                return genericCommandPut;
            }
            genericCommandPut.put("participantId", participantId.toStringValue());
            return genericCommandPut;
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }

    public static SignalingCommand createCustomData(CallParticipant.ParticipantId participantId, JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("participantId", participantId.id);
            jSONObject2.put("participantType", participantId.type.name());
            jSONObject2.put("deviceIdx", participantId.deviceIndex);
            jSONObject2.put("data", jSONObject);
            return a("custom-data", jSONObject2);
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }

    public static CallExternalId createExternalIdFromParent(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            int iOptInt = jSONObject.optInt("deviceIdx", 0);
            if (jSONObject.has("decorativeExternalParticipantId")) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("decorativeExternalParticipantId");
                if (jSONObject2 == null) {
                    return null;
                }
                String string = jSONObject2.getString("id");
                String lowerCase = jSONObject2.getString(Tracker.InviteAnalyticsConstants.PARAM_TYPE).toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                return new CallExternalId(string, !lowerCase.equals("anonym") ? !lowerCase.equals("vk") ? CallExternalId.Type.UNKNOWN : CallExternalId.Type.VK : CallExternalId.Type.ANONYM, iOptInt);
            }
            JSONObject jSONObject3 = jSONObject.getJSONObject("externalId");
            if (jSONObject3 == null) {
                return null;
            }
            String string2 = jSONObject3.getString("id");
            String lowerCase2 = jSONObject3.getString(Tracker.InviteAnalyticsConstants.PARAM_TYPE).toLowerCase(Locale.ROOT);
            lowerCase2.getClass();
            return new CallExternalId(string2, !lowerCase2.equals("anonym") ? !lowerCase2.equals("vk") ? CallExternalId.Type.UNKNOWN : CallExternalId.Type.VK : CallExternalId.Type.ANONYM, iOptInt);
        } catch (JSONException unused) {
            return null;
        }
    }

    public static IceCandidate createIceCandidate(JSONObject jSONObject) {
        if (jSONObject != null) {
            return new IceCandidate(jSONObject.getString("sdpMid"), jSONObject.getInt("sdpMLineIndex"), jSONObject.getString("candidate"));
        }
        return null;
    }

    public static List createIceCandidates(JSONArray jSONArray) {
        if (jSONArray == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(jSONArray.length());
        for (int i = 0; i < jSONArray.length(); i++) {
            arrayList.add(createIceCandidate(jSONArray.getJSONObject(i)));
        }
        return arrayList;
    }

    public static JSONObject createJsonIceCandidateParams(CallParticipant.ParticipantId participantId, IceCandidate iceCandidate) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("candidate", MiscHelper.secureIceCandidateSdpString(iceCandidate));
        jSONObject.put("sdpMid", iceCandidate.sdpMid);
        jSONObject.put("sdpMLineIndex", iceCandidate.sdpMLineIndex);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("candidate", jSONObject);
        JSONObject jSONObject3 = new JSONObject();
        a(participantId, jSONObject3, true);
        jSONObject3.put("data", jSONObject2);
        return jSONObject3;
    }

    public static JSONObject createJsonOfferAnswer(CallParticipant.ParticipantId participantId, SessionDescription sessionDescription, boolean z) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        a(participantId, jSONObject, true);
        jSONObject.put("data", createJsonWithSdp(sessionDescription, z));
        return jSONObject;
    }

    public static JSONObject createJsonRemovedIceCandidatesParams(CallParticipant.ParticipantId participantId, IceCandidate[] iceCandidateArr) throws JSONException {
        JSONArray jSONArray = new JSONArray();
        for (IceCandidate iceCandidate : iceCandidateArr) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("candidate", MiscHelper.secureIceCandidateSdpString(iceCandidate));
            jSONObject.put("sdpMid", iceCandidate.sdpMid);
            jSONObject.put("sdpMLineIndex", iceCandidate.sdpMLineIndex);
            jSONArray.put(jSONObject);
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("candidates-removed", jSONArray);
        JSONObject jSONObject3 = new JSONObject();
        a(participantId, jSONObject3, true);
        jSONObject3.put("data", jSONObject2);
        return jSONObject3;
    }

    public static JSONObject createJsonSdpDescription(SessionDescription sessionDescription) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (sessionDescription != null) {
            jSONObject.put("description", sessionDescription.description);
        }
        return jSONObject;
    }

    public static JSONObject createJsonWithSdp(SessionDescription sessionDescription, boolean z) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(Tracker.InviteAnalyticsConstants.PARAM_TYPE, sessionDescription.type.canonicalForm());
        jSONObject.put("sdp", sessionDescription.description);
        if (sessionDescription.type.equals(SessionDescription.Type.OFFER) && z) {
            jSONObject.put("p2pRelay", "true");
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("sdp", jSONObject);
        return jSONObject2;
    }

    public static MediaOptionState createMediaOptionState(String str) {
        if (str == null) {
            return null;
        }
        if (str.equals("UNMUTE")) {
            return MediaOptionState.UNMUTED;
        }
        if (str.equals("MUTE")) {
            return MediaOptionState.UNMUTED_BUT_MUTED_ONCE;
        }
        if (str.equals("MUTE_PERMANENT")) {
            return MediaOptionState.MUTED_PERMANENT;
        }
        return null;
    }

    public static Map createMediaOptionStates(JSONObject jSONObject, String str) {
        HashMap map = new HashMap();
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(str);
        if (jSONObjectOptJSONObject != null) {
            map.put(MediaOption.AUDIO, createMediaOptionState(jSONObjectOptJSONObject.optString("AUDIO")));
            map.put(MediaOption.VIDEO, createMediaOptionState(jSONObjectOptJSONObject.optString("VIDEO")));
            map.put(MediaOption.SCREEN_SHARING, createMediaOptionState(jSONObjectOptJSONObject.optString("SCREEN_SHARING")));
            map.put(MediaOption.MOVIE_SHARING, createMediaOptionState(jSONObjectOptJSONObject.optString("MOVIE_SHARING")));
        }
        return map;
    }

    public static MutableMediaSettings createMediaSettings(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        return new MutableMediaSettings(jSONObject.optBoolean("isAudioEnabled", false), jSONObject.optBoolean("isVideoEnabled", false), jSONObject.optBoolean("isScreenSharingEnabled", false), jSONObject.optBoolean("isAnimojiEnabled", false));
    }

    public static MutableMediaSettings createMediaSettingsFromParent(JSONObject jSONObject) {
        return createMediaSettings(jSONObject.optJSONObject("mediaSettings"));
    }

    public static JSONObject createMediaSettingsParams(SignalingMediaSettings signalingMediaSettings, boolean z, boolean z2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("isVideoEnabled", signalingMediaSettings.isVideoEnabled());
            jSONObject.put("isAudioEnabled", signalingMediaSettings.isAudioEnabled());
            jSONObject.put("isScreenSharingEnabled", signalingMediaSettings.isScreenSharingEnabled());
            jSONObject.put("isAnimojiEnabled", signalingMediaSettings.isAnimojiEnabled());
            if (z) {
                jSONObject.put("isFastScreenSharingEnabled", signalingMediaSettings.isFastScreenSharingEnabled());
            }
            if (z2) {
                jSONObject.put("isAudioSharingEnabled", signalingMediaSettings.isAudioSharingEnabled());
            }
            return jSONObject;
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }

    public static Peer createPeerFromParent(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("peerId");
        if (jSONObjectOptJSONObject != null) {
            return new Peer(jSONObjectOptJSONObject.getString("id"));
        }
        return null;
    }

    public static SignalingCommand createRemoveMovieCommand(long j) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("command", "remove-movie");
        jSONObject.put("movieId", j);
        return new GenericCommand(jSONObject);
    }

    public static SignalingCommand createRequestAcceptProducer(SessionDescription sessionDescription, Set set, String str) throws JSONException {
        JSONObject jSONObjectCreateJsonSdpDescription = createJsonSdpDescription(sessionDescription);
        if (!set.isEmpty()) {
            jSONObjectCreateJsonSdpDescription.put("ssrcs", new JSONArray((Collection) set));
        }
        if (str != null && !PeerConnectionClient$$ExternalSyntheticBackport0.m(str)) {
            jSONObjectCreateJsonSdpDescription.put("sessionId", str);
        }
        return a("accept-producer", jSONObjectCreateJsonSdpDescription);
    }

    public static SignalingCommand createRequestAllocConsumer(SessionDescription sessionDescription, int i, Integer num, int i2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, int i3, boolean z7, int i4, boolean z8, boolean z9, boolean z10) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("maxH264Decoders", i);
        if (num != null) {
            jSONObject.put("estimatedPerformanceIndex", num);
        }
        jSONObject.put("producerNotificationDataChannelVersion", 7);
        jSONObject.put("producerCommandDataChannelVersion", i2);
        jSONObject.put("audioMix", true);
        jSONObject.put("consumerUpdate", z);
        jSONObject.put("onDemandTracks", z2);
        jSONObject.put("singleSession", true);
        jSONObject.put("unifiedPlan", true);
        jSONObject.put("fastScreenShare", true);
        if (z3) {
            jSONObject.put("producerScreenDataChannelVersion", 1);
        }
        if (z4) {
            jSONObject.put("consumerScreenDataChannelVersion", 1);
        }
        if (z6) {
            jSONObject.put("animojiDataChannelVersion", i3);
        }
        if (z7) {
            jSONObject.put("animojiBackendRender", true);
        }
        if (z8) {
            jSONObject.put("asrDataChannelVersion", 1);
        }
        if (z9) {
            jSONObject.put("consumerFastScreenShare", true);
        }
        jSONObject.put("consumerFastScreenShareQualityOnDemand", true);
        if (z10) {
            jSONObject.put("audioShare", true);
        }
        jSONObject.put("red", z5);
        if (i4 > 0) {
            jSONObject.put("videoTracksCount", i4);
            jSONObject.put("csrcAccessible", true);
        }
        JSONObject jSONObjectCreateJsonSdpDescription = createJsonSdpDescription(sessionDescription);
        jSONObjectCreateJsonSdpDescription.put("capabilities", jSONObject);
        return a("allocate-consumer", jSONObjectCreateJsonSdpDescription);
    }

    public static SignalingCommand createRequestRealloc() {
        return a("request-realloc", null);
    }

    public static SignalingCommand createRequestRemoveParticipant(CallParticipant.ParticipantId participantId, boolean z) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        a(participantId, jSONObject, false);
        jSONObject.put("ban", z);
        return a("remove-participant", jSONObject);
    }

    public static SignalingCommand createRequestTransmitData(CallParticipant.ParticipantId participantId, IceCandidate iceCandidate) {
        return a("transmit-data", createJsonIceCandidateParams(participantId, iceCandidate));
    }

    public static List createRolesFromParent(JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray;
        ArrayList arrayList = new ArrayList();
        if (jSONObject != null && (jSONArrayOptJSONArray = jSONObject.optJSONArray("roles")) != null) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                try {
                    arrayList.add(CallParticipant.Role.valueOf(jSONArrayOptJSONArray.getString(i)));
                } catch (IllegalArgumentException unused) {
                }
            }
        }
        return arrayList;
    }

    public static SessionDescription createSdp(JSONObject jSONObject) {
        if (jSONObject != null) {
            return new SessionDescription(SessionDescription.Type.fromCanonicalForm(jSONObject.getString(Tracker.InviteAnalyticsConstants.PARAM_TYPE)), jSONObject.getString("sdp"));
        }
        return null;
    }

    public static SignalingCommand createSwitchMicro(CallParticipant.ParticipantId participantId, boolean z) {
        try {
            return a("switch-micro", new JSONObject().put("eId", participantId.toStringValue()).put("muteTarget", z));
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }

    public static SignalingCommand createSwitchTopology(String str, boolean z) {
        GenericCommand genericCommandA = a("switch-topology", null);
        try {
            genericCommandA.put("topology", str);
            genericCommandA.put("force", z);
            return genericCommandA;
        } catch (JSONException e) {
            e.printStackTrace();
            return genericCommandA;
        }
    }

    public static SignalingCommand createWaitingRoomParticipantsList(final CallWaitingParticipantId callWaitingParticipantId, final int i, final boolean z) {
        try {
            return new h() { // from class: ru.ok.android.webrtc.signaling.api.SignalingProtocol$$ExternalSyntheticLambda0
                @Override // ru.ok.android.webrtc.signaling.api.h
                public final SignalingCommand a() {
                    return SignalingProtocol.a(z, callWaitingParticipantId, i);
                }
            }.a();
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }

    public static CallParticipant.ParticipantId extractParticipantIdFromAny(JSONObject jSONObject) {
        long jOptLong = jSONObject.optLong("participantId");
        String strOptString = jSONObject.optString("participantType");
        return new CallParticipant.ParticipantId(jOptLong, "GROUP".equals(strOptString) ? CallParticipant.ParticipantId.Type.GROUP : CallParticipant.ParticipantId.Type.USER, jSONObject.optInt("deviceIdx"));
    }

    public static CallParticipant.ParticipantId extractParticipantIdFromParticipant(JSONObject jSONObject) {
        long jOptLong = jSONObject.optLong("id");
        String strOptString = jSONObject.optString("idType");
        return new CallParticipant.ParticipantId(jOptLong, "GROUP".equals(strOptString) ? CallParticipant.ParticipantId.Type.GROUP : CallParticipant.ParticipantId.Type.USER, jSONObject.optInt("deviceIdx"));
    }

    public static List extractParticipantIdListFromResponders(JSONObject jSONObject) {
        return a(jSONObject, "offerTo", "offerToTypes", "offerToDeviceIdxs");
    }

    public static PeerVideoSettings extractPeerVideoSettingsFromAny(JSONObject jSONObject, String str) {
        return extractPeerVideoSettingsFromAny(jSONObject.optJSONObject(str));
    }

    public static boolean extractUnpin(JSONObject jSONObject) {
        return jSONObject.optBoolean("unpin", false);
    }

    public static MediaOption getMediaOption(String str) {
        if (str == null) {
            return null;
        }
        switch (str) {
        }
        return null;
    }

    public static Integer getParticipantCapabilitiesFromParticipant(JSONObject jSONObject) {
        String strOptString;
        if (!jSONObject.has("capabilities") || (strOptString = jSONObject.optString("capabilities", null)) == null) {
            return null;
        }
        try {
            return Integer.valueOf(Integer.parseInt(strOptString, 16));
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    public static List getParticipantExtIdsFromDataArray(JSONObject jSONObject, String str) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(str);
        if (jSONArrayOptJSONArray == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            try {
                arrayList.add(jSONArrayOptJSONArray.getJSONObject(i).getString("externalId"));
            } catch (JSONException unused) {
            }
        }
        return arrayList;
    }

    public static CallParticipant.ParticipantId getParticipantIdFromSpeakerChanged(JSONObject jSONObject) {
        try {
            return CallParticipant.ParticipantId.fromStringValueSafe(jSONObject.getString("speaker"));
        } catch (JSONException unused) {
            return null;
        }
    }

    public static List getParticipantIdsFromAudioActivity(JSONObject jSONObject) {
        return getParticipantIdsFromStringArray(jSONObject, "activeParticipants");
    }

    public static List getParticipantIdsFromStalledActivity(JSONObject jSONObject) {
        return getParticipantIdsFromStringArray(jSONObject, "stalledParticipants");
    }

    public static List getParticipantIdsFromStringArray(JSONObject jSONObject, String str) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(str);
        if (jSONArrayOptJSONArray == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            try {
                CallParticipant.ParticipantId participantIdFromStringValueSafe = CallParticipant.ParticipantId.fromStringValueSafe(jSONArrayOptJSONArray.getString(i));
                if (participantIdFromStringValueSafe != null) {
                    arrayList.add(participantIdFromStringValueSafe);
                }
            } catch (JSONException unused) {
            }
        }
        return arrayList;
    }

    public static String getParticipantStateFromParticipant(JSONObject jSONObject) {
        return jSONObject.optString("state");
    }

    public static CallParticipant.SessionState getSessionStateFromParent(JSONObject jSONObject) {
        return new CallParticipant.SessionState(Boolean.valueOf(jSONObject.getBoolean("connected")));
    }

    public static CallParticipant.SessionState getSessionStateFromParticipant(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("sessionState");
        if (jSONObjectOptJSONObject == null) {
            return null;
        }
        try {
            return new CallParticipant.SessionState(Boolean.valueOf(jSONObjectOptJSONObject.getBoolean("connected")));
        } catch (JSONException unused) {
            return null;
        }
    }

    public static VideoTrackType getTrackTypeFromString(String str) {
        str.getClass();
        switch (str) {
            case "sANIMOJI":
                return VideoTrackType.ANIMOJI;
            case "sMOVIE":
                return VideoTrackType.MOVIE;
            case "sCAMERA":
                return VideoTrackType.VIDEO;
            case "sSCREEN":
                return VideoTrackType.SCREEN_CAPTURE;
            case "sSTREAM":
                return VideoTrackType.STREAM;
            default:
                throw new RuntimeException("Unknown video track type");
        }
    }

    public static JSONObject getWaitingParticipantIdJson(CallWaitingParticipantId callWaitingParticipantId) {
        return new JSONObject().put("id", callWaitingParticipantId.getParticipantId().toString()).put("addedTs", callWaitingParticipantId.getAddedTs());
    }

    public static boolean isConsumerAnsweredNotify(String str) {
        return "consumer-answered".equals(str);
    }

    public static boolean isProducerUpdatedNotify(String str) {
        return "producer-updated".equals(str);
    }

    public static Set parseHungupErrors(JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray;
        HangupInfo.HangupError hangupErrorFromCode;
        if (!"hungup".equals(jSONObject.optString("notification")) || (jSONArrayOptJSONArray = jSONObject.optJSONArray("errors")) == null) {
            return null;
        }
        HashSet hashSet = new HashSet();
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            int iOptInt = jSONArrayOptJSONArray.optInt(i, Integer.MIN_VALUE);
            if (iOptInt != Integer.MIN_VALUE && (hangupErrorFromCode = HangupInfo.HangupError.fromCode(iOptInt)) != null) {
                hashSet.add(hangupErrorFromCode);
            }
        }
        return hashSet;
    }

    public static List parseMediaOptions(JSONObject jSONObject) throws JSONException {
        if (!jSONObject.has("mediaOptions")) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArray = jSONObject.getJSONArray("mediaOptions");
        for (int i = 0; i < jSONArray.length(); i++) {
            MediaOption mediaOption = getMediaOption(jSONArray.getString(i));
            if (mediaOption != null) {
                arrayList.add(mediaOption);
            }
        }
        return arrayList;
    }

    public static Set parseRequestedMediaOptions(JSONObject jSONObject) {
        try {
            HashSet hashSet = new HashSet();
            JSONArray jSONArray = jSONObject.getJSONArray("requestedMedia");
            for (int i = 0; i < jSONArray.length(); i++) {
                MediaOption mediaOption = getMediaOption(jSONArray.getString(i));
                if (mediaOption != null) {
                    hashSet.add(mediaOption);
                }
            }
            return hashSet;
        } catch (JSONException unused) {
            return Collections.EMPTY_SET;
        }
    }

    public static CallVideoTrackParticipantKey parseVideoTrackParticipantKey(String str) {
        String[] strArrSplit = str.split(StringUtils.PROCESS_POSTFIX_DELIMITER);
        VideoTrackType trackTypeFromString = VideoTrackType.VIDEO;
        CallParticipant.ParticipantId participantIdFromStringValueSafe = null;
        MovieId movieId = null;
        for (String str2 : strArrSplit) {
            if (str2 != null) {
                if (str2.startsWith("u") || str2.startsWith(ImageLoader.AUTOPLAY_FILTER)) {
                    participantIdFromStringValueSafe = CallParticipant.ParticipantId.fromStringValueSafe(str);
                }
                if (str2.startsWith("s")) {
                    trackTypeFromString = getTrackTypeFromString(str2);
                }
                if (str2.startsWith("m")) {
                    movieId = new MovieId(Long.parseLong(str2.substring(1)));
                }
            }
        }
        if (participantIdFromStringValueSafe == null) {
            return null;
        }
        return new CallVideoTrackParticipantKey.Builder().setParticipantId(participantIdFromStringValueSafe).setType(trackTypeFromString).setMovieId(movieId).build();
    }

    public static CallParticipant.ParticipantId participantIdFromAudioTrackId(String str) {
        if (TextUtils.isEmpty(str) || !str.startsWith("audio-") || str.length() == 6) {
            return null;
        }
        return CallParticipant.ParticipantId.fromStringValueSafe(str.substring(6));
    }

    public static CallParticipant.ParticipantId participantIdFromTrackId(String str) {
        CallParticipant.ParticipantId participantIdParticipantIdFromAudioTrackId = participantIdFromAudioTrackId(str);
        return participantIdParticipantIdFromAudioTrackId != null ? participantIdParticipantIdFromAudioTrackId : participantIdFromVideoTrackId(str);
    }

    public static CallParticipant.ParticipantId participantIdFromVideoTrackId(String str) {
        if (TextUtils.isEmpty(str) || !str.startsWith("video-") || str.length() == 6) {
            return null;
        }
        return CallParticipant.ParticipantId.fromStringValueSafe(str.substring(6));
    }

    public static String trackIdFromParticipantId(CallParticipant.ParticipantId participantId) {
        return "video-" + participantId.toStringValue();
    }

    public static String getUpdateDisplayLayoutKey(ServerDisplayLayoutItem serverDisplayLayoutItem) {
        String str;
        String str2;
        MovieId movieId = serverDisplayLayoutItem.getVideoTrackParticipantKey().getMovieId();
        if (movieId != null) {
            str = ":m" + movieId.getId();
        } else {
            str = "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(serverDisplayLayoutItem.getVideoTrackParticipantKey().getParticipantId().toStringValue());
        sb.append(StringUtils.PROCESS_POSTFIX_DELIMITER);
        int i = g.b[serverDisplayLayoutItem.getVideoTrackParticipantKey().getType().ordinal()];
        if (i == 1) {
            str2 = "sCAMERA";
        } else if (i == 2) {
            str2 = "sSCREEN";
        } else if (i == 3) {
            str2 = "sMOVIE";
        } else if (i == 4) {
            str2 = "sSTREAM";
        } else {
            if (i != 5) {
                throw new RuntimeException("Unknown VideoTrackType");
            }
            str2 = "sANIMOJI";
        }
        sb.append(str2);
        sb.append(str);
        return sb.toString();
    }

    public static SignalingCommand createRequestTransmitData(CallParticipant.ParticipantId participantId, IceCandidate[] iceCandidateArr) {
        return a("transmit-data", createJsonRemovedIceCandidatesParams(participantId, iceCandidateArr));
    }

    public static PeerVideoSettings extractPeerVideoSettingsFromAny(JSONObject jSONObject) {
        PeerVideoSettingsBitrateTable peerVideoSettingsBitrateTableFromJson = null;
        if (jSONObject == null) {
            return null;
        }
        int iOptInt = jSONObject.optInt("maxDimension");
        int iOptInt2 = jSONObject.optInt("maxBitrateK");
        int iOptInt3 = jSONObject.optInt("maxFramerate");
        String strOptString = jSONObject.optString("degradationPreference");
        try {
            peerVideoSettingsBitrateTableFromJson = PeerVideoSettingsBitrateTable.fromJson(jSONObject.getJSONObject("bitrates"));
        } catch (Exception unused) {
        }
        return new PeerVideoSettings(iOptInt, iOptInt, iOptInt2, iOptInt3, strOptString, peerVideoSettingsBitrateTableFromJson, 1);
    }

    public static SignalingCommand createRequestRecovery(long j) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("stamp", j);
        return a("recover", jSONObject);
    }

    public static SignalingCommand createRequestTransmitData(CallParticipant.ParticipantId participantId, SessionDescription sessionDescription, boolean z) {
        try {
            return a("transmit-data", createJsonOfferAnswer(participantId, sessionDescription, z));
        } catch (JSONException e) {
            throw new RuntimeException("sdp " + sessionDescription.type + " " + sessionDescription.description, e);
        }
    }

    public static GenericCommand a(String str, JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("command", str);
            if (jSONObject != null) {
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    jSONObject2.put(next, jSONObject.get(next));
                }
            }
            return new GenericCommand(jSONObject2);
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }

    public static ArrayList a(JSONObject jSONObject, String str, String str2, String str3) {
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(str);
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray(str2);
        JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray(str3);
        if (jSONArrayOptJSONArray != null) {
            int i = 0;
            while (i < jSONArrayOptJSONArray.length()) {
                arrayList.add(new CallParticipant.ParticipantId(Long.parseLong(jSONArrayOptJSONArray.optString(i)), (jSONArrayOptJSONArray2 == null || i >= jSONArrayOptJSONArray2.length()) ? false : "GROUP".equals(jSONArrayOptJSONArray2.optString(i)) ? CallParticipant.ParticipantId.Type.GROUP : CallParticipant.ParticipantId.Type.USER, (jSONArrayOptJSONArray3 == null || i >= jSONArrayOptJSONArray3.length()) ? 0 : jSONArrayOptJSONArray3.optInt(i)));
                i++;
            }
        }
        return arrayList;
    }

    public static void a(CallParticipant.ParticipantId participantId, JSONObject jSONObject, boolean z) throws JSONException {
        jSONObject.put("participantId", participantId.id);
        jSONObject.put("participantType", participantId.type.name());
        if (z) {
            jSONObject.put("deviceIdx", participantId.deviceIndex);
        }
    }

    public static /* synthetic */ SignalingCommand a(boolean z, CallWaitingParticipantId callWaitingParticipantId, int i) throws JSONException {
        GenericCommand genericCommandPut = a("get-waiting-hall", null).put("backward", z);
        if (callWaitingParticipantId != null) {
            genericCommandPut.put("fromId", getWaitingParticipantIdJson(callWaitingParticipantId));
        }
        if (i > 0) {
            genericCommandPut.put("count", i);
        }
        return genericCommandPut;
    }
}
