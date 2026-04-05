package ru.ok.android.externcalls.sdk.renderer;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.sdk.id.ParticipantId;
import ru.ok.android.externcalls.sdk.layout.ConversationVideoTrackParticipantKey;

/* JADX INFO: compiled from: ConversationRenderers.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class ConversationRenderers {
    private final HashMap renderersMap = new HashMap();

    public final void setRenderers(ConversationVideoTrackParticipantKey key, List list) {
        Intrinsics.checkNotNullParameter(key, "key");
        HashMap map = this.renderersMap;
        ParticipantId participantId = key.getParticipantId();
        Intrinsics.checkNotNullExpressionValue(participantId, "getParticipantId(...)");
        Object map2 = map.get(participantId);
        if (map2 == null) {
            map2 = new HashMap();
            map.put(participantId, map2);
        }
        ((Map) map2).put(key, list);
    }
}
