package ru.ok.android.webrtc.stat.call.methods.call_stat;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.analytics.events.EventItemsMap;
import ru.ok.android.webrtc.ConversationIdProvider;

/* JADX INFO: loaded from: classes5.dex */
public final class ConversationInfoStatistics {
    public final ConversationIdProvider a;

    public ConversationInfoStatistics(ConversationIdProvider cidProvider) {
        Intrinsics.checkNotNullParameter(cidProvider, "cidProvider");
        this.a = cidProvider;
    }

    public final void addStats(EventItemsMap map) {
        Intrinsics.checkNotNullParameter(map, "map");
        map.set("vcid", this.a.getConversationId());
    }
}
