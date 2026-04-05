package okcalls;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import ru.ok.android.webrtc.sessionroom.CallSessionRoomsManager;
import ru.ok.android.webrtc.sessionroom.SessionRoomId;
import ru.ok.android.webrtc.signaling.participant.model.SignalingParticipantListChunk;

/* JADX INFO: loaded from: classes4.dex */
public final class z0 extends Lambda implements Function1 {
    public final /* synthetic */ CallSessionRoomsManager a;
    public final /* synthetic */ SessionRoomId b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(CallSessionRoomsManager callSessionRoomsManager, SessionRoomId sessionRoomId) {
        super(1);
        this.a = callSessionRoomsManager;
        this.b = sessionRoomId;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        SignalingParticipantListChunk chunk = (SignalingParticipantListChunk) obj;
        Intrinsics.checkNotNullParameter(chunk, "chunk");
        CallSessionRoomsManager.access$onAllParticipantsLoaded(this.a, this.b, chunk);
        return Unit.INSTANCE;
    }
}
