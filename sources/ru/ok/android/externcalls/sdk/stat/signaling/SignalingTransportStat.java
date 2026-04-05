package ru.ok.android.externcalls.sdk.stat.signaling;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Collection;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import ru.ok.android.externcalls.analytics.events.EventItemValueKt;
import ru.ok.android.externcalls.analytics.events.EventItemsMap;
import ru.ok.android.externcalls.sdk.stat.signaling.SignalingTracker;
import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.signaling.api.SignalingStat;
import ru.ok.android.webrtc.stat.call.methods.eventual.CallEventualStatSender;
import ru.ok.android.webrtc.utils.time.TimeProvider;

/* JADX INFO: compiled from: SignalingTransportStat.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class SignalingTransportStat implements SignalingStat {
    private static final Companion Companion = new Companion(null);
    private boolean connectedAtLeastOnceInCall;
    private Long firstFailTime;
    private final Function0 getEventualStatSender;
    private final boolean isSummaryStatsEnabled;
    private long lastMessageReceived;
    private final RTCLog log;
    private final SignalingTracker signalingPingTracker;
    private final SignalingTracker signalingTracker;
    private long startConnectTime;
    private final TimeProvider timeProvider;

    public SignalingTransportStat(Function0 getEventualStatSender, TimeProvider timeProvider, RTCLog log, boolean z) {
        Intrinsics.checkNotNullParameter(getEventualStatSender, "getEventualStatSender");
        Intrinsics.checkNotNullParameter(timeProvider, "timeProvider");
        Intrinsics.checkNotNullParameter(log, "log");
        this.getEventualStatSender = getEventualStatSender;
        this.timeProvider = timeProvider;
        this.log = log;
        this.isSummaryStatsEnabled = z;
        this.signalingTracker = z ? new SignalingTracker(timeProvider) : null;
        this.signalingPingTracker = z ? new SignalingTracker(timeProvider) : null;
    }

    @Override // ru.ok.android.webrtc.signaling.api.SignalingStat
    public void onRestart(SignalingStat.SignalingType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        report$default(this, type.getEventByType(SignalingStat.SignalingEventType.RESTART), null, 2, null);
    }

    @Override // ru.ok.android.webrtc.signaling.api.SignalingStat
    public void onConnect(SignalingStat.SignalingType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.startConnectTime = this.timeProvider.getMsSinceBoot();
    }

    @Override // ru.ok.android.webrtc.signaling.api.SignalingStat
    public void onConnected(SignalingStat.SignalingType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.firstFailTime = null;
        this.lastMessageReceived = 0L;
        long msSinceBoot = this.timeProvider.getMsSinceBoot() - this.startConnectTime;
        if (this.connectedAtLeastOnceInCall) {
            report(type.getEventByType(SignalingStat.SignalingEventType.RECONNECTED), Integer.valueOf((int) msSinceBoot));
        } else {
            this.connectedAtLeastOnceInCall = true;
            report(type.getEventByType(SignalingStat.SignalingEventType.CONNECTED), Integer.valueOf((int) msSinceBoot));
        }
    }

    @Override // ru.ok.android.webrtc.signaling.api.SignalingStat
    public void onMessageReceived(SignalingStat.SignalingType type, String str, boolean z) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.lastMessageReceived = this.timeProvider.getMsSinceBoot();
        if (!this.isSummaryStatsEnabled || str == null) {
            return;
        }
        if (z) {
            SignalingTracker signalingTracker = this.signalingPingTracker;
            if (signalingTracker != null) {
                signalingTracker.onAnswer(str);
            }
            SignalingTracker signalingTracker2 = this.signalingPingTracker;
            if (signalingTracker2 != null) {
                signalingTracker2.onRequest(str);
                return;
            }
            return;
        }
        SignalingTracker signalingTracker3 = this.signalingTracker;
        if (signalingTracker3 != null) {
            signalingTracker3.onAnswer(str);
        }
    }

    @Override // ru.ok.android.webrtc.signaling.api.SignalingStat
    public void onCommandSent(SignalingStat.SignalingType type, String str, boolean z) {
        SignalingTracker signalingTracker;
        Intrinsics.checkNotNullParameter(type, "type");
        if (!this.isSummaryStatsEnabled || str == null || z || (signalingTracker = this.signalingTracker) == null) {
            return;
        }
        signalingTracker.onRequest(str);
    }

    @Override // ru.ok.android.webrtc.signaling.api.SignalingStat
    public void onDisconnectedSuccessfully(SignalingStat.SignalingType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        reportPingSummary();
    }

    public void onCallFinished() {
        reportCommandSummary();
    }

    @Override // ru.ok.android.webrtc.signaling.api.SignalingStat
    public void onFailedByPings(SignalingStat.SignalingType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        long msSinceBoot = this.timeProvider.getMsSinceBoot() - this.lastMessageReceived;
        onFailed();
        report(type.getEventByType(SignalingStat.SignalingEventType.FAILED_BY_PINGS), Integer.valueOf((int) msSinceBoot));
        reportPingSummary();
    }

    @Override // ru.ok.android.webrtc.signaling.api.SignalingStat
    public void onFailedByException(SignalingStat.SignalingType type, Throwable t) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(t, "t");
        onFailed();
        String message = t.getMessage();
        if (message == null) {
            StringWriter stringWriter = new StringWriter();
            t.printStackTrace(new PrintWriter(stringWriter));
            message = stringWriter.toString();
        }
        Intrinsics.checkNotNull(message);
        report(type.getEventByType(SignalingStat.SignalingEventType.FAILED_BY_EXCEPTION), StringsKt.take(message, 300));
        reportPingSummary();
    }

    private final void onFailed() {
        if (this.firstFailTime == null) {
            this.firstFailTime = Long.valueOf(this.timeProvider.getMsSinceBoot());
        }
    }

    @Override // ru.ok.android.webrtc.signaling.api.SignalingStat
    public void onTimeout(SignalingStat.SignalingType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        Long l = this.firstFailTime;
        Long lValueOf = l != null ? Long.valueOf(this.timeProvider.getMsSinceBoot() - l.longValue()) : null;
        report(type.getEventByType(SignalingStat.SignalingEventType.TIMEOUT), lValueOf != null ? Integer.valueOf((int) lValueOf.longValue()) : null);
        reportPingSummary();
    }

    private final void reportCommandSummary() {
        SignalingTracker signalingTracker;
        Collection<SignalingTracker.StatisticsInfo> collectionExtractStatistics;
        if (!this.isSummaryStatsEnabled || (signalingTracker = this.signalingTracker) == null || (collectionExtractStatistics = signalingTracker.extractStatistics()) == null) {
            return;
        }
        for (SignalingTracker.StatisticsInfo statisticsInfo : collectionExtractStatistics) {
            CallEventualStatSender callEventualStatSender = (CallEventualStatSender) this.getEventualStatSender.invoke();
            if (callEventualStatSender != null) {
                EventItemsMap eventItemsMap = new EventItemsMap();
                eventItemsMap.set("api_method", statisticsInfo.getName());
                addCommonStats(eventItemsMap, statisticsInfo);
                Unit unit = Unit.INSTANCE;
                CallEventualStatSender.send$default(callEventualStatSender, "signaling_command_summary", null, eventItemsMap, 2, null);
            }
        }
    }

    private final void reportPingSummary() {
        SignalingTracker signalingTracker;
        Collection collectionExtractStatistics;
        SignalingTracker.StatisticsInfo statisticsInfo;
        CallEventualStatSender callEventualStatSender;
        if (!this.isSummaryStatsEnabled || (signalingTracker = this.signalingPingTracker) == null || (collectionExtractStatistics = signalingTracker.extractStatistics()) == null || (statisticsInfo = (SignalingTracker.StatisticsInfo) CollectionsKt.firstOrNull(collectionExtractStatistics)) == null || (callEventualStatSender = (CallEventualStatSender) this.getEventualStatSender.invoke()) == null) {
            return;
        }
        EventItemsMap eventItemsMap = new EventItemsMap();
        addCommonStats(eventItemsMap, statisticsInfo);
        Unit unit = Unit.INSTANCE;
        CallEventualStatSender.send$default(callEventualStatSender, "signaling_ping_summary", null, eventItemsMap, 2, null);
    }

    private final void addCommonStats(EventItemsMap eventItemsMap, SignalingTracker.StatisticsInfo statisticsInfo) {
        eventItemsMap.set("min_value", Long.valueOf(statisticsInfo.getMinValue()));
        eventItemsMap.set("max_value", Long.valueOf(statisticsInfo.getMaxValue()));
        eventItemsMap.set("avg_value", Long.valueOf(statisticsInfo.getAverage()));
        Long median = statisticsInfo.getMedian();
        Long quantile95 = statisticsInfo.getQuantile95();
        if (median == null || quantile95 == null) {
            this.log.reportException("SignalingTransportStat", "issue with OnlineQuantilesApproximator", new IllegalStateException("NaN or Inf in statistics tracking " + statisticsInfo.getName() + " signaling request"));
        }
        eventItemsMap.set("median_value", median);
        eventItemsMap.set("p95_value", quantile95);
        eventItemsMap.set("values_count", Integer.valueOf(statisticsInfo.getCount()));
    }

    static /* synthetic */ void report$default(SignalingTransportStat signalingTransportStat, String str, Integer num, int i, Object obj) {
        if ((i & 2) != 0) {
            num = null;
        }
        signalingTransportStat.report(str, num);
    }

    private final void report(String str, Integer num) {
        CallEventualStatSender callEventualStatSender = (CallEventualStatSender) this.getEventualStatSender.invoke();
        if (callEventualStatSender != null) {
            CallEventualStatSender.send$default(callEventualStatSender, str, num != null ? EventItemValueKt.toEventItemValue(num.intValue()) : null, null, 4, null);
        }
    }

    private final void report(String str, String str2) {
        CallEventualStatSender callEventualStatSender = (CallEventualStatSender) this.getEventualStatSender.invoke();
        if (callEventualStatSender != null) {
            CallEventualStatSender.send$default(callEventualStatSender, str, EventItemValueKt.toEventItemValue(str2), null, 4, null);
        }
    }

    /* JADX INFO: compiled from: SignalingTransportStat.kt */
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
