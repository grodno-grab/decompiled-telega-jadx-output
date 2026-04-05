package ru.ok.android.externcalls.sdk.stat.reconnect;

import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.sdk.log.ExtLogger;
import ru.ok.android.webrtc.ConversationIdProvider;
import ru.ok.android.webrtc.StatKeys;

/* JADX INFO: compiled from: ConversationReconnectStat.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class ConversationReconnectStat {
    private static final Companion Companion = new Companion(null);
    private final ConversationIdProvider cidProvider;
    private final ExtLogger statReporter;
    private boolean wasDisconnected;

    public ConversationReconnectStat(ExtLogger statReporter, ConversationIdProvider cidProvider) {
        Intrinsics.checkNotNullParameter(statReporter, "statReporter");
        Intrinsics.checkNotNullParameter(cidProvider, "cidProvider");
        this.statReporter = statReporter;
        this.cidProvider = cidProvider;
    }

    public final void onDisconnected() {
        this.wasDisconnected = true;
        this.statReporter.logSimple(StatKeys.callReconnect, this.cidProvider.getConversationId(), "1");
    }

    public final void onConnected() {
        if (this.wasDisconnected) {
            this.statReporter.logSimple(StatKeys.callReconnect, this.cidProvider.getConversationId(), CommonUrlParts.Values.FALSE_INTEGER);
            this.wasDisconnected = false;
        }
    }

    /* JADX INFO: compiled from: ConversationReconnectStat.kt */
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
