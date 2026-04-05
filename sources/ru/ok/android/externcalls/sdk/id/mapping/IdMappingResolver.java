package ru.ok.android.externcalls.sdk.id.mapping;

import java.util.List;
import ru.ok.android.externcalls.sdk.id.ParticipantId;
import ru.ok.android.webrtc.utils.Consumer;

/* JADX INFO: compiled from: IdMappingResolver.kt */
/* JADX INFO: loaded from: classes5.dex */
public interface IdMappingResolver {
    void resolveExternalsByInternalsIds(List list, Runnable runnable, Runnable runnable2);

    void withInternalId(ParticipantId participantId, Consumer consumer, Runnable runnable);
}
