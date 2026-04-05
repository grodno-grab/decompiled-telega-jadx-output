package ru.ok.android.externcalls.sdk.participant.state.internal;

import android.os.Handler;
import androidx.appcompat.app.WindowDecorActionBar$$ExternalSyntheticThrowCCEIfNotNull0;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import ru.ok.android.externcalls.sdk.ConversationParticipant;
import ru.ok.android.externcalls.sdk.events.ConversationEventsListener;
import ru.ok.android.externcalls.sdk.id.ParticipantId;
import ru.ok.android.externcalls.sdk.participant.collection.ParticipantStore;
import ru.ok.android.webrtc.participant.CallParticipant;
import ru.ok.android.webrtc.sessionroom.SessionRoomId;
import ru.ok.android.webrtc.signaling.api.Signaling;

/* JADX INFO: compiled from: ParticipantStatesManagerImpl.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class ParticipantStatesManagerImpl {
    private final Map listenersMap;
    private final Handler mainThreadHandler;
    private final ParticipantStateChanger participantStateChanger;
    private final ConversationEventsListener stateListener;
    private final Map statesMap;
    private final ParticipantStore store;
    public static final Companion Companion = new Companion(null);
    private static final StateValue STATE_ON = StateValue.ON;
    private static final StateValue STATE_OFF = StateValue.OFF;

    public ParticipantStatesManagerImpl(ParticipantStore store, ParticipantStateChanger participantStateChanger, ConversationEventsListener stateListener, Handler mainThreadHandler) {
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(participantStateChanger, "participantStateChanger");
        Intrinsics.checkNotNullParameter(stateListener, "stateListener");
        Intrinsics.checkNotNullParameter(mainThreadHandler, "mainThreadHandler");
        this.store = store;
        this.participantStateChanger = participantStateChanger;
        this.stateListener = stateListener;
        this.mainThreadHandler = mainThreadHandler;
        this.statesMap = new LinkedHashMap();
        this.listenersMap = new LinkedHashMap();
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: ParticipantStatesManagerImpl.kt */
    public static final class State {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ State[] $VALUES;
        private final String key;
        public static final State HAND_RAISED = new State("HAND_RAISED", 0, "hand");
        public static final State ASSISTANCE_REQUESTED = new State("ASSISTANCE_REQUESTED", 1, "drat");

        private static final /* synthetic */ State[] $values() {
            return new State[]{HAND_RAISED, ASSISTANCE_REQUESTED};
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static State valueOf(String str) {
            return (State) Enum.valueOf(State.class, str);
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }

        private State(String str, int i, String str2) {
            this.key = str2;
        }

        public final String getKey() {
            return this.key;
        }

        static {
            State[] stateArr$values = $values();
            $VALUES = stateArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(stateArr$values);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: ParticipantStatesManagerImpl.kt */
    public static final class StateValue {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ StateValue[] $VALUES;
        private final String value;
        public static final StateValue ON = new StateValue("ON", 0, "1");
        public static final StateValue OFF = new StateValue("OFF", 1, CommonUrlParts.Values.FALSE_INTEGER);

        private static final /* synthetic */ StateValue[] $values() {
            return new StateValue[]{ON, OFF};
        }

        public static StateValue valueOf(String str) {
            return (StateValue) Enum.valueOf(StateValue.class, str);
        }

        public static StateValue[] values() {
            return (StateValue[]) $VALUES.clone();
        }

        private StateValue(String str, int i, String str2) {
            this.value = str2;
        }

        public final String getValue() {
            return this.value;
        }

        static {
            StateValue[] stateValueArr$values = $values();
            $VALUES = stateValueArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(stateValueArr$values);
        }
    }

    public final void onStateChanged(CallParticipant.ParticipantId participantId, CallParticipant.ParticipantState newState) {
        final ParticipantId external;
        Intrinsics.checkNotNullParameter(participantId, "participantId");
        Intrinsics.checkNotNullParameter(newState, "newState");
        for (State state : State.getEntries()) {
            CallParticipant.ParticipantState.ParticipantStateItem participantStateItem = (CallParticipant.ParticipantState.ParticipantStateItem) newState.items.get(state.getKey());
            Object obj = null;
            String str = participantStateItem != null ? participantStateItem.value : null;
            if (Intrinsics.areEqual(str, "1")) {
                Map map = this.statesMap;
                Object linkedHashMap = map.get(state);
                if (linkedHashMap == null) {
                    linkedHashMap = new LinkedHashMap();
                    map.put(state, linkedHashMap);
                }
                ((Map) linkedHashMap).put(participantId, Long.valueOf(participantStateItem.updateTs));
                final ParticipantId external2 = toExternal(participantId);
                if (external2 != null) {
                    final boolean z = true;
                    final long j = participantStateItem.updateTs;
                    obj = new Object(external2, z, j) { // from class: ru.ok.android.externcalls.sdk.participant.state.ParticipantStatesManager$ParticipantStateChange
                        private final boolean isOn;
                        private final ParticipantId participantId;
                        private final long updateTs;

                        public boolean equals(Object obj2) {
                            if (this == obj2) {
                                return true;
                            }
                            if (!(obj2 instanceof ParticipantStatesManager$ParticipantStateChange)) {
                                return false;
                            }
                            ParticipantStatesManager$ParticipantStateChange participantStatesManager$ParticipantStateChange = (ParticipantStatesManager$ParticipantStateChange) obj2;
                            return Intrinsics.areEqual(this.participantId, participantStatesManager$ParticipantStateChange.participantId) && this.isOn == participantStatesManager$ParticipantStateChange.isOn && this.updateTs == participantStatesManager$ParticipantStateChange.updateTs;
                        }

                        public int hashCode() {
                            return (((this.participantId.hashCode() * 31) + Boolean.hashCode(this.isOn)) * 31) + Long.hashCode(this.updateTs);
                        }

                        public String toString() {
                            return "ParticipantStateChange(participantId=" + this.participantId + ", isOn=" + this.isOn + ", updateTs=" + this.updateTs + ")";
                        }

                        {
                            Intrinsics.checkNotNullParameter(external2, "participantId");
                            this.participantId = external2;
                            this.isOn = z;
                            this.updateTs = j;
                        }
                    };
                }
            } else if (Intrinsics.areEqual(str, CommonUrlParts.Values.FALSE_INTEGER)) {
                Map map2 = (Map) this.statesMap.get(state);
                if ((map2 != null ? (Long) map2.remove(participantId) : null) != null && (external = toExternal(participantId)) != null) {
                    final boolean z2 = false;
                    final long j2 = 0;
                    obj = new Object(external, z2, j2) { // from class: ru.ok.android.externcalls.sdk.participant.state.ParticipantStatesManager$ParticipantStateChange
                        private final boolean isOn;
                        private final ParticipantId participantId;
                        private final long updateTs;

                        public boolean equals(Object obj2) {
                            if (this == obj2) {
                                return true;
                            }
                            if (!(obj2 instanceof ParticipantStatesManager$ParticipantStateChange)) {
                                return false;
                            }
                            ParticipantStatesManager$ParticipantStateChange participantStatesManager$ParticipantStateChange = (ParticipantStatesManager$ParticipantStateChange) obj2;
                            return Intrinsics.areEqual(this.participantId, participantStatesManager$ParticipantStateChange.participantId) && this.isOn == participantStatesManager$ParticipantStateChange.isOn && this.updateTs == participantStatesManager$ParticipantStateChange.updateTs;
                        }

                        public int hashCode() {
                            return (((this.participantId.hashCode() * 31) + Boolean.hashCode(this.isOn)) * 31) + Long.hashCode(this.updateTs);
                        }

                        public String toString() {
                            return "ParticipantStateChange(participantId=" + this.participantId + ", isOn=" + this.isOn + ", updateTs=" + this.updateTs + ")";
                        }

                        {
                            Intrinsics.checkNotNullParameter(external, "participantId");
                            this.participantId = external;
                            this.isOn = z2;
                            this.updateTs = j2;
                        }
                    };
                }
            }
            if (obj != null) {
                WindowDecorActionBar$$ExternalSyntheticThrowCCEIfNotNull0.m(this.listenersMap.get(state));
            }
        }
    }

    public final void onParticipantsRemoved(List participants) {
        Intrinsics.checkNotNullParameter(participants, "participants");
        Iterator it = participants.iterator();
        while (it.hasNext()) {
            ConversationParticipant conversationParticipant = (ConversationParticipant) it.next();
            Iterator it2 = this.statesMap.values().iterator();
            while (it2.hasNext()) {
                ((Map) it2.next()).remove(conversationParticipant.getInternalId());
            }
        }
    }

    public static /* synthetic */ void updateMyStates$default(ParticipantStatesManagerImpl participantStatesManagerImpl, Map map, Signaling.Listener listener, Signaling.Listener listener2, int i, Object obj) {
        if ((i & 2) != 0) {
            listener = null;
        }
        if ((i & 4) != 0) {
            listener2 = null;
        }
        participantStatesManagerImpl.updateMyStates(map, listener, listener2);
    }

    public final void updateMyStates(Map states, Signaling.Listener listener, Signaling.Listener listener2) {
        Intrinsics.checkNotNullParameter(states, "states");
        CallParticipant.ParticipantId internalId = this.store.getMe().getInternalId();
        if (internalId == null) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : states.entrySet()) {
            Object value = entry.getValue();
            Map map = (Map) this.statesMap.get(entry.getKey());
            if (value != mapBooleanFlagToStateValue(map != null ? map.containsKey(internalId) : false)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        ArrayList arrayList = new ArrayList(linkedHashMap.size());
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            arrayList.add(TuplesKt.to(((State) entry2.getKey()).getKey(), ((StateValue) entry2.getValue()).getValue()));
        }
        updateOwnStateInternal(MapsKt.toMap(arrayList), listener, listener2);
    }

    public static /* synthetic */ void resetStates$default(ParticipantStatesManagerImpl participantStatesManagerImpl, State state, SessionRoomId.Room room, Signaling.Listener listener, Signaling.Listener listener2, int i, Object obj) {
        if ((i & 4) != 0) {
            listener = null;
        }
        if ((i & 8) != 0) {
            listener2 = null;
        }
        participantStatesManagerImpl.resetStates(state, room, listener, listener2);
    }

    public final void resetStates(State state, SessionRoomId.Room roomId, Signaling.Listener listener, Signaling.Listener listener2) {
        Set setKeySet;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Map map = (Map) this.statesMap.get(state);
        if (map == null || (setKeySet = map.keySet()) == null) {
            return;
        }
        Collection participants = this.store.getParticipants(roomId);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(participants, 10));
        Iterator it = participants.iterator();
        while (it.hasNext()) {
            arrayList.add(((ConversationParticipant) it.next()).getInternalId());
        }
        Set set = CollectionsKt.toSet(arrayList);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : setKeySet) {
            if (set.contains((CallParticipant.ParticipantId) obj)) {
                arrayList2.add(obj);
            }
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            this.participantStateChanger.changeParticipantState((CallParticipant.ParticipantId) it2.next(), MapsKt.mapOf(TuplesKt.to(state.getKey(), CommonUrlParts.Values.FALSE_INTEGER)), listener, listener2);
        }
    }

    public static /* synthetic */ void updateOwnState$default(ParticipantStatesManagerImpl participantStatesManagerImpl, State state, StateValue stateValue, Signaling.Listener listener, Signaling.Listener listener2, int i, Object obj) {
        if ((i & 4) != 0) {
            listener = null;
        }
        if ((i & 8) != 0) {
            listener2 = null;
        }
        participantStatesManagerImpl.updateOwnState(state, stateValue, listener, listener2);
    }

    public final void updateOwnState(State state, StateValue isOn, Signaling.Listener listener, Signaling.Listener listener2) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(isOn, "isOn");
        updateMyStates(MapsKt.mapOf(TuplesKt.to(state, isOn)), listener, listener2);
    }

    public final boolean isOwnStateOn(State state) {
        Intrinsics.checkNotNullParameter(state, "state");
        ParticipantId externalId = this.store.getMe().getExternalId();
        if (externalId == null) {
            return false;
        }
        return isParticipantStateOn(externalId, state);
    }

    public boolean isAssistanceRequested() {
        return isOwnStateOn(State.ASSISTANCE_REQUESTED);
    }

    public void setAssistanceRequested(boolean z) {
        updateOwnState$default(this, State.ASSISTANCE_REQUESTED, z ? STATE_ON : STATE_OFF, null, null, 12, null);
    }

    public final void release() {
        Iterator it = this.listenersMap.values().iterator();
        if (!it.hasNext()) {
            this.listenersMap.clear();
        } else {
            WindowDecorActionBar$$ExternalSyntheticThrowCCEIfNotNull0.m(it.next());
            throw null;
        }
    }

    private final boolean isParticipantStateOn(ParticipantId participantId, State state) {
        Map map = (Map) this.statesMap.get(state);
        if (map != null) {
            return map.containsKey(toInternal(participantId));
        }
        return false;
    }

    private final void updateOwnStateInternal(final Map map, final Signaling.Listener listener, Signaling.Listener listener2) {
        if (map.isEmpty()) {
            return;
        }
        this.participantStateChanger.changeMyState(map, new Signaling.Listener() { // from class: ru.ok.android.externcalls.sdk.participant.state.internal.ParticipantStatesManagerImpl$$ExternalSyntheticLambda0
            @Override // ru.ok.android.webrtc.signaling.api.Signaling.Listener
            public final void onResponse(JSONObject jSONObject) {
                ParticipantStatesManagerImpl.updateOwnStateInternal$lambda$19(listener, this, map, jSONObject);
            }
        }, listener2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateOwnStateInternal$lambda$19(Signaling.Listener listener, ParticipantStatesManagerImpl this$0, Map updates, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(updates, "$updates");
        if (listener != null) {
            listener.onResponse(jSONObject);
        }
        this$0.updateOwnStateInternal(updates);
    }

    private final void updateOwnStateInternal(Map map) {
        ConversationParticipant me2 = this.store.getMe();
        CallParticipant.ParticipantId internalId = me2.getInternalId();
        CallParticipant.ParticipantState participantState = new CallParticipant.ParticipantState(internalId);
        long jCurrentTimeMillis = System.currentTimeMillis();
        for (Map.Entry entry : map.entrySet()) {
            participantState.add((String) entry.getKey(), (String) entry.getValue(), jCurrentTimeMillis);
        }
        this.stateListener.onStateChanged(me2, participantState);
        Intrinsics.checkNotNull(internalId);
        onStateChanged(internalId, participantState);
    }

    private final StateValue mapBooleanFlagToStateValue(boolean z) {
        return z ? STATE_ON : STATE_OFF;
    }

    private final ParticipantId toExternal(CallParticipant.ParticipantId participantId) {
        ConversationParticipant byInternal = this.store.getByInternal(participantId);
        if (byInternal != null) {
            return byInternal.getExternalId();
        }
        return null;
    }

    private final CallParticipant.ParticipantId toInternal(ParticipantId participantId) {
        ConversationParticipant conversationParticipant = this.store.get(participantId);
        if (conversationParticipant != null) {
            return conversationParticipant.getInternalId();
        }
        return null;
    }

    /* JADX INFO: compiled from: ParticipantStatesManagerImpl.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final StateValue getSTATE_OFF() {
            return ParticipantStatesManagerImpl.STATE_OFF;
        }
    }
}
