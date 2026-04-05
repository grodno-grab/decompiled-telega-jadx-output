package ru.ok.android.externcalls.sdk.signaling;

import java.util.concurrent.ExecutorService;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.sdk.stat.ConversationStats;
import ru.ok.android.externcalls.sdk.wt.WTSignaling;
import ru.ok.android.ui.call.WSSignaling;
import ru.ok.android.webrtc.CallParams;
import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.RTCLogConfiguration;
import ru.ok.android.webrtc.signaling.api.EndpointParameters;
import ru.ok.android.webrtc.signaling.api.Signaling;
import ru.ok.android.webrtc.signaling.api.SignalingBuilder;
import ru.ok.android.webrtc.signaling.transport.SignalingTransportAdapter;
import ru.ok.android.webrtc.utils.time.TimeProvider;

/* JADX INFO: compiled from: SignalingTransportBuilder.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class SignalingTransportBuilder {
    private static final Companion Companion = new Companion(null);
    private final CallParams callParams;
    private final ConversationStats conversationStats;
    private final EndpointParameters.Builder endpointParametersBuilder;
    private final ExecutorService executorService;
    private final Function0 isReplaceParametersInEndpointEnabled;
    private final RTCLog log;
    private final RTCLogConfiguration logConfiguration;
    private final Runnable reconnectTimeoutAction;
    private final TimeProvider timeProvider;
    private final String wsEndpointBaseUrl;
    private final String wtEndpointBaseUrl;

    public SignalingTransportBuilder(EndpointParameters.Builder endpointParametersBuilder, String str, String wsEndpointBaseUrl, CallParams callParams, Runnable reconnectTimeoutAction, ExecutorService executorService, ConversationStats conversationStats, Function0 isReplaceParametersInEndpointEnabled, RTCLogConfiguration logConfiguration, RTCLog log, TimeProvider timeProvider) {
        Intrinsics.checkNotNullParameter(endpointParametersBuilder, "endpointParametersBuilder");
        Intrinsics.checkNotNullParameter(wsEndpointBaseUrl, "wsEndpointBaseUrl");
        Intrinsics.checkNotNullParameter(callParams, "callParams");
        Intrinsics.checkNotNullParameter(reconnectTimeoutAction, "reconnectTimeoutAction");
        Intrinsics.checkNotNullParameter(executorService, "executorService");
        Intrinsics.checkNotNullParameter(conversationStats, "conversationStats");
        Intrinsics.checkNotNullParameter(isReplaceParametersInEndpointEnabled, "isReplaceParametersInEndpointEnabled");
        Intrinsics.checkNotNullParameter(logConfiguration, "logConfiguration");
        Intrinsics.checkNotNullParameter(log, "log");
        Intrinsics.checkNotNullParameter(timeProvider, "timeProvider");
        this.endpointParametersBuilder = endpointParametersBuilder;
        this.wtEndpointBaseUrl = str;
        this.wsEndpointBaseUrl = wsEndpointBaseUrl;
        this.callParams = callParams;
        this.reconnectTimeoutAction = reconnectTimeoutAction;
        this.executorService = executorService;
        this.conversationStats = conversationStats;
        this.isReplaceParametersInEndpointEnabled = isReplaceParametersInEndpointEnabled;
        this.logConfiguration = logConfiguration;
        this.log = log;
        this.timeProvider = timeProvider;
    }

    public final Signaling.Transport build(SignalingTransportAdapter.Params params) {
        SignalingBuilder builder;
        String str;
        Intrinsics.checkNotNullParameter(params, "params");
        boolean z = (params.getForceWebSocket() || (str = this.wtEndpointBaseUrl) == null || str.length() == 0) ? false : true;
        this.log.log("SignalingBuilder", "Build signaling transport. wt=" + z + ", prefer_ws=" + params.getForceWebSocket());
        this.endpointParametersBuilder.setEndpointBaseUrl(z ? this.wtEndpointBaseUrl : this.wsEndpointBaseUrl);
        Long peerId = params.getPeerId();
        if (peerId != null) {
            this.endpointParametersBuilder.setPeerid(Long.valueOf(peerId.longValue()));
        }
        String conversationId = params.getConversationId();
        if (conversationId != null) {
            this.endpointParametersBuilder.setConversationId(conversationId);
        }
        if (z) {
            this.endpointParametersBuilder.setCompression(WTSignaling.Companion.getDefaultCompression());
            builder = new WTSignaling.Builder().setWtTrafficLoggingEnabled(false);
        } else {
            this.endpointParametersBuilder.setCompression(null);
            builder = new WSSignaling.Builder();
        }
        return builder.setTimeoutMS(this.callParams.getTimeouts().getSignalingMaxRetryTimeout()).setReconnectTimeoutAction(this.reconnectTimeoutAction).setSignalingStat(this.conversationStats.wsSignalingStat).setExecutor(this.executorService).setLog(this.log).setTimeProvider(this.timeProvider).setLogConfiguration(this.logConfiguration).setServerPingTimeoutMs(this.callParams.getTimeouts().getSignalingPingTimeout()).setFastRecoverEnabled(this.callParams.isFastRecoverEnabled()).setEndpointParameters(this.endpointParametersBuilder.build()).setIsReplaceParametersInEndpointEnabled(((Boolean) this.isReplaceParametersInEndpointEnabled.invoke()).booleanValue()).setIsSummaryStatsEnabled(this.callParams.getExperiments().isSummaryStatsEnabled()).setIsSignalingLogThrottlingEnabled(this.callParams.getExperiments().isSignalingLogThrottlingEnabled()).build();
    }

    /* JADX INFO: compiled from: SignalingTransportBuilder.kt */
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
