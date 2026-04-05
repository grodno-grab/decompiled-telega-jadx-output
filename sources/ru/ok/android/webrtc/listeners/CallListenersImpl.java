package ru.ok.android.webrtc.listeners;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.telegram.tgnet.TLObject;
import ru.ok.android.webrtc.listeners.collection.ActiveSessionRoomParticipantsListenersCollection;
import ru.ok.android.webrtc.listeners.collection.AsrListenersCollection;
import ru.ok.android.webrtc.listeners.collection.AsrOnlineListenersCollection;
import ru.ok.android.webrtc.listeners.collection.CallOptionChangedCollection;
import ru.ok.android.webrtc.listeners.collection.CallShouldRateListenerCollection;
import ru.ok.android.webrtc.listeners.collection.CallUrlSharingListenerCollection;
import ru.ok.android.webrtc.listeners.collection.ChatListenerCollection;
import ru.ok.android.webrtc.listeners.collection.ContactCallListenersCollection;
import ru.ok.android.webrtc.listeners.collection.FeedbackListenersCollection;
import ru.ok.android.webrtc.listeners.collection.FingerprintListenersCollection;
import ru.ok.android.webrtc.listeners.collection.MediaMuteListenerCollection;
import ru.ok.android.webrtc.listeners.collection.NetworkStatusListenersCollection;
import ru.ok.android.webrtc.listeners.collection.ParticipantStateListenersCollection;
import ru.ok.android.webrtc.listeners.collection.ParticipantsListenersCollection;
import ru.ok.android.webrtc.listeners.collection.RecordListenersCollection;
import ru.ok.android.webrtc.listeners.collection.RtcStatsListenersCollection;
import ru.ok.android.webrtc.listeners.collection.SessionRoomAsrRecordInfoListenersCollection;
import ru.ok.android.webrtc.listeners.collection.SessionRoomRecordInfoListenersCollection;
import ru.ok.android.webrtc.listeners.collection.SessionRoomsListenersCollection;
import ru.ok.android.webrtc.listeners.collection.StatsListenersCollection;
import ru.ok.android.webrtc.listeners.collection.TopologyUpgradeListenerCollection;
import ru.ok.android.webrtc.listeners.collection.VideoQualityListenersCollection;
import ru.ok.android.webrtc.listeners.collection.WaitingRoomListenersCollection;
import ru.ok.android.webrtc.listeners.proxy.ActiveSessionRoomParticipantsListenerProxy;
import ru.ok.android.webrtc.listeners.proxy.ActiveSessionRoomParticipantsListenerProxyImpl;
import ru.ok.android.webrtc.listeners.proxy.AsrListenerProxy;
import ru.ok.android.webrtc.listeners.proxy.AsrListenerProxyImpl;
import ru.ok.android.webrtc.listeners.proxy.AsrOnlineListenerProxy;
import ru.ok.android.webrtc.listeners.proxy.AsrOnlineListenerProxyImpl;
import ru.ok.android.webrtc.listeners.proxy.CallContactCallListenerProxyImpl;
import ru.ok.android.webrtc.listeners.proxy.CallOptionChangedListenerProxy;
import ru.ok.android.webrtc.listeners.proxy.CallOptionChangedListenerProxyImpl;
import ru.ok.android.webrtc.listeners.proxy.ChatListenerProxy;
import ru.ok.android.webrtc.listeners.proxy.ChatListenerProxyImpl;
import ru.ok.android.webrtc.listeners.proxy.ContactCallListenerProxy;
import ru.ok.android.webrtc.listeners.proxy.FeedbackListenerProxy;
import ru.ok.android.webrtc.listeners.proxy.FeedbackListenerProxyImpl;
import ru.ok.android.webrtc.listeners.proxy.FingerprintListenerProxy;
import ru.ok.android.webrtc.listeners.proxy.FingerprintListenerProxyImpl;
import ru.ok.android.webrtc.listeners.proxy.MediaMuteListenerProxyImpl;
import ru.ok.android.webrtc.listeners.proxy.NetworkStatusListenerProxy;
import ru.ok.android.webrtc.listeners.proxy.NetworkStatusListenerProxyImpl;
import ru.ok.android.webrtc.listeners.proxy.ParticipantStateListenerProxy;
import ru.ok.android.webrtc.listeners.proxy.ParticipantStateListenerProxyImpl;
import ru.ok.android.webrtc.listeners.proxy.ParticipantsListenerProxy;
import ru.ok.android.webrtc.listeners.proxy.ParticipantsListenerProxyImpl;
import ru.ok.android.webrtc.listeners.proxy.RateCallListenerProxy;
import ru.ok.android.webrtc.listeners.proxy.RateListenersCollectionProxyImpl;
import ru.ok.android.webrtc.listeners.proxy.RecordListenerProxy;
import ru.ok.android.webrtc.listeners.proxy.RecordListenerProxyImpl;
import ru.ok.android.webrtc.listeners.proxy.RtcStatsListenerProxy;
import ru.ok.android.webrtc.listeners.proxy.RtcStatsListenerProxyImpl;
import ru.ok.android.webrtc.listeners.proxy.SessionRoomAsrRecordInfoListenerProxyImpl;
import ru.ok.android.webrtc.listeners.proxy.SessionRoomAsrRecordListenerProxy;
import ru.ok.android.webrtc.listeners.proxy.SessionRoomRecordInfoListenerProxy;
import ru.ok.android.webrtc.listeners.proxy.SessionRoomRecordInfoListenerProxyImpl;
import ru.ok.android.webrtc.listeners.proxy.SessionRoomsListenerProxy;
import ru.ok.android.webrtc.listeners.proxy.SessionRoomsListenerProxyImpl;
import ru.ok.android.webrtc.listeners.proxy.StatsListenerProxy;
import ru.ok.android.webrtc.listeners.proxy.StatsListenerProxyImpl;
import ru.ok.android.webrtc.listeners.proxy.TopologyUpgradeStatEventListenerProxy;
import ru.ok.android.webrtc.listeners.proxy.TopologyUpgradeStatEventListenerProxyImpl;
import ru.ok.android.webrtc.listeners.proxy.UrlSharingListenerProxy;
import ru.ok.android.webrtc.listeners.proxy.UrlSharingListenerProxyImpl;
import ru.ok.android.webrtc.listeners.proxy.VideoQualityListenerProxy;
import ru.ok.android.webrtc.listeners.proxy.VideoQualityListenerProxyImpl;
import ru.ok.android.webrtc.listeners.proxy.WaitingRoomListenerProxy;
import ru.ok.android.webrtc.listeners.proxy.WaitingRoomListenerProxyImpl;

/* JADX INFO: loaded from: classes5.dex */
public final class CallListenersImpl implements CallListeners, ActiveSessionRoomParticipantsListenersCollection, FingerprintListenersCollection, ParticipantsListenersCollection, WaitingRoomListenersCollection, NetworkStatusListenersCollection, SessionRoomsListenersCollection, SessionRoomRecordInfoListenersCollection, SessionRoomAsrRecordInfoListenersCollection, RecordListenersCollection, FeedbackListenersCollection, ContactCallListenersCollection, VideoQualityListenersCollection, AsrListenersCollection, ParticipantStateListenersCollection, AsrOnlineListenersCollection, CallShouldRateListenerCollection, CallUrlSharingListenerCollection, ChatListenerCollection, MediaMuteListenerCollection, StatsListenersCollection, RtcStatsListenersCollection, TopologyUpgradeListenerCollection, CallOptionChangedCollection {
    public final ActiveSessionRoomParticipantsListenerProxyImpl a;
    public final FingerprintListenerProxyImpl b;
    public final ParticipantsListenerProxyImpl c;
    public final WaitingRoomListenerProxyImpl d;
    public final NetworkStatusListenerProxyImpl e;
    public final SessionRoomsListenerProxyImpl f;
    public final SessionRoomRecordInfoListenerProxyImpl g;
    public final SessionRoomAsrRecordInfoListenerProxyImpl h;
    public final RecordListenerProxyImpl i;
    public final FeedbackListenerProxyImpl j;
    public final CallContactCallListenerProxyImpl k;
    public final VideoQualityListenerProxyImpl l;
    public final AsrListenerProxyImpl m;
    public final ParticipantStateListenerProxyImpl n;
    public final AsrOnlineListenerProxyImpl o;
    public final RateListenersCollectionProxyImpl p;
    public final UrlSharingListenerProxyImpl q;
    public final ChatListenerProxyImpl r;
    public final MediaMuteListenerProxyImpl s;
    public final StatsListenerProxyImpl t;
    public final RtcStatsListenerProxyImpl u;
    public final TopologyUpgradeStatEventListenerProxyImpl v;
    public final CallOptionChangedListenerProxyImpl w;

    public CallListenersImpl() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 8388607, null);
    }

    @Override // ru.ok.android.webrtc.listeners.collection.ActiveSessionRoomParticipantsListenersCollection
    public void addActiveSessionRoomParticipantsListener(CallActiveSessionRoomParticipantsListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a.addActiveSessionRoomParticipantsListener(listener);
    }

    @Override // ru.ok.android.webrtc.listeners.collection.AsrListenersCollection
    public void addAsrListener(CallAsrListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.m.addAsrListener(listener);
    }

    @Override // ru.ok.android.webrtc.listeners.collection.AsrOnlineListenersCollection
    public void addAsrOnlineListener(CallAsrOnlineListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.o.addAsrOnlineListener(listener);
    }

    @Override // ru.ok.android.webrtc.listeners.collection.CallOptionChangedCollection
    public void addCallOptionChangedListener(CallOptionChangedListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.w.addCallOptionChangedListener(listener);
    }

    @Override // ru.ok.android.webrtc.listeners.collection.CallShouldRateListenerCollection
    public void addCallShouldRateListener(ShouldRateCallListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.p.addCallShouldRateListener(listener);
    }

    @Override // ru.ok.android.webrtc.listeners.collection.ChatListenerCollection
    public void addChatListener(CallChatListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.r.addChatListener(listener);
    }

    @Override // ru.ok.android.webrtc.listeners.collection.ContactCallListenersCollection
    public void addContactCallListener(CallContactCallListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.k.addContactCallListener(listener);
    }

    @Override // ru.ok.android.webrtc.listeners.collection.FeedbackListenersCollection
    public void addFeedbackListener(CallFeedbackListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.j.addFeedbackListener(listener);
    }

    @Override // ru.ok.android.webrtc.listeners.collection.FingerprintListenersCollection
    public void addFingerprintListener(CallFingerprintListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.b.addFingerprintListener(listener);
    }

    @Override // ru.ok.android.webrtc.listeners.collection.MediaMuteListenerCollection
    public void addMediaMuteListener(CallMediaMuteListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.s.addMediaMuteListener(listener);
    }

    @Override // ru.ok.android.webrtc.listeners.collection.NetworkStatusListenersCollection
    public void addNetworkStatusListener(CallNetworkStatusListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.e.addNetworkStatusListener(listener);
    }

    @Override // ru.ok.android.webrtc.listeners.collection.ParticipantStateListenersCollection
    public void addParticipantStateListener(CallParticipantStateListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.n.addParticipantStateListener(listener);
    }

    @Override // ru.ok.android.webrtc.listeners.collection.ParticipantsListenersCollection
    public void addParticipantsListener(CallParticipantsListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.c.addParticipantsListener(listener);
    }

    @Override // ru.ok.android.webrtc.listeners.collection.RecordListenersCollection
    public void addRecordListener(CallRecordListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.i.addRecordListener(listener);
    }

    @Override // ru.ok.android.webrtc.listeners.collection.RtcStatsListenersCollection
    public void addRtcStatsListener(CallRtcStatsListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.u.addRtcStatsListener(listener);
    }

    @Override // ru.ok.android.webrtc.listeners.collection.SessionRoomAsrRecordInfoListenersCollection
    public void addSessionRoomAsrRecordInfoListener(CallSessionRoomAsrRecordListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.h.addSessionRoomAsrRecordInfoListener(listener);
    }

    @Override // ru.ok.android.webrtc.listeners.collection.SessionRoomsListenersCollection
    public void addSessionRoomListener(CallSessionRoomsListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f.addSessionRoomListener(listener);
    }

    @Override // ru.ok.android.webrtc.listeners.collection.SessionRoomRecordInfoListenersCollection
    public void addSessionRoomRecordInfoListener(CallSessionRoomRecordInfoListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.g.addSessionRoomRecordInfoListener(listener);
    }

    @Override // ru.ok.android.webrtc.listeners.collection.StatsListenersCollection
    public void addStatsListener(CallStatsListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.t.addStatsListener(listener);
    }

    @Override // ru.ok.android.webrtc.listeners.collection.TopologyUpgradeListenerCollection
    public void addTopologyUpgradeStatEventListener(TopologyUpgradeStatEventListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.v.addTopologyUpgradeStatEventListener(listener);
    }

    @Override // ru.ok.android.webrtc.listeners.collection.CallUrlSharingListenerCollection
    public void addUrlSharingListener(CallUrlSharingListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.q.addUrlSharingListener(listener);
    }

    @Override // ru.ok.android.webrtc.listeners.collection.VideoQualityListenersCollection
    public void addVideoQualityUpdateListener(CallVideoQualityUpdateListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.l.addVideoQualityUpdateListener(listener);
    }

    @Override // ru.ok.android.webrtc.listeners.collection.WaitingRoomListenersCollection
    public void addWaitingRoomListener(CallWaitingRoomListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.d.addWaitingRoomListener(listener);
    }

    @Override // ru.ok.android.webrtc.listeners.proxy.CallListenersProxy
    public ActiveSessionRoomParticipantsListenerProxy getActiveSessionRoomParticipantsListenerProxy() {
        return this.a;
    }

    @Override // ru.ok.android.webrtc.listeners.proxy.CallListenersProxy
    public AsrListenerProxy getAsrListenerProxy() {
        return this.m;
    }

    public AsrOnlineListenerProxy getAsrOnlineListenerProxy() {
        return this.o;
    }

    public CallOptionChangedListenerProxy getCallOptionChangedListenerProxy() {
        return this.w;
    }

    @Override // ru.ok.android.webrtc.listeners.proxy.CallListenersProxy
    public ChatListenerProxy getChatListenerProxy() {
        return this.r;
    }

    @Override // ru.ok.android.webrtc.listeners.proxy.CallListenersProxy
    public ContactCallListenerProxy getContactCallListenerProxy() {
        return this.k;
    }

    @Override // ru.ok.android.webrtc.listeners.proxy.CallListenersProxy
    public FeedbackListenerProxy getFeedbackListenerProxy() {
        return this.j;
    }

    public FingerprintListenerProxy getFingerprintListenerProxy() {
        return this.b;
    }

    @Override // ru.ok.android.webrtc.listeners.proxy.CallListenersProxy
    public NetworkStatusListenerProxy getNetworkStatusListenerProxy() {
        return this.e;
    }

    @Override // ru.ok.android.webrtc.listeners.proxy.CallListenersProxy
    public ParticipantStateListenerProxy getParticipantStateListenerProxy() {
        return this.n;
    }

    @Override // ru.ok.android.webrtc.listeners.proxy.CallListenersProxy
    public ParticipantsListenerProxy getParticipantsListenerProxy() {
        return this.c;
    }

    @Override // ru.ok.android.webrtc.listeners.proxy.CallListenersProxy
    public RateCallListenerProxy getRateCallListenersProxy() {
        return this.p;
    }

    @Override // ru.ok.android.webrtc.listeners.proxy.CallListenersProxy
    public RecordListenerProxy getRecordProxy() {
        return this.i;
    }

    public RtcStatsListenerProxy getRtcStatsListenerProxy() {
        return this.u;
    }

    @Override // ru.ok.android.webrtc.listeners.proxy.CallListenersProxy
    public SessionRoomAsrRecordListenerProxy getSessionRoomAsrRecordInfoProxy() {
        return this.h;
    }

    @Override // ru.ok.android.webrtc.listeners.proxy.CallListenersProxy
    public SessionRoomRecordInfoListenerProxy getSessionRoomRecordInfoProxy() {
        return this.g;
    }

    @Override // ru.ok.android.webrtc.listeners.proxy.CallListenersProxy
    public SessionRoomsListenerProxy getSessionRoomsListenerProxy() {
        return this.f;
    }

    public StatsListenerProxy getStatsListenerProxy() {
        return this.t;
    }

    public TopologyUpgradeStatEventListenerProxy getTopologyUpgradeListenerProxy() {
        return this.v;
    }

    @Override // ru.ok.android.webrtc.listeners.proxy.CallListenersProxy
    public UrlSharingListenerProxy getUrlSharingListenerProxy() {
        return this.q;
    }

    @Override // ru.ok.android.webrtc.listeners.proxy.CallListenersProxy
    public VideoQualityListenerProxy getVideoQualityListenerProxy() {
        return this.l;
    }

    @Override // ru.ok.android.webrtc.listeners.proxy.CallListenersProxy
    public WaitingRoomListenerProxy getWaitingRoomListenerProxy() {
        return this.d;
    }

    @Override // ru.ok.android.webrtc.listeners.collection.ActiveSessionRoomParticipantsListenersCollection
    public void removeActiveSessionRoomParticipantsListener(CallActiveSessionRoomParticipantsListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a.removeActiveSessionRoomParticipantsListener(listener);
    }

    @Override // ru.ok.android.webrtc.listeners.collection.ParticipantsListenersCollection
    public void removeParticipantsListener(CallParticipantsListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.c.removeParticipantsListener(listener);
    }

    public CallListenersImpl(ActiveSessionRoomParticipantsListenerProxyImpl activeSessionRoomParticipantsListenerProxyImpl, FingerprintListenerProxyImpl fingerprintListenerProxyImpl, ParticipantsListenerProxyImpl participantsListenerProxyImpl, WaitingRoomListenerProxyImpl waitingRoomListenerProxyImpl, NetworkStatusListenerProxyImpl networkStatusListenerProxyImpl, SessionRoomsListenerProxyImpl sessionRoomsListenerProxyImpl, SessionRoomRecordInfoListenerProxyImpl sessionRoomRecordInfoListenerProxyImpl, SessionRoomAsrRecordInfoListenerProxyImpl sessionRoomAsrRecordInfoListenerProxyImpl, RecordListenerProxyImpl recordListenerProxyImpl, FeedbackListenerProxyImpl feedbackListenerProxyImpl, CallContactCallListenerProxyImpl contactCallListenerProxyImpl, VideoQualityListenerProxyImpl videoQualityListenerProxyImpl, AsrListenerProxyImpl asrListenerProxyImpl, ParticipantStateListenerProxyImpl participantStateListenerProxyImpl, AsrOnlineListenerProxyImpl asrOnlineListenerProxyImpl, RateListenersCollectionProxyImpl rateCallListenerProxyImpl, UrlSharingListenerProxyImpl urlSharingListenerProxyImpl, ChatListenerProxyImpl chatListenerProxyImpl, MediaMuteListenerProxyImpl mediaMuteListenerProxyImpl, StatsListenerProxyImpl statsListenerProxyImpl, RtcStatsListenerProxyImpl rtcStatsListenerProxyImpl, TopologyUpgradeStatEventListenerProxyImpl topologyUpgradeListenerProxyImpl, CallOptionChangedListenerProxyImpl callOptionChangedListenerProxyImpl) {
        Intrinsics.checkNotNullParameter(activeSessionRoomParticipantsListenerProxyImpl, "activeSessionRoomParticipantsListenerProxyImpl");
        Intrinsics.checkNotNullParameter(fingerprintListenerProxyImpl, "fingerprintListenerProxyImpl");
        Intrinsics.checkNotNullParameter(participantsListenerProxyImpl, "participantsListenerProxyImpl");
        Intrinsics.checkNotNullParameter(waitingRoomListenerProxyImpl, "waitingRoomListenerProxyImpl");
        Intrinsics.checkNotNullParameter(networkStatusListenerProxyImpl, "networkStatusListenerProxyImpl");
        Intrinsics.checkNotNullParameter(sessionRoomsListenerProxyImpl, "sessionRoomsListenerProxyImpl");
        Intrinsics.checkNotNullParameter(sessionRoomRecordInfoListenerProxyImpl, "sessionRoomRecordInfoListenerProxyImpl");
        Intrinsics.checkNotNullParameter(sessionRoomAsrRecordInfoListenerProxyImpl, "sessionRoomAsrRecordInfoListenerProxyImpl");
        Intrinsics.checkNotNullParameter(recordListenerProxyImpl, "recordListenerProxyImpl");
        Intrinsics.checkNotNullParameter(feedbackListenerProxyImpl, "feedbackListenerProxyImpl");
        Intrinsics.checkNotNullParameter(contactCallListenerProxyImpl, "contactCallListenerProxyImpl");
        Intrinsics.checkNotNullParameter(videoQualityListenerProxyImpl, "videoQualityListenerProxyImpl");
        Intrinsics.checkNotNullParameter(asrListenerProxyImpl, "asrListenerProxyImpl");
        Intrinsics.checkNotNullParameter(participantStateListenerProxyImpl, "participantStateListenerProxyImpl");
        Intrinsics.checkNotNullParameter(asrOnlineListenerProxyImpl, "asrOnlineListenerProxyImpl");
        Intrinsics.checkNotNullParameter(rateCallListenerProxyImpl, "rateCallListenerProxyImpl");
        Intrinsics.checkNotNullParameter(urlSharingListenerProxyImpl, "urlSharingListenerProxyImpl");
        Intrinsics.checkNotNullParameter(chatListenerProxyImpl, "chatListenerProxyImpl");
        Intrinsics.checkNotNullParameter(mediaMuteListenerProxyImpl, "mediaMuteListenerProxyImpl");
        Intrinsics.checkNotNullParameter(statsListenerProxyImpl, "statsListenerProxyImpl");
        Intrinsics.checkNotNullParameter(rtcStatsListenerProxyImpl, "rtcStatsListenerProxyImpl");
        Intrinsics.checkNotNullParameter(topologyUpgradeListenerProxyImpl, "topologyUpgradeListenerProxyImpl");
        Intrinsics.checkNotNullParameter(callOptionChangedListenerProxyImpl, "callOptionChangedListenerProxyImpl");
        this.a = activeSessionRoomParticipantsListenerProxyImpl;
        this.b = fingerprintListenerProxyImpl;
        this.c = participantsListenerProxyImpl;
        this.d = waitingRoomListenerProxyImpl;
        this.e = networkStatusListenerProxyImpl;
        this.f = sessionRoomsListenerProxyImpl;
        this.g = sessionRoomRecordInfoListenerProxyImpl;
        this.h = sessionRoomAsrRecordInfoListenerProxyImpl;
        this.i = recordListenerProxyImpl;
        this.j = feedbackListenerProxyImpl;
        this.k = contactCallListenerProxyImpl;
        this.l = videoQualityListenerProxyImpl;
        this.m = asrListenerProxyImpl;
        this.n = participantStateListenerProxyImpl;
        this.o = asrOnlineListenerProxyImpl;
        this.p = rateCallListenerProxyImpl;
        this.q = urlSharingListenerProxyImpl;
        this.r = chatListenerProxyImpl;
        this.s = mediaMuteListenerProxyImpl;
        this.t = statsListenerProxyImpl;
        this.u = rtcStatsListenerProxyImpl;
        this.v = topologyUpgradeListenerProxyImpl;
        this.w = callOptionChangedListenerProxyImpl;
    }

    public /* synthetic */ CallListenersImpl(ActiveSessionRoomParticipantsListenerProxyImpl activeSessionRoomParticipantsListenerProxyImpl, FingerprintListenerProxyImpl fingerprintListenerProxyImpl, ParticipantsListenerProxyImpl participantsListenerProxyImpl, WaitingRoomListenerProxyImpl waitingRoomListenerProxyImpl, NetworkStatusListenerProxyImpl networkStatusListenerProxyImpl, SessionRoomsListenerProxyImpl sessionRoomsListenerProxyImpl, SessionRoomRecordInfoListenerProxyImpl sessionRoomRecordInfoListenerProxyImpl, SessionRoomAsrRecordInfoListenerProxyImpl sessionRoomAsrRecordInfoListenerProxyImpl, RecordListenerProxyImpl recordListenerProxyImpl, FeedbackListenerProxyImpl feedbackListenerProxyImpl, CallContactCallListenerProxyImpl callContactCallListenerProxyImpl, VideoQualityListenerProxyImpl videoQualityListenerProxyImpl, AsrListenerProxyImpl asrListenerProxyImpl, ParticipantStateListenerProxyImpl participantStateListenerProxyImpl, AsrOnlineListenerProxyImpl asrOnlineListenerProxyImpl, RateListenersCollectionProxyImpl rateListenersCollectionProxyImpl, UrlSharingListenerProxyImpl urlSharingListenerProxyImpl, ChatListenerProxyImpl chatListenerProxyImpl, MediaMuteListenerProxyImpl mediaMuteListenerProxyImpl, StatsListenerProxyImpl statsListenerProxyImpl, RtcStatsListenerProxyImpl rtcStatsListenerProxyImpl, TopologyUpgradeStatEventListenerProxyImpl topologyUpgradeStatEventListenerProxyImpl, CallOptionChangedListenerProxyImpl callOptionChangedListenerProxyImpl, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new ActiveSessionRoomParticipantsListenerProxyImpl() : activeSessionRoomParticipantsListenerProxyImpl, (i & 2) != 0 ? new FingerprintListenerProxyImpl() : fingerprintListenerProxyImpl, (i & 4) != 0 ? new ParticipantsListenerProxyImpl() : participantsListenerProxyImpl, (i & 8) != 0 ? new WaitingRoomListenerProxyImpl() : waitingRoomListenerProxyImpl, (i & 16) != 0 ? new NetworkStatusListenerProxyImpl() : networkStatusListenerProxyImpl, (i & 32) != 0 ? new SessionRoomsListenerProxyImpl() : sessionRoomsListenerProxyImpl, (i & 64) != 0 ? new SessionRoomRecordInfoListenerProxyImpl() : sessionRoomRecordInfoListenerProxyImpl, (i & 128) != 0 ? new SessionRoomAsrRecordInfoListenerProxyImpl() : sessionRoomAsrRecordInfoListenerProxyImpl, (i & 256) != 0 ? new RecordListenerProxyImpl() : recordListenerProxyImpl, (i & 512) != 0 ? new FeedbackListenerProxyImpl() : feedbackListenerProxyImpl, (i & 1024) != 0 ? new CallContactCallListenerProxyImpl() : callContactCallListenerProxyImpl, (i & 2048) != 0 ? new VideoQualityListenerProxyImpl() : videoQualityListenerProxyImpl, (i & 4096) != 0 ? new AsrListenerProxyImpl() : asrListenerProxyImpl, (i & 8192) != 0 ? new ParticipantStateListenerProxyImpl() : participantStateListenerProxyImpl, (i & 16384) != 0 ? new AsrOnlineListenerProxyImpl() : asrOnlineListenerProxyImpl, (i & 32768) != 0 ? new RateListenersCollectionProxyImpl() : rateListenersCollectionProxyImpl, (i & 65536) != 0 ? new UrlSharingListenerProxyImpl() : urlSharingListenerProxyImpl, (i & 131072) != 0 ? new ChatListenerProxyImpl() : chatListenerProxyImpl, (i & 262144) != 0 ? new MediaMuteListenerProxyImpl() : mediaMuteListenerProxyImpl, (i & TLObject.FLAG_19) != 0 ? new StatsListenerProxyImpl() : statsListenerProxyImpl, (i & 1048576) != 0 ? new RtcStatsListenerProxyImpl() : rtcStatsListenerProxyImpl, (i & TLObject.FLAG_21) != 0 ? new TopologyUpgradeStatEventListenerProxyImpl() : topologyUpgradeStatEventListenerProxyImpl, (i & TLObject.FLAG_22) != 0 ? new CallOptionChangedListenerProxyImpl() : callOptionChangedListenerProxyImpl);
    }
}
