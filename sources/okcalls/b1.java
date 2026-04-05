package okcalls;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import ru.ok.android.webrtc.sessionroom.CallSessionRoomsManager;
import ru.ok.android.webrtc.signaling.sessionroom.event.SignalingSessionRooms;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b1 extends FunctionReferenceImpl implements Function1 {
    public b1(CallSessionRoomsManager callSessionRoomsManager) {
        super(1, callSessionRoomsManager, CallSessionRoomsManager.class, "onAllRoomsLoaded", "onAllRoomsLoaded(Lru/ok/android/webrtc/signaling/sessionroom/event/SignalingSessionRooms;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) throws JSONException {
        SignalingSessionRooms p0 = (SignalingSessionRooms) obj;
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((CallSessionRoomsManager) this.receiver).onRoomsState(p0);
        return Unit.INSTANCE;
    }
}
