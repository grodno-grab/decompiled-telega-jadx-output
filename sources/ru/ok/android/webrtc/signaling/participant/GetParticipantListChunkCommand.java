package ru.ok.android.webrtc.signaling.participant;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import ru.ok.android.webrtc.sessionroom.SessionRoomId;
import ru.ok.android.webrtc.signaling.api.Signaling;
import ru.ok.android.webrtc.signaling.participant.model.ParticipantListType;
import ru.ok.android.webrtc.signaling.participant.model.SignalingParticipantListChunk;

/* JADX INFO: loaded from: classes5.dex */
public final class GetParticipantListChunkCommand {
    public final ParticipantListChunkParser a;
    public final Function0 b;

    public static final class Params {
        public final ParticipantListType a;
        public final int b;
        public final SessionRoomId c;

        public Params(ParticipantListType type, int i, SessionRoomId roomId) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(roomId, "roomId");
            this.a = type;
            this.b = i;
            this.c = roomId;
        }

        public final int getCount() {
            return this.b;
        }

        public final SessionRoomId getRoomId() {
            return this.c;
        }

        public final ParticipantListType getType() {
            return this.a;
        }
    }

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ParticipantListType.values().length];
            try {
                iArr[ParticipantListType.GRID.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ParticipantListType.SIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ParticipantListType.ADMIN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public GetParticipantListChunkCommand(ParticipantListChunkParser participantListChunkParser, Function0 getSignaling) {
        Intrinsics.checkNotNullParameter(participantListChunkParser, "participantListChunkParser");
        Intrinsics.checkNotNullParameter(getSignaling, "getSignaling");
        this.a = participantListChunkParser;
        this.b = getSignaling;
    }

    public static final void a(GetParticipantListChunkCommand this$0, Params params, Function1 onError, Function1 onSuccess, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(params, "$params");
        Intrinsics.checkNotNullParameter(onError, "$onError");
        Intrinsics.checkNotNullParameter(onSuccess, "$onSuccess");
        Intrinsics.checkNotNull(jSONObject);
        this$0.a(jSONObject, params.getRoomId(), onError, onSuccess);
    }

    public final void requestChunk(final Params params, final Function1 onSuccess, final Function1 onError) throws JSONException {
        String str;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onError, "onError");
        Signaling signaling = (Signaling) this.b.invoke();
        if (signaling == null) {
            onError.invoke(new IllegalStateException("Signaling is not ready or released"));
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("command", "get-participant-list-chunk");
        jSONObject.put("count", params.getCount());
        int i = WhenMappings.$EnumSwitchMapping$0[params.getType().ordinal()];
        if (i == 1) {
            str = "GRID";
        } else if (i == 2) {
            str = "SIDE";
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            str = "ADMIN";
        }
        jSONObject.put("listType", str);
        if (params.getRoomId() instanceof SessionRoomId.Room) {
            jSONObject.put("roomId", ((SessionRoomId.Room) params.getRoomId()).getId());
        }
        signaling.send(jSONObject, new Signaling.Listener() { // from class: ru.ok.android.webrtc.signaling.participant.GetParticipantListChunkCommand$$ExternalSyntheticLambda0
            @Override // ru.ok.android.webrtc.signaling.api.Signaling.Listener
            public final void onResponse(JSONObject jSONObject2) {
                GetParticipantListChunkCommand.a(this.f$0, params, onError, onSuccess, jSONObject2);
            }
        }, new Signaling.Listener() { // from class: ru.ok.android.webrtc.signaling.participant.GetParticipantListChunkCommand$$ExternalSyntheticLambda1
            @Override // ru.ok.android.webrtc.signaling.api.Signaling.Listener
            public final void onResponse(JSONObject jSONObject2) {
                GetParticipantListChunkCommand.a(this.f$0, onError, jSONObject2);
            }
        });
    }

    public static final void a(GetParticipantListChunkCommand this$0, Function1 onError, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(onError, "$onError");
        this$0.getClass();
        a(onError, jSONObject);
    }

    public final void a(JSONObject jSONObject, SessionRoomId sessionRoomId, Function1 function1, Function1 function12) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("chunk");
        SignalingParticipantListChunk signalingParticipantListChunk = jSONObjectOptJSONObject != null ? this.a.parse(jSONObjectOptJSONObject, sessionRoomId) : null;
        if (signalingParticipantListChunk == null) {
            function1.invoke(new RuntimeException("Can't parse chunk " + jSONObject));
            return;
        }
        function12.invoke(signalingParticipantListChunk);
    }

    public static void a(Function1 function1, JSONObject jSONObject) {
        function1.invoke(new RuntimeException("get-participant-list-chunk error " + jSONObject));
    }
}
