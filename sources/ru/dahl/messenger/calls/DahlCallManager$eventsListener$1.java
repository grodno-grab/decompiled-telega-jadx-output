package ru.dahl.messenger.calls;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import ru.dahl.messenger.calls.DahlCallManager;
import ru.dahl.messenger.calls.entity.Participant;
import ru.dahl.messenger.utils.Utils;
import ru.ok.android.externcalls.sdk.Conversation;
import ru.ok.android.externcalls.sdk.ConversationParticipant;
import ru.ok.android.externcalls.sdk.audio.CallsAudioManager;
import ru.ok.android.externcalls.sdk.audio.MicrophoneManager;
import ru.ok.android.externcalls.sdk.events.ConversationEventsListener;
import ru.ok.android.externcalls.sdk.events.destroy.ConversationDestroyedInfo;
import ru.ok.android.externcalls.sdk.events.end.ConversationEndInfo;
import ru.ok.android.externcalls.sdk.id.ParticipantId;
import ru.ok.android.externcalls.sdk.rate.RateCallData;
import ru.ok.android.externcalls.sdk.video.CameraManager;
import ru.ok.android.externcalls.sdk.waiting_room.WaitingRoomParticipantsUpdate;
import ru.ok.android.webrtc.SignalingErrors$CallIsUnfeasibleError;
import ru.ok.android.webrtc.participant.CallParticipant;
import ru.ok.android.webrtc.participant.media.MuteEvent;

/* JADX INFO: compiled from: DahlCallManager.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class DahlCallManager$eventsListener$1 implements ConversationEventsListener {
    final /* synthetic */ DahlCallManager this$0;

    @Override // ru.ok.android.externcalls.sdk.events.ConversationEventsListener
    public /* bridge */ /* synthetic */ void onAdminInCallChanged(boolean z) {
        super.onAdminInCallChanged(z);
    }

    @Override // ru.ok.android.externcalls.sdk.events.ConversationEventsListener
    public /* bridge */ /* synthetic */ void onAnonJoinForbiddenChanged(boolean z) {
        super.onAnonJoinForbiddenChanged(z);
    }

    @Override // ru.ok.android.externcalls.sdk.events.ConversationEventsListener
    public /* bridge */ /* synthetic */ void onCallAcceptedForAll() {
        super.onCallAcceptedForAll();
    }

    @Override // ru.ok.android.externcalls.sdk.events.ConversationEventsListener
    @Deprecated
    public /* bridge */ /* synthetic */ void onCallEnded(ConversationEventsListener.CallEndInfo callEndInfo) {
        super.onCallEnded(callEndInfo);
    }

    @Override // ru.ok.android.externcalls.sdk.events.ConversationEventsListener
    public /* bridge */ /* synthetic */ void onCallIsUnfeasibleError(SignalingErrors$CallIsUnfeasibleError signalingErrors$CallIsUnfeasibleError) {
        super.onCallIsUnfeasibleError(signalingErrors$CallIsUnfeasibleError);
    }

    @Override // ru.ok.android.externcalls.sdk.events.ConversationEventsListener
    public /* bridge */ /* synthetic */ void onCallParticipantsNetworkStatusChanged(List list) {
        super.onCallParticipantsNetworkStatusChanged(list);
    }

    @Override // ru.ok.android.externcalls.sdk.events.ConversationEventsListener
    public /* bridge */ /* synthetic */ void onCallSignalingConnected() {
        super.onCallSignalingConnected();
    }

    @Override // ru.ok.android.externcalls.sdk.events.ConversationEventsListener
    public /* bridge */ /* synthetic */ void onCallStartResolutionFailed(List list) {
        super.onCallStartResolutionFailed(list);
    }

    @Override // ru.ok.android.externcalls.sdk.events.ConversationEventsListener
    @Deprecated
    public /* bridge */ /* synthetic */ void onCameraBusy() {
        super.onCameraBusy();
    }

    @Override // ru.ok.android.externcalls.sdk.events.ConversationEventsListener
    public /* bridge */ /* synthetic */ void onCustomData(JSONObject jSONObject) {
        super.onCustomData(jSONObject);
    }

    @Override // ru.ok.android.externcalls.sdk.events.ConversationEventsListener
    @Deprecated
    public /* bridge */ /* synthetic */ void onDestroyed() {
        super.onDestroyed();
    }

    @Override // ru.ok.android.externcalls.sdk.events.ConversationEventsListener
    @Deprecated
    public /* bridge */ /* synthetic */ void onDestroyed(String str) {
        super.onDestroyed(str);
    }

    @Override // ru.ok.android.externcalls.sdk.events.ConversationEventsListener
    public /* bridge */ /* synthetic */ void onDestroyed(ConversationDestroyedInfo conversationDestroyedInfo) {
        super.onDestroyed(conversationDestroyedInfo);
    }

    @Override // ru.ok.android.externcalls.sdk.events.ConversationEventsListener
    public /* bridge */ /* synthetic */ ParticipantId onExternalByInternalResolution(ConversationParticipant conversationParticipant) {
        return super.onExternalByInternalResolution(conversationParticipant);
    }

    @Override // ru.ok.android.externcalls.sdk.events.ConversationEventsListener
    public /* bridge */ /* synthetic */ void onJoinLinkUpdated(String str) {
        super.onJoinLinkUpdated(str);
    }

    @Override // ru.ok.android.externcalls.sdk.events.ConversationEventsListener
    public /* bridge */ /* synthetic */ void onMeInWaitingRoomChanged(boolean z) {
        super.onMeInWaitingRoomChanged(z);
    }

    @Override // ru.ok.android.externcalls.sdk.events.ConversationEventsListener
    public /* bridge */ /* synthetic */ void onMicrophoneForciblyMuted() {
        super.onMicrophoneForciblyMuted();
    }

    @Override // ru.ok.android.externcalls.sdk.events.ConversationEventsListener
    @Deprecated
    public /* bridge */ /* synthetic */ void onMigratedToServerTopology() {
        super.onMigratedToServerTopology();
    }

    @Override // ru.ok.android.externcalls.sdk.events.ConversationEventsListener
    @Deprecated
    public /* bridge */ /* synthetic */ void onMuteChanged(MuteEvent muteEvent) {
        super.onMuteChanged(muteEvent);
    }

    @Override // ru.ok.android.externcalls.sdk.events.ConversationEventsListener
    @Deprecated
    public /* bridge */ /* synthetic */ void onMuteStateInitialized(MuteEvent muteEvent) {
        super.onMuteStateInitialized(muteEvent);
    }

    @Override // ru.ok.android.externcalls.sdk.events.ConversationEventsListener
    public /* bridge */ /* synthetic */ void onOpponentFingerprintChanged(long j) {
        super.onOpponentFingerprintChanged(j);
    }

    @Override // ru.ok.android.externcalls.sdk.events.ConversationEventsListener
    @Deprecated
    public /* bridge */ /* synthetic */ void onOpponentMediaChanged() {
        super.onOpponentMediaChanged();
    }

    @Override // ru.ok.android.externcalls.sdk.events.ConversationEventsListener
    public /* bridge */ /* synthetic */ void onOpponentRegistered() {
        super.onOpponentRegistered();
    }

    @Override // ru.ok.android.externcalls.sdk.events.ConversationEventsListener
    public /* bridge */ /* synthetic */ void onParticipantsDeAnonymized(List list, Map map) {
        super.onParticipantsDeAnonymized(list, map);
    }

    @Override // ru.ok.android.externcalls.sdk.events.ConversationEventsListener
    public /* bridge */ /* synthetic */ void onPinChanged(ConversationParticipant conversationParticipant, boolean z) {
        super.onPinChanged(conversationParticipant, z);
    }

    @Override // ru.ok.android.externcalls.sdk.events.ConversationEventsListener
    public /* bridge */ /* synthetic */ void onRateCall(RateCallData rateCallData) {
        super.onRateCall(rateCallData);
    }

    @Override // ru.ok.android.externcalls.sdk.events.RecordEventListener
    public /* bridge */ /* synthetic */ void onRecordDataChanged() {
        super.onRecordDataChanged();
    }

    @Override // ru.ok.android.externcalls.sdk.events.RecordEventListener
    public /* bridge */ /* synthetic */ void onRecordError(String str) {
        super.onRecordError(str);
    }

    @Override // ru.ok.android.externcalls.sdk.events.RecordEventListener
    public /* bridge */ /* synthetic */ void onRecordStarted() {
        super.onRecordStarted();
    }

    @Override // ru.ok.android.externcalls.sdk.events.RecordEventListener
    public /* bridge */ /* synthetic */ void onRecordStopped(ConversationParticipant conversationParticipant) {
        super.onRecordStopped(conversationParticipant);
    }

    @Override // ru.ok.android.externcalls.sdk.events.ConversationEventsListener
    public /* bridge */ /* synthetic */ void onRecurringChanged(boolean z) {
        super.onRecurringChanged(z);
    }

    @Override // ru.ok.android.externcalls.sdk.events.ConversationEventsListener
    public /* bridge */ /* synthetic */ void onRolesChanged(ConversationParticipant conversationParticipant) {
        super.onRolesChanged(conversationParticipant);
    }

    @Override // ru.ok.android.externcalls.sdk.events.ConversationEventsListener
    public /* bridge */ /* synthetic */ void onStateChanged(ConversationParticipant conversationParticipant, CallParticipant.ParticipantState participantState) {
        super.onStateChanged(conversationParticipant, participantState);
    }

    @Override // ru.ok.android.externcalls.sdk.events.ConversationEventsListener
    public /* bridge */ /* synthetic */ void onWaitForAdminEnabled() {
        super.onWaitForAdminEnabled();
    }

    @Override // ru.ok.android.externcalls.sdk.events.ConversationEventsListener
    public /* bridge */ /* synthetic */ void onWaitingRoomEnabledChanged(boolean z) {
        super.onWaitingRoomEnabledChanged(z);
    }

    @Override // ru.ok.android.externcalls.sdk.events.ConversationEventsListener
    public /* bridge */ /* synthetic */ void onWaitingRoomParticipantsChanged(WaitingRoomParticipantsUpdate waitingRoomParticipantsUpdate) {
        super.onWaitingRoomParticipantsChanged(waitingRoomParticipantsUpdate);
    }

    DahlCallManager$eventsListener$1(DahlCallManager dahlCallManager) {
        this.this$0 = dahlCallManager;
    }

    @Override // ru.ok.android.externcalls.sdk.events.ConversationEventsListener
    public void onConnected() {
        DahlCallManager dahlCallManager = this.this$0;
        Conversation conversation = dahlCallManager.conversation;
        DahlCallManager.handleStateChange$default(dahlCallManager, conversation != null ? conversation.getState() : null, null, 2, null);
        this.this$0.updateParticipants();
    }

    @Override // ru.ok.android.externcalls.sdk.events.ConversationEventsListener
    public void onDisconnected() {
        DahlCallManager dahlCallManager = this.this$0;
        Conversation conversation = dahlCallManager.conversation;
        DahlCallManager.handleStateChange$default(dahlCallManager, conversation != null ? conversation.getState() : null, null, 2, null);
        this.this$0.updateParticipants();
    }

    @Override // ru.ok.android.externcalls.sdk.events.ConversationEventsListener
    public void onCallEnded(ConversationEndInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        this.this$0.handleStateChange(Conversation.State.Finished, info.getReason());
        this.this$0.releaseCall();
    }

    @Override // ru.ok.android.externcalls.sdk.events.ConversationEventsListener
    public void onCallAccepted() {
        MicrophoneManager microphoneManager;
        DahlCallManager dahlCallManager = this.this$0;
        Conversation conversation = dahlCallManager.conversation;
        DahlCallManager.handleStateChange$default(dahlCallManager, conversation != null ? conversation.getState() : null, null, 2, null);
        CallsAudioManager callsAudioManager = this.this$0.audioManager;
        if (callsAudioManager != null) {
            CallsAudioManager.changeStateAsync$default(callsAudioManager, CallsAudioManager.State.CONVERSATION, null, null, 6, null);
        }
        Conversation conversation2 = this.this$0.conversation;
        if (conversation2 != null && (microphoneManager = conversation2.getMicrophoneManager()) != null) {
            microphoneManager.registerAudioSampleCallback(50L, this.this$0.micLevelListener);
        }
        this.this$0.updateParticipants();
    }

    @Override // ru.ok.android.externcalls.sdk.events.ConversationEventsListener
    public void onParticipantsChanged(final List<ConversationParticipant> participants) {
        Intrinsics.checkNotNullParameter(participants, "participants");
        Utils utils = Utils.INSTANCE;
        final DahlCallManager dahlCallManager = this.this$0;
        utils.runOnUiThread(new Runnable() { // from class: ru.dahl.messenger.calls.DahlCallManager$eventsListener$1$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                DahlCallManager$eventsListener$1.onParticipantsChanged$lambda$1(dahlCallManager, participants);
            }
        });
        this.this$0.requestVideoForParticipants();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onParticipantsChanged$lambda$1(DahlCallManager dahlCallManager, List list) {
        Participant participant;
        DahlCallManager.Listener listener = dahlCallManager.getListener();
        if (listener != null) {
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ConversationParticipant conversationParticipant = (ConversationParticipant) it.next();
                if (dahlCallManager.justAddedParticipants.contains(conversationParticipant.getExternalId())) {
                    dahlCallManager.justAddedParticipants.remove(conversationParticipant.getExternalId());
                    participant = null;
                } else {
                    participant = new Participant(conversationParticipant, dahlCallManager.participantsNames);
                }
                if (participant != null) {
                    arrayList.add(participant);
                }
            }
            listener.onParticipantsChanged(arrayList);
        }
    }

    @Override // ru.ok.android.externcalls.sdk.events.ConversationEventsListener
    public void onParticipantsAdded(final List<ConversationParticipant> participants) {
        Intrinsics.checkNotNullParameter(participants, "participants");
        Conversation conversation = this.this$0.conversation;
        if ((conversation != null ? conversation.getJoinLink() : null) == null) {
            this.this$0.updateParticipants();
            return;
        }
        Utils utils = Utils.INSTANCE;
        final DahlCallManager dahlCallManager = this.this$0;
        utils.runOnUiThread(new Runnable() { // from class: ru.dahl.messenger.calls.DahlCallManager$eventsListener$1$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                DahlCallManager$eventsListener$1.onParticipantsAdded$lambda$3(dahlCallManager, participants);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onParticipantsAdded$lambda$3(DahlCallManager dahlCallManager, List list) {
        if (dahlCallManager.justJoined) {
            return;
        }
        dahlCallManager.loadCurrentCallParticipants();
        Set set = dahlCallManager.justAddedParticipants;
        List list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(((ConversationParticipant) it.next()).getExternalId());
        }
        set.addAll(arrayList);
    }

    @Override // ru.ok.android.externcalls.sdk.events.ConversationEventsListener
    public void onParticipantsRemoved(final List<ConversationParticipant> participants) {
        Intrinsics.checkNotNullParameter(participants, "participants");
        Utils utils = Utils.INSTANCE;
        final DahlCallManager dahlCallManager = this.this$0;
        utils.runOnUiThread(new Runnable() { // from class: ru.dahl.messenger.calls.DahlCallManager$eventsListener$1$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                DahlCallManager$eventsListener$1.onParticipantsRemoved$lambda$6(dahlCallManager, participants);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onParticipantsRemoved$lambda$6(DahlCallManager dahlCallManager, List list) {
        DahlCallManager.Listener listener = dahlCallManager.getListener();
        if (listener != null) {
            List list2 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(new Participant((ConversationParticipant) it.next(), dahlCallManager.participantsNames));
            }
            listener.onParticipantsRemoved(arrayList);
        }
        Set set = dahlCallManager.justAddedParticipants;
        List list3 = list;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
        Iterator it2 = list3.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((ConversationParticipant) it2.next()).getExternalId());
        }
        set.removeAll(arrayList2);
    }

    @Override // ru.ok.android.externcalls.sdk.events.ConversationEventsListener
    public void onParticipantsUpdated(Collection<ConversationParticipant> participants) {
        Intrinsics.checkNotNullParameter(participants, "participants");
        this.this$0.updateParticipants();
        this.this$0.requestVideoForParticipants();
    }

    @Override // ru.ok.android.externcalls.sdk.events.ConversationEventsListener
    public void onMicChanged(final boolean z) {
        Utils utils = Utils.INSTANCE;
        final DahlCallManager dahlCallManager = this.this$0;
        utils.runOnUiThread(new Runnable() { // from class: ru.dahl.messenger.calls.DahlCallManager$eventsListener$1$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                DahlCallManager$eventsListener$1.onMicChanged$lambda$7(dahlCallManager, z);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onMicChanged$lambda$7(DahlCallManager dahlCallManager, boolean z) {
        DahlCallManager.Listener listener = dahlCallManager.getListener();
        if (listener != null) {
            listener.onMuteChanged(z);
        }
    }

    @Override // ru.ok.android.externcalls.sdk.events.ConversationEventsListener
    public void onLocalMediaChanged() {
        Utils utils = Utils.INSTANCE;
        final DahlCallManager dahlCallManager = this.this$0;
        utils.runOnUiThread(new Runnable() { // from class: ru.dahl.messenger.calls.DahlCallManager$eventsListener$1$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                DahlCallManager$eventsListener$1.onLocalMediaChanged$lambda$8(dahlCallManager);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onLocalMediaChanged$lambda$8(DahlCallManager dahlCallManager) {
        DahlCallManager.Listener listener = dahlCallManager.getListener();
        if (listener != null) {
            listener.onLocalMediaChanged();
        }
    }

    @Override // ru.ok.android.externcalls.sdk.events.ConversationEventsListener
    public void onCameraChanged() {
        if (this.this$0.afterSwitchCameraRunnable == null) {
            Utils utils = Utils.INSTANCE;
            final DahlCallManager dahlCallManager = this.this$0;
            utils.runOnUiThread(new Runnable() { // from class: ru.dahl.messenger.calls.DahlCallManager$eventsListener$1$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    DahlCallManager$eventsListener$1.onCameraChanged$lambda$9(dahlCallManager);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCameraChanged$lambda$9(DahlCallManager dahlCallManager) {
        CameraManager cameraManager;
        DahlCallManager.Listener listener = dahlCallManager.getListener();
        if (listener != null) {
            Conversation conversation = dahlCallManager.conversation;
            boolean z = false;
            if (conversation != null && (cameraManager = conversation.getCameraManager()) != null && cameraManager.isCapturingFromFrontCamera()) {
                z = true;
            }
            listener.onCameraSwitched(z);
        }
    }
}
