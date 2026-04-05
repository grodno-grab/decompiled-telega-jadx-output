package ru.ok.android.externcalls.sdk.participant;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import ru.ok.android.externcalls.sdk.Conversation;
import ru.ok.android.externcalls.sdk.id.IdMappingWrapper;
import ru.ok.android.externcalls.sdk.id.ParticipantId;
import ru.ok.android.externcalls.sdk.participant.AddParticipantsCommands;
import ru.ok.android.externcalls.sdk.participant.add.AddParticipantsFailedException;
import ru.ok.android.externcalls.sdk.participant.add.AddParticipantsResult;
import ru.ok.android.externcalls.sdk.signaling.SignalingProvider;
import ru.ok.android.webrtc.Call;
import ru.ok.android.webrtc.participant.CallExternalId;
import ru.ok.android.webrtc.participant.CallParticipant;
import ru.ok.android.webrtc.signaling.api.Signaling;
import ru.ok.android.webrtc.signaling.api.SignalingProtocol;
import ru.ok.android.webrtc.signaling.command.SignalingCommand;

/* JADX INFO: compiled from: AddParticipantsCommands.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class AddParticipantsCommands {
    private final Call call;
    private final IdMappingWrapper mappings;
    private final SignalingProvider signalingProvider;
    private final Function0 stateProvider;

    public AddParticipantsCommands(SignalingProvider signalingProvider, Call call, IdMappingWrapper mappings, Function0 stateProvider) {
        Intrinsics.checkNotNullParameter(signalingProvider, "signalingProvider");
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(mappings, "mappings");
        Intrinsics.checkNotNullParameter(stateProvider, "stateProvider");
        this.signalingProvider = signalingProvider;
        this.call = call;
        this.mappings = mappings;
        this.stateProvider = stateProvider;
    }

    public final void addParticipants(Collection participantsIds, Boolean bool, boolean z, Function1 function1, Function1 function12) {
        Intrinsics.checkNotNullParameter(participantsIds, "participantsIds");
        if (this.stateProvider.invoke() == Conversation.State.Finished) {
            return;
        }
        withSignaling$default(this, null, new AnonymousClass1(participantsIds, bool, z, this, function1, function12), 1, null);
    }

    /* JADX INFO: renamed from: ru.ok.android.externcalls.sdk.participant.AddParticipantsCommands$addParticipants$1, reason: invalid class name */
    /* JADX INFO: compiled from: AddParticipantsCommands.kt */
    static final class AnonymousClass1 extends Lambda implements Function1 {
        final /* synthetic */ boolean $isShowChatHistory;
        final /* synthetic */ Boolean $isUnban;
        final /* synthetic */ Function1 $onError;
        final /* synthetic */ Function1 $onSuccess;
        final /* synthetic */ Collection $participantsIds;
        final /* synthetic */ AddParticipantsCommands this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Collection collection, Boolean bool, boolean z, AddParticipantsCommands addParticipantsCommands, Function1 function1, Function1 function12) {
            super(1);
            this.$participantsIds = collection;
            this.$isUnban = bool;
            this.$isShowChatHistory = z;
            this.this$0 = addParticipantsCommands;
            this.$onSuccess = function1;
            this.$onError = function12;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Signaling) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(Signaling signaling) {
            Intrinsics.checkNotNullParameter(signaling, "signaling");
            try {
                SignalingCommand signalingCommandCreateAddParticipants = SignalingProtocol.createAddParticipants(this.$participantsIds, this.$isUnban, this.$isShowChatHistory);
                ListenerAddParticipantsResponse listenerAddParticipantsResponse = new ListenerAddParticipantsResponse(this.this$0, this.$onSuccess, this.$onError, null, 4, null);
                final Function1 function1 = this.$onError;
                final AddParticipantsCommands addParticipantsCommands = this.this$0;
                signaling.send(signalingCommandCreateAddParticipants, listenerAddParticipantsResponse, new Signaling.Listener() { // from class: ru.ok.android.externcalls.sdk.participant.AddParticipantsCommands$addParticipants$1$$ExternalSyntheticLambda0
                    @Override // ru.ok.android.webrtc.signaling.api.Signaling.Listener
                    public final void onResponse(JSONObject jSONObject) {
                        AddParticipantsCommands.AnonymousClass1.invoke$lambda$0(function1, addParticipantsCommands, jSONObject);
                    }
                });
            } catch (JSONException e) {
                Function1 function12 = this.$onError;
                if (function12 != null) {
                    function12.invoke(new RuntimeException("add.participant", e));
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$0(Function1 function1, AddParticipantsCommands this$0, JSONObject jSONObject) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            if (function1 != null) {
                Intrinsics.checkNotNull(jSONObject);
                function1.invoke(this$0.parseAddError(jSONObject));
            }
        }
    }

    public final void addParticipantsExtIds(Collection participantsIds, Boolean bool, boolean z, Function1 function1, Function1 function12) {
        Intrinsics.checkNotNullParameter(participantsIds, "participantsIds");
        if (this.stateProvider.invoke() == Conversation.State.Finished) {
            return;
        }
        withSignaling$default(this, null, new C08731(participantsIds, bool, z, this, function1, function12), 1, null);
    }

    /* JADX INFO: renamed from: ru.ok.android.externcalls.sdk.participant.AddParticipantsCommands$addParticipantsExtIds$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AddParticipantsCommands.kt */
    static final class C08731 extends Lambda implements Function1 {
        final /* synthetic */ boolean $isShowChatHistory;
        final /* synthetic */ Boolean $isUnban;
        final /* synthetic */ Function1 $onError;
        final /* synthetic */ Function1 $onSuccess;
        final /* synthetic */ Collection $participantsIds;
        final /* synthetic */ AddParticipantsCommands this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08731(Collection collection, Boolean bool, boolean z, AddParticipantsCommands addParticipantsCommands, Function1 function1, Function1 function12) {
            super(1);
            this.$participantsIds = collection;
            this.$isUnban = bool;
            this.$isShowChatHistory = z;
            this.this$0 = addParticipantsCommands;
            this.$onSuccess = function1;
            this.$onError = function12;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((Signaling) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(Signaling signaling) {
            Intrinsics.checkNotNullParameter(signaling, "signaling");
            try {
                SignalingCommand signalingCommandCreateAddParticipantsExtIds = SignalingProtocol.createAddParticipantsExtIds(this.$participantsIds, this.$isUnban, this.$isShowChatHistory);
                ListenerAddParticipantsResponse listenerAddParticipantsResponse = this.this$0.new ListenerAddParticipantsResponse(this.$onSuccess, this.$onError, this.$participantsIds);
                final Function1 function1 = this.$onError;
                final AddParticipantsCommands addParticipantsCommands = this.this$0;
                signaling.send(signalingCommandCreateAddParticipantsExtIds, listenerAddParticipantsResponse, new Signaling.Listener() { // from class: ru.ok.android.externcalls.sdk.participant.AddParticipantsCommands$addParticipantsExtIds$1$$ExternalSyntheticLambda0
                    @Override // ru.ok.android.webrtc.signaling.api.Signaling.Listener
                    public final void onResponse(JSONObject jSONObject) {
                        AddParticipantsCommands.C08731.invoke$lambda$0(function1, addParticipantsCommands, jSONObject);
                    }
                });
            } catch (JSONException e) {
                Function1 function12 = this.$onError;
                if (function12 != null) {
                    function12.invoke(new RuntimeException("add.participant", e));
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$0(Function1 function1, AddParticipantsCommands this$0, JSONObject jSONObject) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            if (function1 != null) {
                Intrinsics.checkNotNull(jSONObject);
                function1.invoke(this$0.parseAddError(jSONObject));
            }
        }
    }

    /* JADX INFO: compiled from: AddParticipantsCommands.kt */
    private final class ListenerAddParticipantsResponse implements Signaling.Listener {
        private final Collection externalIds;
        private final Function1 onError;
        private final Function1 onSuccess;

        /* JADX INFO: compiled from: AddParticipantsCommands.kt */
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[Call.HandleParticipantAddedResult.values().length];
                try {
                    iArr[Call.HandleParticipantAddedResult.OK.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[Call.HandleParticipantAddedResult.ERROR_STATE_ACCEPTED.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public ListenerAddParticipantsResponse(Function1 function1, Function1 function12, Collection collection) {
            this.onSuccess = function1;
            this.onError = function12;
            this.externalIds = collection;
        }

        public /* synthetic */ ListenerAddParticipantsResponse(AddParticipantsCommands addParticipantsCommands, Function1 function1, Function1 function12, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : function1, (i & 2) != 0 ? null : function12, (i & 4) != 0 ? CollectionsKt.emptyList() : list);
        }

        @Override // ru.ok.android.webrtc.signaling.api.Signaling.Listener
        public void onResponse(JSONObject response) {
            List listEmptyList;
            List listEmptyList2;
            Intrinsics.checkNotNullParameter(response, "response");
            try {
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                if (response.has("participants")) {
                    JSONArray jSONArray = response.getJSONArray("participants");
                    int length = response.length();
                    for (int i = 0; i < length; i++) {
                        JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                        if (jSONObjectOptJSONObject != null) {
                            CallParticipant.ParticipantId participantIdExtractParticipantIdFromParticipant = SignalingProtocol.extractParticipantIdFromParticipant(jSONObjectOptJSONObject);
                            int i2 = WhenMappings.$EnumSwitchMapping$0[AddParticipantsCommands.this.call.onParticipantAddedToCall(participantIdExtractParticipantIdFromParticipant, jSONObjectOptJSONObject).ordinal()];
                            if (i2 == 1) {
                                Intrinsics.checkNotNull(participantIdExtractParticipantIdFromParticipant);
                                arrayList.add(participantIdExtractParticipantIdFromParticipant);
                            } else if (i2 == 2) {
                                Intrinsics.checkNotNull(participantIdExtractParticipantIdFromParticipant);
                                arrayList2.add(participantIdExtractParticipantIdFromParticipant);
                            }
                        }
                    }
                }
                Function1 function1 = this.onSuccess;
                if (function1 != null) {
                    AddParticipantsCommands addParticipantsCommands = AddParticipantsCommands.this;
                    List participantIdsFromStringArray = SignalingProtocol.getParticipantIdsFromStringArray(response, "rejectedParticipantIds");
                    if (participantIdsFromStringArray == null) {
                        participantIdsFromStringArray = CollectionsKt.emptyList();
                    }
                    List participantIdsFromStringArray2 = SignalingProtocol.getParticipantIdsFromStringArray(response, "bannedParticipantIds");
                    if (participantIdsFromStringArray2 == null) {
                        participantIdsFromStringArray2 = CollectionsKt.emptyList();
                    }
                    List participantExtIdsFromDataArray = SignalingProtocol.getParticipantExtIdsFromDataArray(response, "rejectedParticipants");
                    if (participantExtIdsFromDataArray == null) {
                        participantExtIdsFromDataArray = CollectionsKt.emptyList();
                    }
                    List participantExtIdsFromDataArray2 = SignalingProtocol.getParticipantExtIdsFromDataArray(response, "bannedParticipants");
                    if (participantExtIdsFromDataArray2 == null) {
                        participantExtIdsFromDataArray2 = CollectionsKt.emptyList();
                    }
                    if (participantExtIdsFromDataArray.isEmpty() && participantExtIdsFromDataArray2.isEmpty()) {
                        listEmptyList2 = CollectionsKt.emptyList();
                        listEmptyList = CollectionsKt.emptyList();
                    } else {
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        Collection collection = this.externalIds;
                        if (collection != null) {
                            Iterator it = collection.iterator();
                            while (it.hasNext()) {
                                CallExternalId callExternalId = (CallExternalId) it.next();
                                String id = callExternalId.getId();
                                Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
                                Iterator it2 = it;
                                linkedHashMap.put(id, new ParticipantId(callExternalId.getId(), callExternalId.getType() == CallExternalId.Type.ANONYM, callExternalId.getDeviceIndex()));
                                it = it2;
                            }
                        }
                        ArrayList arrayList3 = new ArrayList();
                        Iterator it3 = participantExtIdsFromDataArray2.iterator();
                        while (it3.hasNext()) {
                            ParticipantId participantId = (ParticipantId) linkedHashMap.get((String) it3.next());
                            if (participantId != null) {
                                arrayList3.add(participantId);
                            }
                        }
                        ArrayList arrayList4 = new ArrayList();
                        Iterator it4 = participantExtIdsFromDataArray.iterator();
                        while (it4.hasNext()) {
                            ParticipantId participantId2 = (ParticipantId) linkedHashMap.get((String) it4.next());
                            if (participantId2 != null) {
                                arrayList4.add(participantId2);
                            }
                        }
                        listEmptyList = arrayList4;
                        listEmptyList2 = arrayList3;
                    }
                    IdMappingWrapper idMappingWrapper = addParticipantsCommands.mappings;
                    ArrayList arrayList5 = new ArrayList();
                    Iterator it5 = participantIdsFromStringArray2.iterator();
                    while (it5.hasNext()) {
                        ParticipantId byInternal = idMappingWrapper.getByInternal((CallParticipant.ParticipantId) it5.next());
                        if (byInternal != null) {
                            arrayList5.add(byInternal);
                        }
                    }
                    List listPlus = CollectionsKt.plus((Collection) arrayList5, (Iterable) listEmptyList2);
                    IdMappingWrapper idMappingWrapper2 = addParticipantsCommands.mappings;
                    ArrayList arrayList6 = new ArrayList();
                    Iterator it6 = participantIdsFromStringArray.iterator();
                    while (it6.hasNext()) {
                        ParticipantId byInternal2 = idMappingWrapper2.getByInternal((CallParticipant.ParticipantId) it6.next());
                        if (byInternal2 != null) {
                            arrayList6.add(byInternal2);
                        }
                    }
                    List listPlus2 = CollectionsKt.plus((Collection) arrayList6, (Iterable) listEmptyList);
                    IdMappingWrapper idMappingWrapper3 = addParticipantsCommands.mappings;
                    ArrayList arrayList7 = new ArrayList();
                    Iterator it7 = arrayList.iterator();
                    while (it7.hasNext()) {
                        ParticipantId byInternal3 = idMappingWrapper3.getByInternal((CallParticipant.ParticipantId) it7.next());
                        if (byInternal3 != null) {
                            arrayList7.add(byInternal3);
                        }
                    }
                    IdMappingWrapper idMappingWrapper4 = addParticipantsCommands.mappings;
                    ArrayList arrayList8 = new ArrayList();
                    Iterator it8 = arrayList2.iterator();
                    while (it8.hasNext()) {
                        ParticipantId byInternal4 = idMappingWrapper4.getByInternal((CallParticipant.ParticipantId) it8.next());
                        if (byInternal4 != null) {
                            arrayList8.add(byInternal4);
                        }
                    }
                    function1.invoke(new AddParticipantsResult(arrayList7, arrayList8, listPlus2, listPlus));
                }
            } catch (JSONException e) {
                Function1 function12 = this.onError;
                if (function12 != null) {
                    function12.invoke(new RuntimeException("add.participant.success", e));
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AddParticipantsFailedException parseAddError(JSONObject jSONObject) {
        String strOptString = jSONObject.optString("message");
        if (strOptString == null) {
            strOptString = "Add participants error: " + jSONObject;
        }
        return new AddParticipantsFailedException(strOptString);
    }

    static /* synthetic */ void withSignaling$default(AddParticipantsCommands addParticipantsCommands, Function1 function1, Function1 function12, int i, Object obj) {
        if ((i & 1) != 0) {
            function1 = null;
        }
        addParticipantsCommands.withSignaling(function1, function12);
    }

    private final void withSignaling(Function1 function1, Function1 function12) {
        Signaling signaling = this.signalingProvider.getSignaling();
        if (signaling != null) {
            function12.invoke(signaling);
        } else if (function1 != null) {
            function1.invoke(new IllegalStateException("Conversation is not prepared or already destroyed"));
        }
    }
}
