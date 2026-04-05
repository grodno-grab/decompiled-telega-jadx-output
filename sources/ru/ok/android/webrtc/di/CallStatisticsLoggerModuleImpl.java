package ru.ok.android.webrtc.di;

import android.content.Context;
import android.net.ConnectivityManager;
import android.telephony.TelephonyManager;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import okcalls.d1;
import ru.ok.android.webrtc.CallParams;
import ru.ok.android.webrtc.ConversationIdProvider;
import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.stat.CallAnalytics;
import ru.ok.android.webrtc.stat.call.CallStatisticsLogger;
import ru.ok.android.webrtc.stat.call.internal.ConnectivityTracker;
import ru.ok.android.webrtc.stat.call.methods.CallParticipantLog;
import ru.ok.android.webrtc.stat.call.methods.CallStatConnectLog;
import ru.ok.android.webrtc.stat.call.methods.CallStatLog;
import ru.ok.android.webrtc.stat.call.methods.battery.CallBatteryRetriever;
import ru.ok.android.webrtc.stat.call.methods.battery.CallBatteryStatSenderImpl;
import ru.ok.android.webrtc.stat.call.methods.call_stat.ConnectionStatistics;
import ru.ok.android.webrtc.stat.call.methods.call_stat.ConversationInfoStatistics;
import ru.ok.android.webrtc.stat.call.methods.call_stat.NetworkInfoStatistics;
import ru.ok.android.webrtc.stat.call.methods.call_stat.TopologyStatistics;
import ru.ok.android.webrtc.stat.call.methods.eventual.CallEventualStatSender;
import ru.ok.android.webrtc.stat.call.methods.eventual.CallEventualStatSenderImpl;
import ru.ok.android.webrtc.stat.codec.ActiveEncodersStats;
import ru.ok.android.webrtc.stat.cpu.HardwareInfoPeriodicRetriever;
import ru.ok.android.webrtc.utils.TopologyProvider;
import ru.ok.android.webrtc.utils.time.TimeProvider;

/* JADX INFO: loaded from: classes5.dex */
public final class CallStatisticsLoggerModuleImpl implements CallStatisticsLoggerModule {
    public final CallAnalytics a;
    public final Lazy b;
    public final TopologyStatistics c;
    public final ConnectionStatistics d;
    public final ConversationInfoStatistics e;
    public final NetworkInfoStatistics f;
    public final CallStatConnectLog g;
    public final CallParticipantLog h;
    public final CallStatLog i;
    public final HardwareInfoPeriodicRetriever j;
    public final CallEventualStatSenderImpl k;
    public final ConnectivityTracker l;
    public final CallBatteryStatSenderImpl m;
    public final ActiveEncodersStats n;

    public CallStatisticsLoggerModuleImpl(Context applicationContext, CallAnalytics analytics, TimeProvider timeProvider, ConnectivityManager connectivityManager, TelephonyManager telephonyManager, RTCLog logger, TopologyProvider topologyProvider, ConversationIdProvider cidProvider, CallParams callParams) {
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Intrinsics.checkNotNullParameter(timeProvider, "timeProvider");
        Intrinsics.checkNotNullParameter(connectivityManager, "connectivityManager");
        Intrinsics.checkNotNullParameter(telephonyManager, "telephonyManager");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(topologyProvider, "topologyProvider");
        Intrinsics.checkNotNullParameter(cidProvider, "cidProvider");
        Intrinsics.checkNotNullParameter(callParams, "callParams");
        this.a = analytics;
        this.b = LazyKt.lazy(new d1(this));
        TopologyStatistics topologyStatistics = new TopologyStatistics(topologyProvider);
        this.c = topologyStatistics;
        ConnectionStatistics connectionStatistics = new ConnectionStatistics();
        this.d = connectionStatistics;
        ConversationInfoStatistics conversationInfoStatistics = new ConversationInfoStatistics(cidProvider);
        this.e = conversationInfoStatistics;
        NetworkInfoStatistics networkInfoStatistics = new NetworkInfoStatistics(connectivityManager, logger);
        this.f = networkInfoStatistics;
        this.g = new CallStatConnectLog(analytics, connectivityManager, telephonyManager, logger);
        this.h = new CallParticipantLog(analytics, connectivityManager, telephonyManager);
        this.i = new CallStatLog(analytics, logger, topologyStatistics, connectionStatistics, conversationInfoStatistics, networkInfoStatistics, timeProvider);
        this.j = new HardwareInfoPeriodicRetriever();
        CallEventualStatSenderImpl callEventualStatSenderImpl = new CallEventualStatSenderImpl(analytics.getAnalyticsSender(), timeProvider, topologyStatistics, conversationInfoStatistics, networkInfoStatistics, logger, callParams.getExperiments().isNewCallFinishStatEnabled() || callParams.getExperiments().isNewSignalingErrorsStatEnabled());
        this.k = callEventualStatSenderImpl;
        this.l = new ConnectivityTracker(analytics, logger, new ConnectivityTracker.Config(callParams.getExperiments().isInCallAnalyticsUploadEnabled(), callParams.getExperiments().getCallAnalyticsUploadMaxLoss(), callParams.getExperiments().getCallAnalyticsUploadMinBitrate()));
        this.m = new CallBatteryStatSenderImpl(analytics.getAnalyticsSender(), new CallBatteryRetriever(applicationContext, logger, timeProvider), timeProvider);
        this.n = new ActiveEncodersStats(callEventualStatSenderImpl, timeProvider);
    }

    @Override // ru.ok.android.webrtc.di.CallStatisticsLoggerModule
    public CallEventualStatSender getCallEventualStatSender() {
        return this.k;
    }

    @Override // ru.ok.android.webrtc.di.CallStatisticsLoggerModule
    public CallStatisticsLogger getCallStatisticsLogger() {
        return (CallStatisticsLogger) this.b.getValue();
    }
}
