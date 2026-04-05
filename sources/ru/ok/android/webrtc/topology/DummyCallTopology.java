package ru.ok.android.webrtc.topology;

import ru.ok.android.webrtc.CallParams;
import ru.ok.android.webrtc.MutableMediaSettings;
import ru.ok.android.webrtc.PeerVideoSettings;
import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.RTCStatistics;
import ru.ok.android.webrtc.Topology;
import ru.ok.android.webrtc.listeners.collection.CallListenersCollection;
import ru.ok.android.webrtc.participant.CallParticipants;
import ru.ok.android.webrtc.utils.time.TimeProvider;

/* JADX INFO: loaded from: classes5.dex */
public final class DummyCallTopology extends CallTopology {
    public DummyCallTopology(CallParticipants callParticipants, CallParams callParams, RTCLog rTCLog, RTCStatistics rTCStatistics, CallListenersCollection callListenersCollection, TimeProvider timeProvider) {
        super(callParticipants, new MutableMediaSettings(), callParams, rTCLog, rTCStatistics, null, null, callListenersCollection, null, null, timeProvider);
    }

    @Override // ru.ok.android.webrtc.topology.CallTopology
    public Runnable getConnectivityControlRunnable() {
        return null;
    }

    @Override // ru.ok.android.webrtc.topology.CallTopology
    public Topology getIdentity() {
        return Topology.DUMMY;
    }

    @Override // ru.ok.android.webrtc.topology.CallTopology
    public String getTag() {
        return "DummyCallTopology";
    }

    @Override // ru.ok.android.webrtc.topology.CallTopology
    public void updatePeerVideoSettings(PeerVideoSettings peerVideoSettings) {
    }
}
