package ru.ok.android.webrtc.topology;

import java.util.LinkedHashSet;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.listeners.TopologyUpgradeStatEventListener;
import ru.ok.android.webrtc.topology.TopologyChangedEvent;

/* JADX INFO: loaded from: classes5.dex */
public final class TopologyUpgradeRequestHistory {
    public final TopologyUpgradeStatEventListener a;
    public final LinkedHashSet b;

    public TopologyUpgradeRequestHistory(TopologyUpgradeStatEventListener topologyUpgradeStatEventListener) {
        Intrinsics.checkNotNullParameter(topologyUpgradeStatEventListener, "topologyUpgradeStatEventListener");
        this.a = topologyUpgradeStatEventListener;
        this.b = new LinkedHashSet();
    }

    public final void maybeNotifyTopologyUpgradeStatEvent(TopologyChangedEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getReason() == TopologyChangedEvent.Reason.SUCCESS_CONNECTION) {
            if (!this.b.contains(TopologyChangedEvent.Reason.NO_CONNECTION_TIMEOUT)) {
                return;
            }
        }
        if (event.getReason() == TopologyChangedEvent.Reason.SUCCESS_AUDIO) {
            if (!this.b.contains(TopologyChangedEvent.Reason.NO_DATA_TIMEOUT)) {
                return;
            }
        }
        this.a.onTopologyUpgradeEvent(event);
        this.b.add(event.getReason());
    }
}
