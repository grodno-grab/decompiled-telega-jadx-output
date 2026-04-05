package ru.ok.android.webrtc.stat.call.methods.call_stat;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.analytics.events.EventItemsMap;
import ru.ok.android.webrtc.Topology;
import ru.ok.android.webrtc.topology.CallTopology;
import ru.ok.android.webrtc.topology.direct.DirectCallTopology;
import ru.ok.android.webrtc.utils.TopologyProvider;

/* JADX INFO: loaded from: classes5.dex */
public final class TopologyStatistics {
    public final TopologyProvider a;

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Topology.values().length];
            try {
                iArr[Topology.SERVER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Topology.DIRECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public TopologyStatistics(TopologyProvider topologyProvider) {
        Intrinsics.checkNotNullParameter(topologyProvider, "topologyProvider");
        this.a = topologyProvider;
    }

    public final void addStats(EventItemsMap map) {
        Intrinsics.checkNotNullParameter(map, "map");
        map.set("call_topology", WhenMappings.$EnumSwitchMapping$0[this.a.getIdentity().ordinal()] != 1 ? "D" : "S");
        CallTopology callTopology = (CallTopology) this.a.getTopology().invoke();
        DirectCallTopology directCallTopology = callTopology instanceof DirectCallTopology ? (DirectCallTopology) callTopology : null;
        Boolean boolValueOf = directCallTopology != null ? Boolean.valueOf(directCallTopology.isP2PRelayEnabled()) : null;
        map.set("p2p_relay", String.valueOf(boolValueOf != null ? boolValueOf.booleanValue() : false));
    }
}
