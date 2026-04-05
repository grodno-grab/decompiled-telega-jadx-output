package ru.ok.android.webrtc.animoji.util;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.Call;
import ru.ok.android.webrtc.participant.CallParticipant;
import ru.ok.android.webrtc.protocol.mappings.MappingProcessor;

/* JADX INFO: loaded from: classes5.dex */
public final class ParticipantResolver {
    public final Call a;
    public final MappingProcessor b;

    public ParticipantResolver(Call call, MappingProcessor processor) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(processor, "processor");
        this.a = call;
        this.b = processor;
    }

    public final CallParticipant.ParticipantId resolve(int i) {
        return !this.a.isGroupCall() ? this.a.getOpponentIdSafe() : this.b.query(i);
    }
}
