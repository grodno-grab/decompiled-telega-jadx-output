package ru.ok.android.externcalls.sdk.stat.connection;

import java.util.Locale;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.webrtc.PeerConnection;
import ru.ok.android.externcalls.analytics.events.EventItemValueKt;
import ru.ok.android.externcalls.analytics.events.EventItemsMap;
import ru.ok.android.webrtc.stat.call.methods.eventual.CallEventualStatSender;

/* JADX INFO: compiled from: PeerConnectionChangedStat.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class PeerConnectionChangedStat {
    private final Function0 getEventualStatSender;

    public PeerConnectionChangedStat(Function0 getEventualStatSender) {
        Intrinsics.checkNotNullParameter(getEventualStatSender, "getEventualStatSender");
        this.getEventualStatSender = getEventualStatSender;
    }

    public final void onStateChanged(PeerConnection.PeerConnectionState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        CallEventualStatSender callEventualStatSender = (CallEventualStatSender) this.getEventualStatSender.invoke();
        if (callEventualStatSender != null) {
            String lowerCase = state.name().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            CallEventualStatSender.send$default(callEventualStatSender, "connection_state_changed", null, new EventItemsMap(TuplesKt.to("connection_state", EventItemValueKt.toEventItemValue(lowerCase))), 2, null);
        }
    }
}
