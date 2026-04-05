package ru.ok.android.externcalls.sdk.util;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import ru.ok.android.externcalls.sdk.waiting_room.WaitingRoomParticipants;
import ru.ok.android.externcalls.sdk.waiting_room.WaitingRoomParticipantsUpdate;
import ru.ok.android.webrtc.Call;
import ru.ok.android.webrtc.CallEvents;
import ru.ok.android.webrtc.listeners.CallFingerprintListener;
import ru.ok.android.webrtc.listeners.CallNetworkStatusListener;
import ru.ok.android.webrtc.listeners.CallParticipantStateListener;
import ru.ok.android.webrtc.listeners.ShouldRateCallListener;
import ru.ok.android.webrtc.participant.CallParticipant;

/* JADX INFO: compiled from: ConversationListenerProxy.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class ConversationListenerProxy implements Call.EventListener, Call.CustomDataListener, CallFingerprintListener, CallNetworkStatusListener, CallParticipantStateListener, WaitingRoomParticipants.Listener, ShouldRateCallListener {
    private boolean isLocked;
    private final Call.EventListener listener;

    @Override // ru.ok.android.webrtc.listeners.CallFingerprintListener
    public void onCallParticipantFingerprint(CallParticipant participant, long j) {
        Intrinsics.checkNotNullParameter(participant, "participant");
        ((CallFingerprintListener) this.listener).onCallParticipantFingerprint(participant, j);
    }

    @Override // ru.ok.android.webrtc.listeners.CallNetworkStatusListener
    public void onCallParticipantNetworkStatusChanged(List participants) {
        Intrinsics.checkNotNullParameter(participants, "participants");
        ((CallNetworkStatusListener) this.listener).onCallParticipantNetworkStatusChanged(participants);
    }

    @Override // ru.ok.android.webrtc.Call.CustomDataListener
    public void onCustomData(CallParticipant.ParticipantId participantId, JSONObject jSONObject) {
        ((Call.CustomDataListener) this.listener).onCustomData(participantId, jSONObject);
    }

    @Override // ru.ok.android.externcalls.sdk.waiting_room.WaitingRoomParticipants.Listener
    public void onMeInWaitingRoomChanged(boolean z) {
        ((WaitingRoomParticipants.Listener) this.listener).onMeInWaitingRoomChanged(z);
    }

    @Override // ru.ok.android.webrtc.listeners.ShouldRateCallListener
    public void onRateCall(JSONObject notification) {
        Intrinsics.checkNotNullParameter(notification, "notification");
        ((ShouldRateCallListener) this.listener).onRateCall(notification);
    }

    @Override // ru.ok.android.webrtc.listeners.CallParticipantStateListener
    public void onStateChanged(CallParticipant.ParticipantId participantId, CallParticipant.ParticipantState newState) {
        Intrinsics.checkNotNullParameter(participantId, "participantId");
        Intrinsics.checkNotNullParameter(newState, "newState");
        ((CallParticipantStateListener) this.listener).onStateChanged(participantId, newState);
    }

    @Override // ru.ok.android.externcalls.sdk.waiting_room.WaitingRoomParticipants.Listener
    public void onWaitingRoomParticipantsChanged(WaitingRoomParticipantsUpdate data) {
        Intrinsics.checkNotNullParameter(data, "data");
        ((WaitingRoomParticipants.Listener) this.listener).onWaitingRoomParticipantsChanged(data);
    }

    public ConversationListenerProxy(Call.EventListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listener = listener;
        this.isLocked = true;
    }

    @Override // ru.ok.android.webrtc.Call.EventListener
    public void onEvent(Call call, CallEvents event, Object obj) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(event, "event");
        if (!this.isLocked || event == CallEvents.DESTROYED) {
            this.listener.onEvent(call, event, obj);
        }
    }

    public final void unlock() {
        this.isLocked = false;
    }
}
