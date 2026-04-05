package ru.ok.android.externcalls.sdk.stat.topology;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.analytics.events.EventItemValue;
import ru.ok.android.externcalls.analytics.events.EventItemValueKt;
import ru.ok.android.externcalls.analytics.events.EventItemsMap;
import ru.ok.android.webrtc.stat.call.methods.eventual.CallEventualStatSender;
import ru.ok.android.webrtc.topology.TopologyChangedEvent;
import ru.ok.android.webrtc.utils.time.TimeProvider;

/* JADX INFO: compiled from: ServerTopologyRequestedStat.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class ServerTopologyRequestedStat {
    private final Function0 getEventualStatSender;
    private final TimeProvider timeProvider;

    public ServerTopologyRequestedStat(Function0 getEventualStatSender, TimeProvider timeProvider) {
        Intrinsics.checkNotNullParameter(getEventualStatSender, "getEventualStatSender");
        Intrinsics.checkNotNullParameter(timeProvider, "timeProvider");
        this.getEventualStatSender = getEventualStatSender;
        this.timeProvider = timeProvider;
    }

    public final void onServerTopologyRequested(TopologyChangedEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        long msSinceBoot = event instanceof TopologyChangedEvent.Timeouted ? this.timeProvider.getMsSinceBoot() - ((TopologyChangedEvent.Timeouted) event).getStartTime() : 0L;
        CallEventualStatSender callEventualStatSender = (CallEventualStatSender) this.getEventualStatSender.invoke();
        if (callEventualStatSender != null) {
            EventItemValue eventItemValue = EventItemValueKt.toEventItemValue(msSinceBoot);
            EventItemsMap eventItemsMap = new EventItemsMap();
            eventItemsMap.set("string_value", event.getReason().getStringName());
            Unit unit = Unit.INSTANCE;
            callEventualStatSender.send("client_requested_server_topology", eventItemValue, eventItemsMap);
        }
    }
}
