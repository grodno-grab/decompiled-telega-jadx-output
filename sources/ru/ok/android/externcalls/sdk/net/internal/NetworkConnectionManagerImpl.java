package ru.ok.android.externcalls.sdk.net.internal;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.external.sdk.TopologyChangedListener;
import ru.ok.android.externcalls.sdk.net.NetworkConnectionManager;
import ru.ok.android.webrtc.Call;
import ru.ok.android.webrtc.Topology;

/* JADX INFO: compiled from: NetworkConnectionManagerImpl.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class NetworkConnectionManagerImpl implements NetworkConnectionManager {
    private final Call call;

    public NetworkConnectionManagerImpl(Call call) {
        Intrinsics.checkNotNullParameter(call, "call");
        this.call = call;
    }

    @Override // ru.ok.android.externcalls.sdk.net.NetworkConnectionManager
    public Topology getTopology() {
        Topology topology = this.call.topologyIdentity();
        Intrinsics.checkNotNullExpressionValue(topology, "topologyIdentity(...)");
        return topology;
    }

    @Override // ru.ok.android.externcalls.sdk.net.NetworkConnectionManager
    public void plusAssign(TopologyChangedListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.call.addTopologyChangedListener(listener);
    }

    @Override // ru.ok.android.externcalls.sdk.net.NetworkConnectionManager
    public void minusAssign(TopologyChangedListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.call.removeTopologyChangedListener(listener);
    }
}
