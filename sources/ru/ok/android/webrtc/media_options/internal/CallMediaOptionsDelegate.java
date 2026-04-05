package ru.ok.android.webrtc.media_options.internal;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference0Impl;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import ru.ok.android.webrtc.CallEvents;
import ru.ok.android.webrtc.CallParams;
import ru.ok.android.webrtc.LocalMediaPermissionProvider;
import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.media_options.CallMediaOptionsChangeVerifier;
import ru.ok.android.webrtc.media_options.MediaOption;
import ru.ok.android.webrtc.media_options.MediaOptionState;
import ru.ok.android.webrtc.media_options.MediaOptions;
import ru.ok.android.webrtc.media_options.internal.MutableMediaOptions;
import ru.ok.android.webrtc.participant.CallParticipant;
import ru.ok.android.webrtc.participant.CallParticipants;
import ru.ok.android.webrtc.participant.media.MuteEvent;
import ru.ok.android.webrtc.participant.media.MuteState;
import ru.ok.android.webrtc.participant.update.ParticipantAddOrUpdateParams;
import ru.ok.android.webrtc.sessionroom.SessionRoomId;
import ru.ok.android.webrtc.signaling.api.SignalingProtocol;
import ru.ok.android.webrtc.signaling.sessionroom.SessionRoomCommonParser;
import ru.ok.android.webrtc.signaling.util.JSONExtensionsKt;

/* JADX INFO: loaded from: classes5.dex */
public final class CallMediaOptionsDelegate implements CallMediaOptionsChangeVerifier {
    public final CallParticipants a;
    public final RTCLog b;
    public Function2 c;
    public final SessionRoomCommonParser d;
    public final Function0 e;
    public final LocalMediaPermissionProvider f;
    public final CallParams g;
    public final LinkedHashMap h;
    public final LinkedHashMap i;
    public MutableMediaOptions j;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class CallMediaOptionsAcceptPolicy {
        public static final CallMediaOptionsAcceptPolicy DEFAULT_TO_CALL_OPTIONS;
        public static final CallMediaOptionsAcceptPolicy DONT_DEFAULT_TO_CALL_OPTIONS;
        public static final CallMediaOptionsAcceptPolicy IGNORE_CALL_OPTIONS;
        public static final /* synthetic */ CallMediaOptionsAcceptPolicy[] a;
        public static final /* synthetic */ EnumEntries b;

        static {
            CallMediaOptionsAcceptPolicy callMediaOptionsAcceptPolicy = new CallMediaOptionsAcceptPolicy("DONT_DEFAULT_TO_CALL_OPTIONS", 0);
            DONT_DEFAULT_TO_CALL_OPTIONS = callMediaOptionsAcceptPolicy;
            CallMediaOptionsAcceptPolicy callMediaOptionsAcceptPolicy2 = new CallMediaOptionsAcceptPolicy("DEFAULT_TO_CALL_OPTIONS", 1);
            DEFAULT_TO_CALL_OPTIONS = callMediaOptionsAcceptPolicy2;
            CallMediaOptionsAcceptPolicy callMediaOptionsAcceptPolicy3 = new CallMediaOptionsAcceptPolicy("IGNORE_CALL_OPTIONS", 2);
            IGNORE_CALL_OPTIONS = callMediaOptionsAcceptPolicy3;
            CallMediaOptionsAcceptPolicy[] callMediaOptionsAcceptPolicyArr = {callMediaOptionsAcceptPolicy, callMediaOptionsAcceptPolicy2, callMediaOptionsAcceptPolicy3};
            a = callMediaOptionsAcceptPolicyArr;
            b = EnumEntriesKt.enumEntries(callMediaOptionsAcceptPolicyArr);
        }

        public CallMediaOptionsAcceptPolicy(String str, int i) {
        }

        public static CallMediaOptionsAcceptPolicy valueOf(String str) {
            return (CallMediaOptionsAcceptPolicy) Enum.valueOf(CallMediaOptionsAcceptPolicy.class, str);
        }

        public static CallMediaOptionsAcceptPolicy[] values() {
            return (CallMediaOptionsAcceptPolicy[]) a.clone();
        }
    }

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

        static {
            int[] iArr = new int[MediaOptionState.values().length];
            try {
                iArr[MediaOptionState.MUTED_PERMANENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MediaOptionState.UNMUTED_BUT_MUTED_ONCE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[CallMediaOptionsAcceptPolicy.values().length];
            try {
                iArr2[CallMediaOptionsAcceptPolicy.DEFAULT_TO_CALL_OPTIONS.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[CallMediaOptionsAcceptPolicy.DONT_DEFAULT_TO_CALL_OPTIONS.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[MediaOption.values().length];
            try {
                iArr3[MediaOption.AUDIO.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr3[MediaOption.VIDEO.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr3[MediaOption.SCREEN_SHARING.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr3[MediaOption.MOVIE_SHARING.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$2 = iArr3;
        }
    }

    public CallMediaOptionsDelegate(CallParticipants participants, RTCLog logger, Function2 sendEvent, SessionRoomCommonParser sessionRoomCommonParser, Function0 getActiveRoomId, LocalMediaPermissionProvider mediaPermissionProvider, CallParams callParams) {
        Intrinsics.checkNotNullParameter(participants, "participants");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(sendEvent, "sendEvent");
        Intrinsics.checkNotNullParameter(sessionRoomCommonParser, "sessionRoomCommonParser");
        Intrinsics.checkNotNullParameter(getActiveRoomId, "getActiveRoomId");
        Intrinsics.checkNotNullParameter(mediaPermissionProvider, "mediaPermissionProvider");
        Intrinsics.checkNotNullParameter(callParams, "callParams");
        this.a = participants;
        this.b = logger;
        this.c = sendEvent;
        this.d = sessionRoomCommonParser;
        this.e = getActiveRoomId;
        this.f = mediaPermissionProvider;
        this.g = callParams;
        this.h = new LinkedHashMap();
        this.i = new LinkedHashMap();
        this.j = new MutableMediaOptions(null, null, null, null, 15, null);
    }

    public static boolean a(MutablePropertyReference0Impl mutablePropertyReference0Impl) {
        Object obj = mutablePropertyReference0Impl.get();
        MediaOptionState mediaOptionState = MediaOptionState.MUTED_PERMANENT;
        if (obj == mediaOptionState) {
            return false;
        }
        if (mutablePropertyReference0Impl.get() == MediaOptionState.UNMUTED_BUT_MUTED_ONCE) {
            mutablePropertyReference0Impl.set(MediaOptionState.UNMUTED);
        }
        if (mutablePropertyReference0Impl.get() != MediaOptionState.MUTED_PERMANENT_BUT_UNMUTED_ONCE) {
            return true;
        }
        mutablePropertyReference0Impl.set(mediaOptionState);
        return true;
    }

    public static void b(MutablePropertyReference0Impl mutablePropertyReference0Impl) {
        MediaOptionState mediaOptionState = (MediaOptionState) mutablePropertyReference0Impl.get();
        if (mediaOptionState == MediaOptionState.MUTED_PERMANENT) {
            mutablePropertyReference0Impl.set(MediaOptionState.UNMUTED_BUT_MUTED_ONCE);
        } else if (mediaOptionState == MediaOptionState.MUTED_PERMANENT_BUT_UNMUTED_ONCE) {
            mutablePropertyReference0Impl.set(MediaOptionState.UNMUTED);
        }
    }

    public static /* synthetic */ void setupMediaOptionStatesForCurrentUser$default(CallMediaOptionsDelegate callMediaOptionsDelegate, JSONObject jSONObject, String str, Map map, boolean z, boolean z2, SessionRoomId sessionRoomId, SessionRoomId sessionRoomId2, int i, Object obj) {
        callMediaOptionsDelegate.setupMediaOptionStatesForCurrentUser(jSONObject, str, map, z, z2, sessionRoomId, (i & 64) != 0 ? null : sessionRoomId2);
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x016f A[PHI: r0
      0x016f: PHI (r0v14 java.util.List) = (r0v4 java.util.List), (r0v15 java.util.List) binds: [B:47:0x0168, B:52:0x0177] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final ru.ok.android.webrtc.media_options.internal.MutableMediaOptions createParticipantMediaOptions(org.json.JSONObject r8, ru.ok.android.webrtc.participant.CallParticipant.ParticipantId r9, java.lang.String r10, java.util.Map r11, boolean r12) {
        /*
            Method dump skipped, instruction units count: 455
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.ok.android.webrtc.media_options.internal.CallMediaOptionsDelegate.createParticipantMediaOptions(org.json.JSONObject, ru.ok.android.webrtc.participant.CallParticipant$ParticipantId, java.lang.String, java.util.Map, boolean):ru.ok.android.webrtc.media_options.internal.MutableMediaOptions");
    }

    public final Map getCallMediaOptionsDefault(SessionRoomId roomId, CallMediaOptionsAcceptPolicy callOptionsApplicationPolicy) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(callOptionsApplicationPolicy, "callOptionsApplicationPolicy");
        int i = WhenMappings.$EnumSwitchMapping$1[callOptionsApplicationPolicy.ordinal()];
        if (i == 1) {
            return getMediaOptionsForCall(roomId).toMap();
        }
        if (i != 2) {
            return MapsKt.emptyMap();
        }
        Map map = (Map) this.h.get(roomId);
        return map == null ? MapsKt.emptyMap() : map;
    }

    public final MutableMediaOptions getMediaOptionsForCall(SessionRoomId roomId) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        LinkedHashMap linkedHashMap = this.i;
        Object mutableMediaOptions = linkedHashMap.get(roomId);
        if (mutableMediaOptions == null) {
            mutableMediaOptions = new MutableMediaOptions(null, null, null, null, 15, null);
            linkedHashMap.put(roomId, mutableMediaOptions);
        }
        return (MutableMediaOptions) mutableMediaOptions;
    }

    public final MutableMediaOptions getMediaOptionsForCurrentUser() {
        return this.j;
    }

    public final boolean handleMediaOptionsForSetMuted(boolean z) {
        if (z) {
            return true;
        }
        if (!this.f.isMicrophonePermissionGranted()) {
            return false;
        }
        final MutableMediaOptions mutableMediaOptions = this.j;
        return a(new MutablePropertyReference0Impl(mutableMediaOptions) { // from class: okcalls.o
            @Override // kotlin.reflect.KProperty0
            public final Object get() {
                return ((MutableMediaOptions) this.receiver).getAudioState();
            }

            @Override // kotlin.reflect.KMutableProperty0
            public final void set(Object obj) {
                ((MutableMediaOptions) this.receiver).setAudioState((MediaOptionState) obj);
            }
        });
    }

    public final boolean handleMediaOptionsForSetScreenCapture(boolean z) {
        if (!z) {
            return true;
        }
        final MutableMediaOptions mutableMediaOptions = this.j;
        return a(new MutablePropertyReference0Impl(mutableMediaOptions) { // from class: okcalls.p
            @Override // kotlin.reflect.KProperty0
            public final Object get() {
                return ((MutableMediaOptions) this.receiver).getScreenshareState();
            }

            @Override // kotlin.reflect.KMutableProperty0
            public final void set(Object obj) {
                ((MutableMediaOptions) this.receiver).setScreenshareState((MediaOptionState) obj);
            }
        });
    }

    public final boolean handleMediaOptionsForSetVideo(boolean z) {
        if (!z) {
            return true;
        }
        if (!this.f.isCameraPermissionGranted()) {
            return false;
        }
        final MutableMediaOptions mutableMediaOptions = this.j;
        return a(new MutablePropertyReference0Impl(mutableMediaOptions) { // from class: okcalls.q
            @Override // kotlin.reflect.KProperty0
            public final Object get() {
                return ((MutableMediaOptions) this.receiver).getVideoState();
            }

            @Override // kotlin.reflect.KMutableProperty0
            public final void set(Object obj) {
                ((MutableMediaOptions) this.receiver).setVideoState((MediaOptionState) obj);
            }
        });
    }

    public final void handleMuteParticipant(JSONObject notification) {
        Intrinsics.checkNotNullParameter(notification, "notification");
        try {
            a(notification);
        } catch (JSONException e) {
            this.b.logException("CallMediaOptionsDelegate", "can't handle mute participant", e);
        }
    }

    public final void handlePinForMediaOptions(boolean z, CallParticipant.ParticipantId participantId) {
        Intrinsics.checkNotNullParameter(participantId, "participantId");
        if (z || !Intrinsics.areEqual(this.a.getCurrentUserParticipant().getParticipantId(), participantId)) {
            return;
        }
        final MutableMediaOptions mutableMediaOptions = this.j;
        MutablePropertyReference0Impl mutablePropertyReference0Impl = new MutablePropertyReference0Impl(mutableMediaOptions) { // from class: okcalls.r
            @Override // kotlin.reflect.KProperty0
            public final Object get() {
                return ((MutableMediaOptions) this.receiver).getAudioState();
            }

            @Override // kotlin.reflect.KMutableProperty0
            public final void set(Object obj) {
                ((MutableMediaOptions) this.receiver).setAudioState((MediaOptionState) obj);
            }
        };
        Object obj = mutablePropertyReference0Impl.get();
        MediaOptionState mediaOptionState = MediaOptionState.MUTED_PERMANENT;
        if (obj == mediaOptionState) {
            mutablePropertyReference0Impl.set(MediaOptionState.MUTED_PERMANENT_BUT_UNMUTED_ONCE);
        }
        final MutableMediaOptions mutableMediaOptions2 = this.j;
        MutablePropertyReference0Impl mutablePropertyReference0Impl2 = new MutablePropertyReference0Impl(mutableMediaOptions2) { // from class: okcalls.s
            @Override // kotlin.reflect.KProperty0
            public final Object get() {
                return ((MutableMediaOptions) this.receiver).getVideoState();
            }

            @Override // kotlin.reflect.KMutableProperty0
            public final void set(Object obj2) {
                ((MutableMediaOptions) this.receiver).setVideoState((MediaOptionState) obj2);
            }
        };
        if (mutablePropertyReference0Impl2.get() == mediaOptionState) {
            mutablePropertyReference0Impl2.set(MediaOptionState.MUTED_PERMANENT_BUT_UNMUTED_ONCE);
        }
        final MutableMediaOptions mutableMediaOptions3 = this.j;
        MutablePropertyReference0Impl mutablePropertyReference0Impl3 = new MutablePropertyReference0Impl(mutableMediaOptions3) { // from class: okcalls.t
            @Override // kotlin.reflect.KProperty0
            public final Object get() {
                return ((MutableMediaOptions) this.receiver).getScreenshareState();
            }

            @Override // kotlin.reflect.KMutableProperty0
            public final void set(Object obj2) {
                ((MutableMediaOptions) this.receiver).setScreenshareState((MediaOptionState) obj2);
            }
        };
        if (mutablePropertyReference0Impl3.get() == mediaOptionState) {
            mutablePropertyReference0Impl3.set(MediaOptionState.MUTED_PERMANENT_BUT_UNMUTED_ONCE);
        }
        final MutableMediaOptions mutableMediaOptions4 = this.j;
        MutablePropertyReference0Impl mutablePropertyReference0Impl4 = new MutablePropertyReference0Impl(mutableMediaOptions4) { // from class: okcalls.u
            @Override // kotlin.reflect.KProperty0
            public final Object get() {
                return ((MutableMediaOptions) this.receiver).getMovieSharingState();
            }

            @Override // kotlin.reflect.KMutableProperty0
            public final void set(Object obj2) {
                ((MutableMediaOptions) this.receiver).setMovieSharingState((MediaOptionState) obj2);
            }
        };
        if (mutablePropertyReference0Impl4.get() == mediaOptionState) {
            mutablePropertyReference0Impl4.set(MediaOptionState.MUTED_PERMANENT_BUT_UNMUTED_ONCE);
        }
    }

    public final void handleRolesChangedForMediaOptions(List rolesList, CallParticipant.ParticipantId participantId) {
        Intrinsics.checkNotNullParameter(rolesList, "rolesList");
        Intrinsics.checkNotNullParameter(participantId, "participantId");
        CallParticipant currentUserParticipant = this.a.getCurrentUserParticipant();
        if (Intrinsics.areEqual(participantId, currentUserParticipant.getParticipantId())) {
            currentUserParticipant.setRoles(rolesList);
            if (rolesList.contains(CallParticipant.Role.ADMIN)) {
                final MutableMediaOptions mutableMediaOptions = this.j;
                b(new MutablePropertyReference0Impl(mutableMediaOptions) { // from class: okcalls.v
                    @Override // kotlin.reflect.KProperty0
                    public final Object get() {
                        return ((MutableMediaOptions) this.receiver).getAudioState();
                    }

                    @Override // kotlin.reflect.KMutableProperty0
                    public final void set(Object obj) {
                        ((MutableMediaOptions) this.receiver).setAudioState((MediaOptionState) obj);
                    }
                });
                final MutableMediaOptions mutableMediaOptions2 = this.j;
                b(new MutablePropertyReference0Impl(mutableMediaOptions2) { // from class: okcalls.w
                    @Override // kotlin.reflect.KProperty0
                    public final Object get() {
                        return ((MutableMediaOptions) this.receiver).getVideoState();
                    }

                    @Override // kotlin.reflect.KMutableProperty0
                    public final void set(Object obj) {
                        ((MutableMediaOptions) this.receiver).setVideoState((MediaOptionState) obj);
                    }
                });
                final MutableMediaOptions mutableMediaOptions3 = this.j;
                b(new MutablePropertyReference0Impl(mutableMediaOptions3) { // from class: okcalls.x
                    @Override // kotlin.reflect.KProperty0
                    public final Object get() {
                        return ((MutableMediaOptions) this.receiver).getScreenshareState();
                    }

                    @Override // kotlin.reflect.KMutableProperty0
                    public final void set(Object obj) {
                        ((MutableMediaOptions) this.receiver).setScreenshareState((MediaOptionState) obj);
                    }
                });
                final MutableMediaOptions mutableMediaOptions4 = this.j;
                b(new MutablePropertyReference0Impl(mutableMediaOptions4) { // from class: okcalls.y
                    @Override // kotlin.reflect.KProperty0
                    public final Object get() {
                        return ((MutableMediaOptions) this.receiver).getMovieSharingState();
                    }

                    @Override // kotlin.reflect.KMutableProperty0
                    public final void set(Object obj) {
                        ((MutableMediaOptions) this.receiver).setMovieSharingState((MediaOptionState) obj);
                    }
                });
            }
        }
    }

    public final void release() {
    }

    public final void resetMediaOptionStatesForCurrentUser() {
        this.j = new MutableMediaOptions(null, null, null, null, 15, null);
    }

    public final void sendMuteInitializedEvent(boolean z) {
        this.c.invoke(CallEvents.MUTE_STATE_INITIALIZED, new MuteState(new MuteEvent(this.j.toMap(), SetsKt.emptySet()), z && this.g.getExperiments().isFilterCallMuteStateInitForAdmins()));
    }

    public final void setSendEventCallback(Function2 sendEvent) {
        Intrinsics.checkNotNullParameter(sendEvent, "sendEvent");
        this.c = sendEvent;
    }

    public final void setupMediaOptionStatesForCall(JSONObject data, String place, CallMediaOptionsAcceptPolicy callMediaOptionsAcceptPolicy, SessionRoomId roomId, boolean z) {
        Map mapEmptyMap;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(place, "place");
        Intrinsics.checkNotNullParameter(callMediaOptionsAcceptPolicy, "callMediaOptionsAcceptPolicy");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        if (data.has("muteStates")) {
            mapEmptyMap = SignalingProtocol.createMediaOptionStates(data, "muteStates");
            Intrinsics.checkNotNull(mapEmptyMap);
        } else if (data.has("requestedMedia")) {
            return;
        } else {
            mapEmptyMap = MapsKt.emptyMap();
        }
        setupMediaOptionStatesForCall(mapEmptyMap, data, place, callMediaOptionsAcceptPolicy, roomId, z);
    }

    public final void setupMediaOptionStatesForCurrentUser(JSONObject data, String place, Map providedMediaOptions, boolean z, boolean z2, SessionRoomId roomId, SessionRoomId sessionRoomId) {
        JSONArray jSONArrayOptJSONArray;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(place, "place");
        Intrinsics.checkNotNullParameter(providedMediaOptions, "providedMediaOptions");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        if (sessionRoomId == null) {
            sessionRoomId = (SessionRoomId) this.e.invoke();
        }
        if (Intrinsics.areEqual(roomId, sessionRoomId)) {
            MutableMediaOptions mutableMediaOptionsCreateParticipantMediaOptions = createParticipantMediaOptions(data, this.a.getCurrentUserParticipant().getParticipantId(), place, providedMediaOptions, z);
            if (!Intrinsics.areEqual(mutableMediaOptionsCreateParticipantMediaOptions, this.j)) {
                this.j = mutableMediaOptionsCreateParticipantMediaOptions;
                if (!this.g.getExperiments().isFilterCallMuteStateInitForAdmins()) {
                    sendMuteInitializedEvent(false);
                } else if (!z2) {
                    JSONObject jSONObjectOptJSONObject = data.optJSONObject("muteStates");
                    if (((jSONObjectOptJSONObject == null || jSONObjectOptJSONObject.length() <= 0) && ((jSONArrayOptJSONArray = data.optJSONArray("unmuteOptions")) == null || jSONArrayOptJSONArray.length() <= 0)) ? data.has("unmute") : true) {
                        sendMuteInitializedEvent(false);
                    }
                }
            }
            this.h.put(roomId, MapsKt.emptyMap());
        }
    }

    public final ArrayList a(JSONObject jSONObject, String str) {
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("unmuteOptions");
        if (jSONArrayOptJSONArray != null) {
            try {
                int length = jSONArrayOptJSONArray.length();
                for (int i = 0; i < length; i++) {
                    Object obj = jSONArrayOptJSONArray.get(i);
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
                    try {
                        arrayList.add(MediaOption.valueOf((String) obj));
                    } catch (IllegalArgumentException e) {
                        this.b.logException("CallMediaOptionsDelegate", "invalid MediaOption in " + str, e);
                    }
                }
            } catch (JSONException e2) {
                this.b.logException("CallMediaOptionsDelegate", str, e2);
            }
        }
        return arrayList;
    }

    public final void setupMediaOptionStatesForCall(Map states, JSONObject data, String place, CallMediaOptionsAcceptPolicy callMediaOptionsAcceptPolicy, SessionRoomId roomId, boolean z) {
        Intrinsics.checkNotNullParameter(states, "states");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(place, "place");
        Intrinsics.checkNotNullParameter(callMediaOptionsAcceptPolicy, "callMediaOptionsAcceptPolicy");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        MutableMediaOptions mutableMediaOptions = new MutableMediaOptions(null, null, null, null, 15, null);
        MediaOptionState mediaOptionState = (MediaOptionState) states.get(MediaOption.AUDIO);
        if (mediaOptionState != null) {
            mutableMediaOptions.setAudioState(mediaOptionState);
        }
        MediaOptionState mediaOptionState2 = (MediaOptionState) states.get(MediaOption.VIDEO);
        if (mediaOptionState2 != null) {
            mutableMediaOptions.setVideoState(mediaOptionState2);
        }
        MediaOptionState mediaOptionState3 = (MediaOptionState) states.get(MediaOption.SCREEN_SHARING);
        if (mediaOptionState3 != null) {
            mutableMediaOptions.setScreenshareState(mediaOptionState3);
        }
        MediaOptionState mediaOptionState4 = (MediaOptionState) states.get(MediaOption.MOVIE_SHARING);
        if (mediaOptionState4 != null) {
            mutableMediaOptions.setMovieSharingState(mediaOptionState4);
        }
        Map diff = mutableMediaOptions.getDiff(getMediaOptionsForCall(roomId));
        if (diff.isEmpty()) {
            return;
        }
        this.h.put(roomId, diff);
        this.i.put(roomId, mutableMediaOptions);
        if (z) {
            setupMediaOptionStatesForCurrentUser$default(this, data, place, getCallMediaOptionsDefault(roomId, callMediaOptionsAcceptPolicy), false, true, roomId, null, 64, null);
        }
    }

    public static MediaOptionState a(MediaOption mediaOption, MediaOptionState mediaOptionState, List list, ArrayList arrayList, boolean z) {
        if (mediaOptionState == null) {
            return MediaOptionState.UNMUTED;
        }
        int i = WhenMappings.$EnumSwitchMapping$0[mediaOptionState.ordinal()];
        if (i != 1) {
            if (i == 2 && z) {
                return MediaOptionState.UNMUTED;
            }
        } else if (!list.contains(CallParticipant.Role.CREATOR) && !list.contains(CallParticipant.Role.ADMIN)) {
            if (arrayList.contains(mediaOption)) {
                return MediaOptionState.MUTED_PERMANENT_BUT_UNMUTED_ONCE;
            }
        } else {
            return MediaOptionState.UNMUTED_BUT_MUTED_ONCE;
        }
        return mediaOptionState;
    }

    public final void a(JSONObject jSONObject) {
        Map mapEmptyMap;
        SessionRoomId roomIdUnsafe = this.d.parseRoomIdUnsafe(jSONObject);
        CallParticipant.ParticipantId participantId = this.a.getCurrentUserParticipant().getParticipantId();
        String strOptStringOrNull = JSONExtensionsKt.optStringOrNull(jSONObject, "adminId");
        CallParticipant.ParticipantId participantIdFromStringValueSafe = strOptStringOrNull != null ? CallParticipant.ParticipantId.fromStringValueSafe(strOptStringOrNull) : null;
        String strOptStringOrNull2 = JSONExtensionsKt.optStringOrNull(jSONObject, "participantId");
        CallParticipant.ParticipantId participantIdFromStringValueSafe2 = strOptStringOrNull2 != null ? CallParticipant.ParticipantId.fromStringValueSafe(strOptStringOrNull2) : null;
        boolean zOptBoolean = jSONObject.optBoolean("muteAll", false);
        if (participantIdFromStringValueSafe2 != null && !Intrinsics.areEqual(participantIdFromStringValueSafe2, participantId)) {
            if (jSONObject.has("muteStates")) {
                mapEmptyMap = SignalingProtocol.createMediaOptionStates(jSONObject, "muteStates");
                Intrinsics.checkNotNull(mapEmptyMap);
            } else {
                mapEmptyMap = MapsKt.emptyMap();
            }
            CallParticipants.addOrUpdate$default(this.a, new ParticipantAddOrUpdateParams.Builder(participantIdFromStringValueSafe2).setMediaOptions(createParticipantMediaOptions(jSONObject, participantIdFromStringValueSafe2, "handleMuteParticipant", mapEmptyMap, false)).build(), null, 2, null);
            return;
        }
        if (participantIdFromStringValueSafe != null && Intrinsics.areEqual(participantIdFromStringValueSafe, participantId)) {
            setupMediaOptionStatesForCall(jSONObject, "handleMuteParticipant", CallMediaOptionsAcceptPolicy.IGNORE_CALL_OPTIONS, roomIdUnsafe, false);
            ArrayList arrayList = new ArrayList(this.a.size());
            for (CallParticipant.ParticipantId participantId2 : this.a.getSessionRoomParticipantIds(roomIdUnsafe)) {
                arrayList.add(new ParticipantAddOrUpdateParams.Builder(participantId2).setMediaOptions(createParticipantMediaOptions(jSONObject, participantId2, "handleMuteParticipant", MapsKt.emptyMap(), false)).build());
            }
            this.a.addOrUpdateBatch(arrayList, roomIdUnsafe);
            return;
        }
        if (zOptBoolean) {
            a(jSONObject, roomIdUnsafe, true);
            setupMediaOptionStatesForCall(jSONObject, "handleMuteParticipant", CallMediaOptionsAcceptPolicy.IGNORE_CALL_OPTIONS, roomIdUnsafe, false);
            ArrayList arrayList2 = new ArrayList(this.a.size());
            for (CallParticipant.ParticipantId participantId3 : this.a.getSessionRoomParticipantIds(roomIdUnsafe)) {
                arrayList2.add(new ParticipantAddOrUpdateParams.Builder(participantId3).setMediaOptions(createParticipantMediaOptions(jSONObject, participantId3, "handleMuteParticipant", MapsKt.emptyMap(), false)).build());
            }
            this.a.addOrUpdateBatch(arrayList2, roomIdUnsafe);
            return;
        }
        a(jSONObject, roomIdUnsafe, false);
    }

    public final void a(JSONObject jSONObject, SessionRoomId sessionRoomId, boolean z) {
        List<MediaOption> listEmptyList;
        Map mapEmptyMap;
        if (Intrinsics.areEqual(sessionRoomId, this.e.invoke())) {
            try {
                listEmptyList = SignalingProtocol.parseMediaOptions(jSONObject);
                Intrinsics.checkNotNull(listEmptyList);
            } catch (JSONException e) {
                this.b.logException("CallMediaOptionsDelegate", "media options parsing error", e);
                listEmptyList = CollectionsKt.emptyList();
            }
            if (!listEmptyList.isEmpty()) {
                if (listEmptyList.isEmpty()) {
                    mapEmptyMap = MapsKt.emptyMap();
                } else {
                    Map mapCreateMediaOptionStates = SignalingProtocol.createMediaOptionStates(jSONObject, "muteStates");
                    Intrinsics.checkNotNullExpressionValue(mapCreateMediaOptionStates, "createMediaOptionStates(...)");
                    HashMap map = new HashMap();
                    for (MediaOption mediaOption : listEmptyList) {
                        MediaOptionState mediaOptionState = (MediaOptionState) mapCreateMediaOptionStates.get(mediaOption);
                        if (mediaOptionState != null) {
                            map.put(mediaOption, mediaOptionState);
                        }
                    }
                    mapEmptyMap = map;
                }
                if (!listEmptyList.isEmpty() || jSONObject.has("unmuteOptions") || jSONObject.has("unmute")) {
                    setupMediaOptionStatesForCurrentUser$default(this, jSONObject, "handleMuteParticipant", mapEmptyMap, false, z, sessionRoomId, null, 64, null);
                }
            }
            MediaOptions mediaOptions = this.j.toMediaOptions();
            Set requestedMediaOptions = SignalingProtocol.parseRequestedMediaOptions(jSONObject);
            Intrinsics.checkNotNullExpressionValue(requestedMediaOptions, "parseRequestedMediaOptions(...)");
            boolean zIsEmpty = requestedMediaOptions.isEmpty();
            HashMap map2 = new HashMap();
            Iterator it = listEmptyList.iterator();
            while (it.hasNext()) {
                int i = WhenMappings.$EnumSwitchMapping$2[((MediaOption) it.next()).ordinal()];
                if (i == 1) {
                    map2.put(MediaOption.AUDIO, mediaOptions.getAudioState());
                } else if (i == 2) {
                    map2.put(MediaOption.VIDEO, mediaOptions.getVideoState());
                } else if (i == 3) {
                    map2.put(MediaOption.SCREEN_SHARING, mediaOptions.getScreenshareState());
                } else if (i == 4) {
                    map2.put(MediaOption.MOVIE_SHARING, mediaOptions.getMovieSharingState());
                }
            }
            MediaOptionState audioState = mediaOptions.getAudioState();
            MediaOption mediaOption2 = MediaOption.AUDIO;
            MediaOptionState mediaOptionState2 = MediaOptionState.MUTED_PERMANENT;
            if (audioState == mediaOptionState2 && requestedMediaOptions.contains(mediaOption2)) {
                requestedMediaOptions.remove(mediaOption2);
                map2.remove(mediaOption2);
            }
            MediaOptionState videoState = mediaOptions.getVideoState();
            MediaOption mediaOption3 = MediaOption.VIDEO;
            if (videoState == mediaOptionState2 && requestedMediaOptions.contains(mediaOption3)) {
                requestedMediaOptions.remove(mediaOption3);
                map2.remove(mediaOption3);
            }
            MediaOptionState screenshareState = mediaOptions.getScreenshareState();
            MediaOption mediaOption4 = MediaOption.SCREEN_SHARING;
            if (screenshareState == mediaOptionState2 && requestedMediaOptions.contains(mediaOption4)) {
                requestedMediaOptions.remove(mediaOption4);
                map2.remove(mediaOption4);
            }
            MediaOptionState movieSharingState = mediaOptions.getMovieSharingState();
            MediaOption mediaOption5 = MediaOption.MOVIE_SHARING;
            if (movieSharingState == mediaOptionState2 && requestedMediaOptions.contains(mediaOption5)) {
                requestedMediaOptions.remove(mediaOption5);
                map2.remove(mediaOption5);
            }
            if (zIsEmpty || !requestedMediaOptions.isEmpty()) {
                if (map2.isEmpty() && requestedMediaOptions.isEmpty()) {
                    return;
                }
                this.c.invoke(CallEvents.MUTE_PARTICIPANT, new MuteState(new MuteEvent(map2, requestedMediaOptions), z));
            }
        }
    }
}
