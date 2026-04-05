package ru.ok.android.webrtc.signaling.participant;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import ru.ok.android.webrtc.MutableMediaSettings;
import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.media_options.internal.CallMediaOptionsDelegate;
import ru.ok.android.webrtc.media_options.internal.MutableMediaOptions;
import ru.ok.android.webrtc.participant.CallExternalId;
import ru.ok.android.webrtc.participant.CallParticipant;
import ru.ok.android.webrtc.participant.Peer;
import ru.ok.android.webrtc.participant.update.ParticipantAddOrUpdateParams;
import ru.ok.android.webrtc.participant.update.ParticipantAddOrUpdateParamsList;
import ru.ok.android.webrtc.sessionroom.SessionRoomId;
import ru.ok.android.webrtc.signaling.api.SignalingProtocol;
import ru.ok.android.webrtc.signaling.movie.MovieSharesInfoParser;

/* JADX INFO: loaded from: classes5.dex */
public final class ParticipantListParser {
    public final CallParticipant a;
    public final CallMediaOptionsDelegate b;
    public final MovieSharesInfoParser c;
    public final ParticipantStateParser d;

    public ParticipantListParser(RTCLog logger, CallParticipant currentUserParticipant, CallMediaOptionsDelegate mediaOptionsDelegate, MovieSharesInfoParser movieSharesInfoParser, ParticipantStateParser participantStateParser) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(currentUserParticipant, "currentUserParticipant");
        Intrinsics.checkNotNullParameter(mediaOptionsDelegate, "mediaOptionsDelegate");
        Intrinsics.checkNotNullParameter(movieSharesInfoParser, "movieSharesInfoParser");
        Intrinsics.checkNotNullParameter(participantStateParser, "participantStateParser");
        this.a = currentUserParticipant;
        this.b = mediaOptionsDelegate;
        this.c = movieSharesInfoParser;
        this.d = participantStateParser;
    }

    public final ParticipantAddOrUpdateParams createAddOrUpdateParamsForAcceptedParticipant(CallParticipant.ParticipantId participantId, JSONObject participant, SessionRoomId roomId) {
        Intrinsics.checkNotNullParameter(participantId, "participantId");
        Intrinsics.checkNotNullParameter(participant, "participant");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        CallMediaOptionsDelegate callMediaOptionsDelegate = this.b;
        MutableMediaOptions mutableMediaOptionsCreateParticipantMediaOptions = callMediaOptionsDelegate.createParticipantMediaOptions(participant, participantId, "createAddOrUpdateParamsForAcceptedParticipant", callMediaOptionsDelegate.getMediaOptionsForCall(roomId).toMap(), true);
        MutableMediaSettings mutableMediaSettingsCreateMediaSettingsFromParent = SignalingProtocol.createMediaSettingsFromParent(participant);
        List listCreateRolesFromParent = SignalingProtocol.createRolesFromParent(participant);
        Intrinsics.checkNotNullExpressionValue(listCreateRolesFromParent, "createRolesFromParent(...)");
        Peer peerCreatePeerFromParent = SignalingProtocol.createPeerFromParent(participant);
        CallParticipant.SessionState sessionStateFromParticipant = SignalingProtocol.getSessionStateFromParticipant(participant);
        if (peerCreatePeerFromParent == null) {
            peerCreatePeerFromParent = CallParticipant.FAKE_PEER;
        }
        return new ParticipantAddOrUpdateParams.Builder(participantId).setAcceptedCallPeer(peerCreatePeerFromParent).setMediaOptions(mutableMediaOptionsCreateParticipantMediaOptions).setMediaSettingsIfNotNull(mutableMediaSettingsCreateMediaSettingsFromParent).setRoles(listCreateRolesFromParent).setExternalIdIfNotNull(SignalingProtocol.createExternalIdFromParent(participant)).setMovies(this.c.parseMoviesFromParticipant(participant, roomId)).setCapabilities(SignalingProtocol.getParticipantCapabilitiesFromParticipant(participant)).setSessionState(sessionStateFromParticipant).build();
    }

    public final ParticipantAddOrUpdateParams createAddOrUpdateParamsForCalledParticipant(CallParticipant.ParticipantId participantId, JSONObject participant, SessionRoomId roomId) {
        Intrinsics.checkNotNullParameter(participantId, "participantId");
        Intrinsics.checkNotNullParameter(participant, "participant");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        CallMediaOptionsDelegate callMediaOptionsDelegate = this.b;
        MutableMediaOptions mutableMediaOptionsCreateParticipantMediaOptions = callMediaOptionsDelegate.createParticipantMediaOptions(participant, participantId, "createAddOrUpdateParamsForCalledParticipant", callMediaOptionsDelegate.getMediaOptionsForCall(roomId).toMap(), true);
        MutableMediaSettings mutableMediaSettingsCreateMediaSettingsFromParent = SignalingProtocol.createMediaSettingsFromParent(participant);
        List listCreateRolesFromParent = SignalingProtocol.createRolesFromParent(participant);
        Intrinsics.checkNotNullExpressionValue(listCreateRolesFromParent, "createRolesFromParent(...)");
        CallExternalId callExternalIdCreateExternalIdFromParent = SignalingProtocol.createExternalIdFromParent(participant);
        Integer participantCapabilitiesFromParticipant = SignalingProtocol.getParticipantCapabilitiesFromParticipant(participant);
        return new ParticipantAddOrUpdateParams.Builder(participantId).setMediaOptions(mutableMediaOptionsCreateParticipantMediaOptions).setMediaSettingsIfNotNull(mutableMediaSettingsCreateMediaSettingsFromParent).setRoles(listCreateRolesFromParent).setExternalIdIfNotNull(callExternalIdCreateExternalIdFromParent).setMovies(this.c.parseMoviesFromParticipant(participant, roomId)).setCapabilities(participantCapabilitiesFromParticipant).setSessionState(SignalingProtocol.getSessionStateFromParticipant(participant)).build();
    }

    public final ParticipantAddOrUpdateParamsList parseParticipantList(JSONArray jSONArray, SessionRoomId roomId) throws JSONException {
        JSONObject jSONObject;
        JSONArray array = jSONArray;
        Intrinsics.checkNotNullParameter(array, "array");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int length = jSONArray.length();
        int i = 0;
        while (i < length) {
            JSONObject jSONObject2 = array.getJSONObject(i);
            Intrinsics.checkNotNullExpressionValue(jSONObject2, "getJSONObject(...)");
            String string = jSONObject2.getString("state");
            CallParticipant.ParticipantId participantIdExtractParticipantIdFromParticipant = SignalingProtocol.extractParticipantIdFromParticipant(jSONObject2);
            if (Intrinsics.areEqual(participantIdExtractParticipantIdFromParticipant, this.a.getParticipantId())) {
                this.a.setMovies(this.c.parseMoviesFromParticipant(jSONObject2, roomId));
                this.a.setRoles(SignalingProtocol.createRolesFromParent(jSONObject2));
                Integer participantCapabilitiesFromParticipant = SignalingProtocol.getParticipantCapabilitiesFromParticipant(jSONObject2);
                if (participantCapabilitiesFromParticipant != null) {
                    this.a.setCapabilities(participantCapabilitiesFromParticipant.intValue());
                }
                CallMediaOptionsDelegate callMediaOptionsDelegate = this.b;
                jSONObject = jSONObject2;
                callMediaOptionsDelegate.setupMediaOptionStatesForCurrentUser(jSONObject2, "handleConversationParticipants", callMediaOptionsDelegate.getCallMediaOptionsDefault(roomId, CallMediaOptionsDelegate.CallMediaOptionsAcceptPolicy.DEFAULT_TO_CALL_OPTIONS), true, false, roomId, roomId);
            } else {
                jSONObject = jSONObject2;
                if (Intrinsics.areEqual("ACCEPTED", string)) {
                    Intrinsics.checkNotNull(participantIdExtractParticipantIdFromParticipant);
                    arrayList.add(createAddOrUpdateParamsForAcceptedParticipant(participantIdExtractParticipantIdFromParticipant, jSONObject, roomId));
                } else if (Intrinsics.areEqual("CALLED", string)) {
                    Intrinsics.checkNotNull(participantIdExtractParticipantIdFromParticipant);
                    arrayList.add(createAddOrUpdateParamsForCalledParticipant(participantIdExtractParticipantIdFromParticipant, jSONObject, roomId));
                } else {
                    Intrinsics.checkNotNull(participantIdExtractParticipantIdFromParticipant);
                    hashSet.add(participantIdExtractParticipantIdFromParticipant);
                }
            }
            CallParticipant.ParticipantState participantState = this.d.parseParticipantState(jSONObject);
            if (participantState != null) {
                arrayList2.add(participantState);
            }
            i++;
            array = jSONArray;
        }
        return new ParticipantAddOrUpdateParamsList(arrayList, hashSet, arrayList2);
    }
}
