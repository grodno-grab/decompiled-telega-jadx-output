package ru.ok.android.externcalls.sdk;

import java.util.Collection;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.sdk.audio.MicrophoneManager;
import ru.ok.android.externcalls.sdk.events.ConversationEventsListener;
import ru.ok.android.externcalls.sdk.id.ParticipantId;
import ru.ok.android.externcalls.sdk.net.NetworkConnectionManager;
import ru.ok.android.externcalls.sdk.participant.add.AddParticipantsResult;
import ru.ok.android.externcalls.sdk.participant.collection.ParticipantCollection;
import ru.ok.android.externcalls.sdk.video.CameraManager;
import ru.ok.android.externcalls.sdk.video.DisplayLayoutSender;
import ru.ok.android.externcalls.sdk.video.ScreenCaptureManager;
import ru.ok.android.externcalls.sdk.video.VideoRenderManager;
import ru.ok.android.webrtc.hangup.HangupParameters;

/* JADX INFO: compiled from: Conversation.kt */
/* JADX INFO: loaded from: classes5.dex */
public interface Conversation {
    void addParticipants(Collection collection, Boolean bool, boolean z, Function1 function1, Function1 function12);

    void connect();

    CameraManager getCameraManager();

    String getConversationId();

    DisplayLayoutSender getDisplayLayoutSender();

    String getJoinLink();

    ConversationParticipant getMe();

    MicrophoneManager getMicrophoneManager();

    NetworkConnectionManager getNetworkConnectionManager();

    ParticipantCollection getParticipants();

    ScreenCaptureManager getScreenCaptureManager();

    State getState();

    VideoRenderManager getVideoRenderManager();

    void hangup(HangupParameters hangupParameters);

    void init();

    boolean isMeCreatorOrAdmin();

    boolean isPrepared();

    void release();

    void removeEventsListener(ConversationEventsListener conversationEventsListener);

    void removeParticipant(ParticipantId participantId, boolean z);

    void setMuteState(ParticipantId participantId, boolean z);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: Conversation.kt */
    public static final class CallType {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ CallType[] $VALUES;
        public static final CallType Incoming = new CallType("Incoming", 0);
        public static final CallType Outgoing = new CallType("Outgoing", 1);
        public static final CallType Join = new CallType("Join", 2);

        private static final /* synthetic */ CallType[] $values() {
            return new CallType[]{Incoming, Outgoing, Join};
        }

        public static CallType valueOf(String str) {
            return (CallType) Enum.valueOf(CallType.class, str);
        }

        public static CallType[] values() {
            return (CallType[]) $VALUES.clone();
        }

        private CallType(String str, int i) {
        }

        static {
            CallType[] callTypeArr$values = $values();
            $VALUES = callTypeArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(callTypeArr$values);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: Conversation.kt */
    public static final class State {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ State[] $VALUES;
        private final int order;
        public static final State None = new State("None", 0, 0);
        public static final State Preparing = new State("Preparing", 1, 1);
        public static final State Starting = new State("Starting", 2, 2);
        public static final State Connecting = new State("Connecting", 3, 3);
        public static final State Connected = new State("Connected", 4, 4);
        public static final State Finished = new State("Finished", 5, 5);

        private static final /* synthetic */ State[] $values() {
            return new State[]{None, Preparing, Starting, Connecting, Connected, Finished};
        }

        public static State valueOf(String str) {
            return (State) Enum.valueOf(State.class, str);
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }

        private State(String str, int i, int i2) {
            this.order = i2;
        }

        static {
            State[] stateArr$values = $values();
            $VALUES = stateArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(stateArr$values);
        }
    }

    static /* synthetic */ void addParticipants$default(Conversation conversation, Collection collection, Boolean bool, boolean z, Function1 function1, Function1 function12, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addParticipants");
        }
        if ((i & 4) != 0) {
            z = false;
        }
        boolean z2 = z;
        if ((i & 8) != 0) {
            function1 = new Function1() { // from class: ru.ok.android.externcalls.sdk.Conversation.addParticipants.1
                public final void invoke(AddParticipantsResult it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                    invoke((AddParticipantsResult) obj2);
                    return Unit.INSTANCE;
                }
            };
        }
        Function1 function13 = function1;
        if ((i & 16) != 0) {
            function12 = null;
        }
        conversation.addParticipants(collection, bool, z2, function13, function12);
    }
}
