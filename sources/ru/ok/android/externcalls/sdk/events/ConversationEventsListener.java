package ru.ok.android.externcalls.sdk.events;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;
import ru.ok.android.externcalls.sdk.ConversationParticipant;
import ru.ok.android.externcalls.sdk.events.destroy.ConversationDestroyedInfo;
import ru.ok.android.externcalls.sdk.events.end.ConversationEndInfo;
import ru.ok.android.externcalls.sdk.id.ParticipantId;
import ru.ok.android.externcalls.sdk.rate.RateCallData;
import ru.ok.android.externcalls.sdk.waiting_room.WaitingRoomParticipantsUpdate;
import ru.ok.android.webrtc.HangupReason;
import ru.ok.android.webrtc.SignalingErrors$CallIsUnfeasibleError;
import ru.ok.android.webrtc.participant.CallParticipant;
import ru.ok.android.webrtc.participant.media.MuteEvent;

/* JADX INFO: loaded from: classes5.dex */
public interface ConversationEventsListener extends RecordEventListener {
    default void onAdminInCallChanged(boolean z) {
    }

    default void onAnonJoinForbiddenChanged(boolean z) {
    }

    void onCallAccepted();

    default void onCallAcceptedForAll() {
    }

    default void onCallEnded(CallEndInfo callEndInfo) {
    }

    void onCallEnded(ConversationEndInfo conversationEndInfo);

    default void onCallIsUnfeasibleError(SignalingErrors$CallIsUnfeasibleError signalingErrors$CallIsUnfeasibleError) {
    }

    default void onCallParticipantsNetworkStatusChanged(List list) {
    }

    default void onCallSignalingConnected() {
    }

    default void onCallStartResolutionFailed(List list) {
    }

    default void onCameraBusy() {
    }

    void onCameraChanged();

    void onConnected();

    default void onCustomData(JSONObject jSONObject) {
    }

    default void onDestroyed() {
    }

    default void onDestroyed(ConversationDestroyedInfo conversationDestroyedInfo) {
    }

    void onDisconnected();

    default ParticipantId onExternalByInternalResolution(ConversationParticipant conversationParticipant) {
        return null;
    }

    default void onJoinLinkUpdated(String str) {
    }

    void onLocalMediaChanged();

    default void onMeInWaitingRoomChanged(boolean z) {
    }

    void onMicChanged(boolean z);

    default void onMicrophoneForciblyMuted() {
    }

    default void onMigratedToServerTopology() {
    }

    default void onMuteChanged(MuteEvent muteEvent) {
    }

    default void onMuteStateInitialized(MuteEvent muteEvent) {
    }

    default void onOpponentFingerprintChanged(long j) {
    }

    default void onOpponentMediaChanged() {
    }

    default void onOpponentRegistered() {
    }

    void onParticipantsAdded(List list);

    void onParticipantsChanged(List list);

    default void onParticipantsDeAnonymized(List list, Map map) {
    }

    void onParticipantsRemoved(List list);

    void onParticipantsUpdated(Collection collection);

    default void onPinChanged(ConversationParticipant conversationParticipant, boolean z) {
    }

    default void onRateCall(RateCallData rateCallData) {
    }

    default void onRecurringChanged(boolean z) {
    }

    default void onRolesChanged(ConversationParticipant conversationParticipant) {
    }

    default void onStateChanged(ConversationParticipant conversationParticipant, CallParticipant.ParticipantState participantState) {
    }

    default void onWaitForAdminEnabled() {
    }

    default void onWaitingRoomEnabledChanged(boolean z) {
    }

    default void onWaitingRoomParticipantsChanged(WaitingRoomParticipantsUpdate waitingRoomParticipantsUpdate) {
    }

    public static class CallEndInfo {
        public final String explanationHtml;
        public final Set hints;
        public final HangupReason reason;

        public CallEndInfo(HangupReason hangupReason, Set set, String str) {
            this.reason = hangupReason;
            this.hints = set;
            this.explanationHtml = str;
        }
    }

    default void onDestroyed(String str) {
        onDestroyed();
    }
}
