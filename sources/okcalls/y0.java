package okcalls;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.participant.CallParticipant;
import ru.ok.android.webrtc.sessionroom.SessionRoomId;

/* JADX INFO: loaded from: classes4.dex */
public final class y0 {
    public final CallParticipant a;
    public final boolean b;
    public final SessionRoomId c;

    public y0(CallParticipant callParticipant, boolean z, SessionRoomId sessionRoomId) {
        Intrinsics.checkNotNullParameter(callParticipant, "callParticipant");
        this.a = callParticipant;
        this.b = z;
        this.c = sessionRoomId;
    }
}
