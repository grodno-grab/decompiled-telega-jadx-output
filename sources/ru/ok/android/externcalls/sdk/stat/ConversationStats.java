package ru.ok.android.externcalls.sdk.stat;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.sdk.Conversation;
import ru.ok.android.externcalls.sdk.log.ExtLogger;
import ru.ok.android.externcalls.sdk.stat.candidateschanged.IceCandidatePairChangedStat;
import ru.ok.android.externcalls.sdk.stat.connect.ConversationConnectedToSignalingStat;
import ru.ok.android.externcalls.sdk.stat.connection.PeerConnectionChangedStat;
import ru.ok.android.externcalls.sdk.stat.finish.CallFinishStat;
import ru.ok.android.externcalls.sdk.stat.icerestart.IceRestartStat;
import ru.ok.android.externcalls.sdk.stat.init.CallInitStat;
import ru.ok.android.externcalls.sdk.stat.kws.ConversationKwsStat;
import ru.ok.android.externcalls.sdk.stat.mldownload.MLDownloadStat;
import ru.ok.android.externcalls.sdk.stat.negotiation.NegotiationErrorStat;
import ru.ok.android.externcalls.sdk.stat.p2prelay.P2PRelayRequestedStat;
import ru.ok.android.externcalls.sdk.stat.reconnect.ConversationReconnectStat;
import ru.ok.android.externcalls.sdk.stat.signaling.SignalingTransportStat;
import ru.ok.android.externcalls.sdk.stat.start.ConversationStartedStat;
import ru.ok.android.externcalls.sdk.stat.topology.ServerTopologyRequestedStat;
import ru.ok.android.externcalls.sdk.stat.warmup.ConversationPreparedStat;
import ru.ok.android.webrtc.ConversationIdProvider;
import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.utils.time.TimeProvider;

/* JADX INFO: compiled from: ConversationStats.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class ConversationStats {
    public final CallFinishStat callFinish;
    public final CallInitStat callInitStat;
    public final ConversationConnectedToSignalingStat connectedToSignalingStat;
    public final IceCandidatePairChangedStat iceCandidatePairChangedStat;
    public final IceRestartStat iceRestartStat;
    public final ConversationKwsStat kwsStat;
    public final MLDownloadStat mlDownloadStat;
    public final NegotiationErrorStat negotiationErrorStat;
    public final P2PRelayRequestedStat p2pRelayRequestedStat;
    public final PeerConnectionChangedStat peerConnectionStateChangedStat;
    public final ConversationPreparedStat preparedStat;
    public final ConversationReconnectStat reconnectStat;
    public final ServerTopologyRequestedStat serverTopologyRequestedStat;
    public final ConversationStartedStat startedStat;
    public final SignalingTransportStat wsSignalingStat;

    public ConversationStats(Function0 getEventualStatSender, ExtLogger statReporter, ConversationIdProvider cidProvider, Conversation.CallType callType, TimeProvider timeProvider, RTCLog log, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(getEventualStatSender, "getEventualStatSender");
        Intrinsics.checkNotNullParameter(statReporter, "statReporter");
        Intrinsics.checkNotNullParameter(cidProvider, "cidProvider");
        Intrinsics.checkNotNullParameter(callType, "callType");
        Intrinsics.checkNotNullParameter(timeProvider, "timeProvider");
        Intrinsics.checkNotNullParameter(log, "log");
        this.connectedToSignalingStat = new ConversationConnectedToSignalingStat(timeProvider, getEventualStatSender);
        this.reconnectStat = new ConversationReconnectStat(statReporter, cidProvider);
        this.preparedStat = new ConversationPreparedStat(timeProvider, getEventualStatSender);
        this.startedStat = new ConversationStartedStat(callType, timeProvider, getEventualStatSender);
        this.wsSignalingStat = new SignalingTransportStat(getEventualStatSender, timeProvider, log, z2);
        this.kwsStat = new ConversationKwsStat(getEventualStatSender);
        this.callFinish = new CallFinishStat(getEventualStatSender);
        this.callInitStat = new CallInitStat(callType, z, getEventualStatSender);
        this.iceCandidatePairChangedStat = new IceCandidatePairChangedStat(getEventualStatSender);
        this.iceRestartStat = new IceRestartStat(getEventualStatSender);
        this.serverTopologyRequestedStat = new ServerTopologyRequestedStat(getEventualStatSender, timeProvider);
        this.peerConnectionStateChangedStat = new PeerConnectionChangedStat(getEventualStatSender);
        this.negotiationErrorStat = new NegotiationErrorStat(getEventualStatSender);
        this.mlDownloadStat = new MLDownloadStat(getEventualStatSender);
        this.p2pRelayRequestedStat = new P2PRelayRequestedStat(getEventualStatSender);
    }
}
