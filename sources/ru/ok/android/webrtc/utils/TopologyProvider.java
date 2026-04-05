package ru.ok.android.webrtc.utils;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.Topology;
import ru.ok.android.webrtc.topology.CallTopology;

/* JADX INFO: loaded from: classes5.dex */
public final class TopologyProvider {
    public Function0 a;

    public TopologyProvider(Function0 topology) {
        Intrinsics.checkNotNullParameter(topology, "topology");
        this.a = topology;
    }

    public final Topology getIdentity() {
        Topology identity = ((CallTopology) this.a.invoke()).getIdentity();
        Intrinsics.checkNotNullExpressionValue(identity, "getIdentity(...)");
        return identity;
    }

    public final Function0 getTopology() {
        return this.a;
    }

    public final void setTopology(Function0 function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.a = function0;
    }
}
