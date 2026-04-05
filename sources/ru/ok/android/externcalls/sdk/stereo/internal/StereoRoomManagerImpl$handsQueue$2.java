package ru.ok.android.externcalls.sdk.stereo.internal;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.sdk.id.ParticipantId;
import ru.ok.android.webrtc.participant.CallParticipant;

/* JADX INFO: compiled from: StereoRoomManagerImpl.kt */
/* JADX INFO: loaded from: classes5.dex */
/* synthetic */ class StereoRoomManagerImpl$handsQueue$2 extends FunctionReferenceImpl implements Function1 {
    StereoRoomManagerImpl$handsQueue$2(Object obj) {
        super(1, obj, StereoRoomManagerImpl.class, "getExternalId", "getExternalId(Lru/ok/android/webrtc/participant/CallParticipant$ParticipantId;)Lru/ok/android/externcalls/sdk/id/ParticipantId;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final ParticipantId invoke(CallParticipant.ParticipantId p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return ((StereoRoomManagerImpl) this.receiver).getExternalId(p0);
    }
}
