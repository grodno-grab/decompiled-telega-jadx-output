package ru.ok.android.externcalls.sdk.events;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.CollectionToArray;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMutableCollection;
import org.json.JSONObject;
import ru.ok.android.externcalls.sdk.ConversationParticipant;
import ru.ok.android.externcalls.sdk.events.ConversationEventsListener;
import ru.ok.android.externcalls.sdk.events.destroy.ConversationDestroyedInfo;
import ru.ok.android.externcalls.sdk.events.end.ConversationEndInfo;
import ru.ok.android.externcalls.sdk.id.ParticipantId;
import ru.ok.android.externcalls.sdk.rate.RateCallData;
import ru.ok.android.externcalls.sdk.waiting_room.WaitingRoomParticipantsUpdate;
import ru.ok.android.webrtc.SignalingErrors$CallIsUnfeasibleError;
import ru.ok.android.webrtc.participant.CallParticipant;
import ru.ok.android.webrtc.participant.media.MuteEvent;

/* JADX INFO: compiled from: MultiEventListener.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class MultiEventListener implements ConversationEventsListener, Collection, KMutableCollection {
    private final Collection container;

    @Override // java.util.Collection
    public boolean add(ConversationEventsListener element) {
        Intrinsics.checkNotNullParameter(element, "element");
        return this.container.add(element);
    }

    @Override // java.util.Collection
    public boolean addAll(Collection elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        return this.container.addAll(elements);
    }

    @Override // java.util.Collection
    public void clear() {
        this.container.clear();
    }

    public boolean contains(ConversationEventsListener element) {
        Intrinsics.checkNotNullParameter(element, "element");
        return this.container.contains(element);
    }

    @Override // java.util.Collection
    public boolean containsAll(Collection elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        return this.container.containsAll(elements);
    }

    public int getSize() {
        return this.container.size();
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        return this.container.isEmpty();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return this.container.iterator();
    }

    public boolean remove(ConversationEventsListener element) {
        Intrinsics.checkNotNullParameter(element, "element");
        return this.container.remove(element);
    }

    @Override // java.util.Collection
    public boolean removeAll(Collection elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        return this.container.removeAll(elements);
    }

    @Override // java.util.Collection
    public boolean retainAll(Collection elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        return this.container.retainAll(elements);
    }

    @Override // java.util.Collection
    public Object[] toArray() {
        return CollectionToArray.toArray(this);
    }

    @Override // java.util.Collection
    public Object[] toArray(Object[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        return CollectionToArray.toArray(this, array);
    }

    public MultiEventListener(Collection container) {
        Intrinsics.checkNotNullParameter(container, "container");
        this.container = container;
    }

    @Override // java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof ConversationEventsListener) {
            return contains((ConversationEventsListener) obj);
        }
        return false;
    }

    @Override // java.util.Collection
    public final /* bridge */ boolean remove(Object obj) {
        if (obj instanceof ConversationEventsListener) {
            return remove((ConversationEventsListener) obj);
        }
        return false;
    }

    @Override // java.util.Collection
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // ru.ok.android.externcalls.sdk.events.ConversationEventsListener
    public ParticipantId onExternalByInternalResolution(ConversationParticipant conversationParticipant) {
        Iterator<E> it = iterator();
        while (it.hasNext()) {
            ParticipantId participantIdOnExternalByInternalResolution = ((ConversationEventsListener) it.next()).onExternalByInternalResolution(conversationParticipant);
            if (participantIdOnExternalByInternalResolution != null) {
                return participantIdOnExternalByInternalResolution;
            }
        }
        return null;
    }

    @Override // ru.ok.android.externcalls.sdk.events.ConversationEventsListener
    public void onAdminInCallChanged(boolean z) {
        Iterator<E> it = iterator();
        while (it.hasNext()) {
            ((ConversationEventsListener) it.next()).onAdminInCallChanged(z);
        }
    }

    @Override // ru.ok.android.externcalls.sdk.events.ConversationEventsListener
    public void onAnonJoinForbiddenChanged(boolean z) {
        Iterator<E> it = iterator();
        while (it.hasNext()) {
            ((ConversationEventsListener) it.next()).onAnonJoinForbiddenChanged(z);
        }
    }

    @Override // ru.ok.android.externcalls.sdk.events.ConversationEventsListener
    public void onCallAccepted() {
        Iterator<E> it = iterator();
        while (it.hasNext()) {
            ((ConversationEventsListener) it.next()).onCallAccepted();
        }
    }

    @Override // ru.ok.android.externcalls.sdk.events.ConversationEventsListener
    public void onCallAcceptedForAll() {
        Iterator<E> it = iterator();
        while (it.hasNext()) {
            ((ConversationEventsListener) it.next()).onCallAcceptedForAll();
        }
    }

    @Override // ru.ok.android.externcalls.sdk.events.ConversationEventsListener
    public void onCallEnded(ConversationEventsListener.CallEndInfo endInfo) {
        Intrinsics.checkNotNullParameter(endInfo, "endInfo");
        Iterator<E> it = iterator();
        while (it.hasNext()) {
            ((ConversationEventsListener) it.next()).onCallEnded(endInfo);
        }
    }

    @Override // ru.ok.android.externcalls.sdk.events.ConversationEventsListener
    public void onCallEnded(ConversationEndInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        Iterator<E> it = iterator();
        while (it.hasNext()) {
            ((ConversationEventsListener) it.next()).onCallEnded(info);
        }
    }

    @Override // ru.ok.android.externcalls.sdk.events.ConversationEventsListener
    public void onCallIsUnfeasibleError(SignalingErrors$CallIsUnfeasibleError data) {
        Intrinsics.checkNotNullParameter(data, "data");
        Iterator<E> it = iterator();
        while (it.hasNext()) {
            ((ConversationEventsListener) it.next()).onCallIsUnfeasibleError(data);
        }
    }

    @Override // ru.ok.android.externcalls.sdk.events.ConversationEventsListener
    public void onCallParticipantsNetworkStatusChanged(List participants) {
        Intrinsics.checkNotNullParameter(participants, "participants");
        Iterator<E> it = iterator();
        while (it.hasNext()) {
            ((ConversationEventsListener) it.next()).onCallParticipantsNetworkStatusChanged(participants);
        }
    }

    @Override // ru.ok.android.externcalls.sdk.events.ConversationEventsListener
    public void onCallSignalingConnected() {
        Iterator<E> it = iterator();
        while (it.hasNext()) {
            ((ConversationEventsListener) it.next()).onCallSignalingConnected();
        }
    }

    @Override // ru.ok.android.externcalls.sdk.events.ConversationEventsListener
    public void onCallStartResolutionFailed(List externalIds) {
        Intrinsics.checkNotNullParameter(externalIds, "externalIds");
        Iterator<E> it = iterator();
        while (it.hasNext()) {
            ((ConversationEventsListener) it.next()).onCallStartResolutionFailed(externalIds);
        }
    }

    @Override // ru.ok.android.externcalls.sdk.events.ConversationEventsListener
    public void onCameraChanged() {
        Iterator<E> it = iterator();
        while (it.hasNext()) {
            ((ConversationEventsListener) it.next()).onCameraChanged();
        }
    }

    @Override // ru.ok.android.externcalls.sdk.events.ConversationEventsListener
    public void onConnected() {
        Iterator<E> it = iterator();
        while (it.hasNext()) {
            ((ConversationEventsListener) it.next()).onConnected();
        }
    }

    @Override // ru.ok.android.externcalls.sdk.events.ConversationEventsListener
    public void onCustomData(JSONObject data) {
        Intrinsics.checkNotNullParameter(data, "data");
        Iterator<E> it = iterator();
        while (it.hasNext()) {
            ((ConversationEventsListener) it.next()).onCustomData(data);
        }
    }

    @Override // ru.ok.android.externcalls.sdk.events.ConversationEventsListener
    public void onDestroyed(String str) {
        Iterator<E> it = iterator();
        while (it.hasNext()) {
            ((ConversationEventsListener) it.next()).onDestroyed(str);
        }
    }

    @Override // ru.ok.android.externcalls.sdk.events.ConversationEventsListener
    public void onDestroyed(ConversationDestroyedInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        Iterator<E> it = iterator();
        while (it.hasNext()) {
            ((ConversationEventsListener) it.next()).onDestroyed(info);
        }
    }

    @Override // ru.ok.android.externcalls.sdk.events.ConversationEventsListener
    public void onDisconnected() {
        Iterator<E> it = iterator();
        while (it.hasNext()) {
            ((ConversationEventsListener) it.next()).onDisconnected();
        }
    }

    @Override // ru.ok.android.externcalls.sdk.events.ConversationEventsListener
    public void onJoinLinkUpdated(String link) {
        Intrinsics.checkNotNullParameter(link, "link");
        Iterator<E> it = iterator();
        while (it.hasNext()) {
            ((ConversationEventsListener) it.next()).onJoinLinkUpdated(link);
        }
    }

    @Override // ru.ok.android.externcalls.sdk.events.ConversationEventsListener
    public void onLocalMediaChanged() {
        Iterator<E> it = iterator();
        while (it.hasNext()) {
            ((ConversationEventsListener) it.next()).onLocalMediaChanged();
        }
    }

    @Override // ru.ok.android.externcalls.sdk.events.ConversationEventsListener
    public void onMeInWaitingRoomChanged(boolean z) {
        Iterator<E> it = iterator();
        while (it.hasNext()) {
            ((ConversationEventsListener) it.next()).onMeInWaitingRoomChanged(z);
        }
    }

    @Override // ru.ok.android.externcalls.sdk.events.ConversationEventsListener
    public void onMicChanged(boolean z) {
        Iterator<E> it = iterator();
        while (it.hasNext()) {
            ((ConversationEventsListener) it.next()).onMicChanged(z);
        }
    }

    @Override // ru.ok.android.externcalls.sdk.events.ConversationEventsListener
    public void onMicrophoneForciblyMuted() {
        Iterator<E> it = iterator();
        while (it.hasNext()) {
            ((ConversationEventsListener) it.next()).onMicrophoneForciblyMuted();
        }
    }

    @Override // ru.ok.android.externcalls.sdk.events.ConversationEventsListener
    public void onMigratedToServerTopology() {
        Iterator<E> it = iterator();
        while (it.hasNext()) {
            ((ConversationEventsListener) it.next()).onMigratedToServerTopology();
        }
    }

    @Override // ru.ok.android.externcalls.sdk.events.ConversationEventsListener
    public void onMuteChanged(MuteEvent muteEvent) {
        Intrinsics.checkNotNullParameter(muteEvent, "muteEvent");
        Iterator<E> it = iterator();
        while (it.hasNext()) {
            ((ConversationEventsListener) it.next()).onMuteChanged(muteEvent);
        }
    }

    @Override // ru.ok.android.externcalls.sdk.events.ConversationEventsListener
    public void onMuteStateInitialized(MuteEvent muteEvent) {
        Intrinsics.checkNotNullParameter(muteEvent, "muteEvent");
        Iterator<E> it = iterator();
        while (it.hasNext()) {
            ((ConversationEventsListener) it.next()).onMuteStateInitialized(muteEvent);
        }
    }

    @Override // ru.ok.android.externcalls.sdk.events.ConversationEventsListener
    public void onOpponentFingerprintChanged(long j) {
        Iterator<E> it = iterator();
        while (it.hasNext()) {
            ((ConversationEventsListener) it.next()).onOpponentFingerprintChanged(j);
        }
    }

    @Override // ru.ok.android.externcalls.sdk.events.ConversationEventsListener
    public void onOpponentMediaChanged() {
        Iterator<E> it = iterator();
        while (it.hasNext()) {
            ((ConversationEventsListener) it.next()).onOpponentMediaChanged();
        }
    }

    @Override // ru.ok.android.externcalls.sdk.events.ConversationEventsListener
    public void onOpponentRegistered() {
        Iterator<E> it = iterator();
        while (it.hasNext()) {
            ((ConversationEventsListener) it.next()).onOpponentRegistered();
        }
    }

    @Override // ru.ok.android.externcalls.sdk.events.ConversationEventsListener
    public void onParticipantsAdded(List participants) {
        Intrinsics.checkNotNullParameter(participants, "participants");
        Iterator<E> it = iterator();
        while (it.hasNext()) {
            ((ConversationEventsListener) it.next()).onParticipantsAdded(participants);
        }
    }

    @Override // ru.ok.android.externcalls.sdk.events.ConversationEventsListener
    public void onParticipantsChanged(List participants) {
        Intrinsics.checkNotNullParameter(participants, "participants");
        Iterator<E> it = iterator();
        while (it.hasNext()) {
            ((ConversationEventsListener) it.next()).onParticipantsChanged(participants);
        }
    }

    @Override // ru.ok.android.externcalls.sdk.events.ConversationEventsListener
    public void onParticipantsDeAnonymized(List deAnonymizedlParticipants, Map deAnonymizedToOriginalIds) {
        Intrinsics.checkNotNullParameter(deAnonymizedlParticipants, "deAnonymizedlParticipants");
        Intrinsics.checkNotNullParameter(deAnonymizedToOriginalIds, "deAnonymizedToOriginalIds");
        Iterator<E> it = iterator();
        while (it.hasNext()) {
            ((ConversationEventsListener) it.next()).onParticipantsDeAnonymized(deAnonymizedlParticipants, deAnonymizedToOriginalIds);
        }
    }

    @Override // ru.ok.android.externcalls.sdk.events.ConversationEventsListener
    public void onParticipantsRemoved(List participants) {
        Intrinsics.checkNotNullParameter(participants, "participants");
        Iterator<E> it = iterator();
        while (it.hasNext()) {
            ((ConversationEventsListener) it.next()).onParticipantsRemoved(participants);
        }
    }

    @Override // ru.ok.android.externcalls.sdk.events.ConversationEventsListener
    public void onParticipantsUpdated(Collection participants) {
        Intrinsics.checkNotNullParameter(participants, "participants");
        Iterator<E> it = iterator();
        while (it.hasNext()) {
            ((ConversationEventsListener) it.next()).onParticipantsUpdated(participants);
        }
    }

    @Override // ru.ok.android.externcalls.sdk.events.ConversationEventsListener
    public void onPinChanged(ConversationParticipant conversationParticipant, boolean z) {
        Iterator<E> it = iterator();
        while (it.hasNext()) {
            ((ConversationEventsListener) it.next()).onPinChanged(conversationParticipant, z);
        }
    }

    @Override // ru.ok.android.externcalls.sdk.events.ConversationEventsListener
    public void onRateCall(RateCallData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        Iterator<E> it = iterator();
        while (it.hasNext()) {
            ((ConversationEventsListener) it.next()).onRateCall(data);
        }
    }

    @Override // ru.ok.android.externcalls.sdk.events.ConversationEventsListener
    public void onRecurringChanged(boolean z) {
        Iterator<E> it = iterator();
        while (it.hasNext()) {
            ((ConversationEventsListener) it.next()).onRecurringChanged(z);
        }
    }

    @Override // ru.ok.android.externcalls.sdk.events.ConversationEventsListener
    public void onRolesChanged(ConversationParticipant conversationParticipant) {
        Intrinsics.checkNotNullParameter(conversationParticipant, "conversationParticipant");
        Iterator<E> it = iterator();
        while (it.hasNext()) {
            ((ConversationEventsListener) it.next()).onRolesChanged(conversationParticipant);
        }
    }

    @Override // ru.ok.android.externcalls.sdk.events.ConversationEventsListener
    public void onStateChanged(ConversationParticipant id, CallParticipant.ParticipantState newState) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(newState, "newState");
        Iterator<E> it = iterator();
        while (it.hasNext()) {
            ((ConversationEventsListener) it.next()).onStateChanged(id, newState);
        }
    }

    @Override // ru.ok.android.externcalls.sdk.events.ConversationEventsListener
    public void onWaitForAdminEnabled() {
        Iterator<E> it = iterator();
        while (it.hasNext()) {
            ((ConversationEventsListener) it.next()).onWaitForAdminEnabled();
        }
    }

    @Override // ru.ok.android.externcalls.sdk.events.ConversationEventsListener
    public void onWaitingRoomEnabledChanged(boolean z) {
        Iterator<E> it = iterator();
        while (it.hasNext()) {
            ((ConversationEventsListener) it.next()).onWaitingRoomEnabledChanged(z);
        }
    }

    @Override // ru.ok.android.externcalls.sdk.events.ConversationEventsListener
    public void onWaitingRoomParticipantsChanged(WaitingRoomParticipantsUpdate data) {
        Intrinsics.checkNotNullParameter(data, "data");
        Iterator<E> it = iterator();
        while (it.hasNext()) {
            ((ConversationEventsListener) it.next()).onWaitingRoomParticipantsChanged(data);
        }
    }
}
