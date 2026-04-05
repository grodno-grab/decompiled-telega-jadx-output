package ru.ok.android.webrtc.sessionroom;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import ru.ok.android.webrtc.signaling.api.Signaling;
import ru.ok.android.webrtc.signaling.sessionroom.SessionRoomsParser;
import ru.ok.android.webrtc.signaling.sessionroom.event.SignalingSessionRooms;

/* JADX INFO: loaded from: classes5.dex */
public final class GetRoomsCommand {
    public final SessionRoomsParser a;
    public final Function0 b;

    public static final class Params {
        public final boolean a;

        public final boolean getWithParticipants() {
            return this.a;
        }

        public Params(boolean z) {
            this.a = z;
        }
    }

    public GetRoomsCommand(SessionRoomsParser roomsParser, Function0 getSignaling) {
        Intrinsics.checkNotNullParameter(roomsParser, "roomsParser");
        Intrinsics.checkNotNullParameter(getSignaling, "getSignaling");
        this.a = roomsParser;
        this.b = getSignaling;
    }

    public static final void a(GetRoomsCommand this$0, Function1 onError, Function1 onSuccess, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(onError, "$onError");
        Intrinsics.checkNotNullParameter(onSuccess, "$onSuccess");
        Intrinsics.checkNotNull(jSONObject);
        this$0.a(jSONObject, onError, onSuccess);
    }

    public final void requestRooms(Params params, final Function1 onSuccess, final Function1 onError) throws JSONException {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onError, "onError");
        Signaling signaling = (Signaling) this.b.invoke();
        if (signaling == null) {
            onError.invoke(new IllegalStateException("Signaling is not ready or released"));
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("command", "get-rooms");
        if (params.getWithParticipants()) {
            jSONObject.put("withParticipants", true);
        }
        signaling.send(jSONObject, new Signaling.Listener() { // from class: ru.ok.android.webrtc.sessionroom.GetRoomsCommand$$ExternalSyntheticLambda0
            @Override // ru.ok.android.webrtc.signaling.api.Signaling.Listener
            public final void onResponse(JSONObject jSONObject2) {
                GetRoomsCommand.a(this.f$0, onError, onSuccess, jSONObject2);
            }
        }, new Signaling.Listener() { // from class: ru.ok.android.webrtc.sessionroom.GetRoomsCommand$$ExternalSyntheticLambda1
            @Override // ru.ok.android.webrtc.signaling.api.Signaling.Listener
            public final void onResponse(JSONObject jSONObject2) {
                GetRoomsCommand.a(this.f$0, onError, jSONObject2);
            }
        });
    }

    public static final void a(GetRoomsCommand this$0, Function1 onError, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(onError, "$onError");
        this$0.getClass();
        a(onError, jSONObject);
    }

    public final void a(JSONObject jSONObject, Function1 function1, Function1 function12) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("rooms");
        SignalingSessionRooms signalingSessionRooms = jSONObjectOptJSONObject != null ? this.a.parse(jSONObjectOptJSONObject) : null;
        if (signalingSessionRooms == null) {
            function1.invoke(new RuntimeException("Can't parse rooms from " + jSONObject));
            return;
        }
        function12.invoke(signalingSessionRooms);
    }

    public static void a(Function1 function1, JSONObject jSONObject) {
        function1.invoke(new RuntimeException("get-rooms error " + jSONObject));
    }
}
