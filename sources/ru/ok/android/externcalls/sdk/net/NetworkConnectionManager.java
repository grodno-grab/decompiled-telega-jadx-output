package ru.ok.android.externcalls.sdk.net;

import ru.ok.android.external.sdk.TopologyChangedListener;
import ru.ok.android.webrtc.Topology;

/* JADX INFO: compiled from: NetworkConnectionManager.kt */
/* JADX INFO: loaded from: classes5.dex */
public interface NetworkConnectionManager {
    Topology getTopology();

    void minusAssign(TopologyChangedListener topologyChangedListener);

    void plusAssign(TopologyChangedListener topologyChangedListener);
}
