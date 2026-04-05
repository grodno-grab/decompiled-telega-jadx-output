package ru.ok.android.externcalls.sdk.wt;

import android.os.Build;
import j$.time.Duration;
import java.nio.ByteBuffer;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.sdk.wt.internal.WebTransportCompressorDecompressor;
import ru.ok.android.externcalls.sdk.wt.internal.WebTransportSocket;
import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.RTCLogConfiguration;
import ru.ok.android.webrtc.signaling.api.EndpointParameters;
import ru.ok.android.webrtc.signaling.api.SignalingBuilder;
import ru.ok.android.webrtc.signaling.api.SignalingStat;
import ru.ok.android.webrtc.signaling.api.TransportType;
import ru.ok.android.webrtc.signaling.transport.SignalingTransport;
import ru.ok.android.webrtc.utils.time.TimeProvider;
import tech.kwik.agent15.env.PlatformMapping;
import tech.kwik.core.log.BaseLogger;
import tech.kwik.flupke.Http3Client;
import tech.kwik.flupke.Http3ClientBuilder;
import tech.kwik.flupke.httpclient.HttpClient;

/* JADX INFO: compiled from: WTSignaling.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class WTSignaling extends SignalingTransport {
    public static final Companion Companion = new Companion(null);
    private final Http3Client client;
    private WebTransportSocket socket;

    public /* synthetic */ WTSignaling(Http3Client http3Client, long j, Runnable runnable, SignalingStat signalingStat, ExecutorService executorService, RTCLog rTCLog, RTCLogConfiguration rTCLogConfiguration, long j2, boolean z, EndpointParameters endpointParameters, boolean z2, TimeProvider timeProvider, boolean z3, boolean z4, DefaultConstructorMarker defaultConstructorMarker) {
        this(http3Client, j, runnable, signalingStat, executorService, rTCLog, rTCLogConfiguration, j2, z, endpointParameters, z2, timeProvider, z3, z4);
    }

    public static final boolean isAvailable() {
        return Companion.isAvailable();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // ru.ok.android.webrtc.signaling.transport.SignalingTransport
    public boolean isFallbackSupported() {
        return true;
    }

    private WTSignaling(Http3Client http3Client, long j, Runnable runnable, SignalingStat signalingStat, ExecutorService executorService, RTCLog rTCLog, RTCLogConfiguration rTCLogConfiguration, long j2, boolean z, EndpointParameters endpointParameters, boolean z2, TimeProvider timeProvider, boolean z3, boolean z4) {
        super(TransportType.WT.INSTANCE, j, runnable, signalingStat, executorService, rTCLog, rTCLogConfiguration, j2, z, endpointParameters, z2, new SignalingStat.SignalingType("webtransport_restart", "webtransport_connected", "webtransport_reconnected", "webtransport_failed_pings", "webtransport_failed_exception", "webtransport_timeout"), timeProvider, z3, z4);
        this.client = http3Client;
        PlatformMapping.usePlatformMapping(PlatformMapping.Platform.Android);
    }

    /* JADX INFO: compiled from: WTSignaling.kt */
    public static final class Builder extends SignalingBuilder {
        private boolean isDataCompressionEnabled = true;
        private boolean isWtTrafficLoggingEnabled;

        public final Builder setWtTrafficLoggingEnabled(boolean z) {
            this.isWtTrafficLoggingEnabled = z;
            return this;
        }

        @Override // ru.ok.android.webrtc.signaling.api.SignalingBuilder
        public WTSignaling build() {
            Objects.requireNonNull(getSignalingStat(), "Signaling statistics is required");
            Objects.requireNonNull(getExecutor(), "executor is required");
            Objects.requireNonNull(getLog(), "log is required");
            Objects.requireNonNull(getTimeProvider(), "time provider is required");
            Objects.requireNonNull(getLogConfiguration(), "log configuration is required");
            Objects.requireNonNull(getEndpointParameters(), "endpoint parameters are required");
            final RTCLog log = getLog();
            Intrinsics.checkNotNull(log);
            BaseLogger baseLogger = new BaseLogger() { // from class: ru.ok.android.externcalls.sdk.wt.WTSignaling$Builder$build$logger$1
                @Override // tech.kwik.core.log.BaseLogger
                protected void log(String str) {
                    RTCLog rTCLog = log;
                    if (str == null) {
                        str = "";
                    }
                    rTCLog.log("WebTransportNetworking", str);
                }

                @Override // tech.kwik.core.log.BaseLogger
                protected void log(String str, Throwable th) {
                    if (th != null) {
                        RTCLog rTCLog = log;
                        if (str == null) {
                            str = "";
                        }
                        rTCLog.logException("WebTransportNetworking", str, th);
                        return;
                    }
                    RTCLog rTCLog2 = log;
                    if (str == null) {
                        str = "";
                    }
                    rTCLog2.log("WebTransportNetworking", str);
                }

                @Override // tech.kwik.core.log.BaseLogger
                protected void logWithHexDump(String str, byte[] bArr, int i) {
                    RTCLog rTCLog = log;
                    if (str == null) {
                        str = "";
                    }
                    rTCLog.log("WebTransportNetworking", str + " (data omitted)");
                }

                @Override // tech.kwik.core.log.BaseLogger
                protected void logWithHexDump(String str, ByteBuffer byteBuffer, int i, int i2) {
                    RTCLog rTCLog = log;
                    if (str == null) {
                        str = "";
                    }
                    rTCLog.log("WebTransportNetworking", str + " (data omitted)");
                }
            };
            if (this.isWtTrafficLoggingEnabled) {
                baseLogger.logRaw(true);
                baseLogger.logDebug(true);
                baseLogger.logFlowControl(true);
            }
            Http3ClientBuilder http3ClientBuilderNewBuilder = Http3Client.newBuilder();
            Intrinsics.checkNotNull(http3ClientBuilderNewBuilder, "null cannot be cast to non-null type tech.kwik.flupke.Http3ClientBuilder");
            HttpClient httpClientBuild = http3ClientBuilderNewBuilder.disableCertificateCheck().logger(baseLogger).maxAdditionalOpenPeerInitiatedUnidirectionalStreams(100).maxAdditionalOpenPeerInitiatedBidirectionalStreams(100).connectTimeout(Duration.ofSeconds(5L)).build();
            Intrinsics.checkNotNull(httpClientBuild, "null cannot be cast to non-null type tech.kwik.flupke.Http3Client");
            long timeoutMS = getTimeoutMS();
            Runnable reconnectTimeoutAction = getReconnectTimeoutAction();
            SignalingStat signalingStat = getSignalingStat();
            Intrinsics.checkNotNull(signalingStat);
            ExecutorService executor = getExecutor();
            Intrinsics.checkNotNull(executor);
            RTCLogConfiguration logConfiguration = getLogConfiguration();
            Intrinsics.checkNotNull(logConfiguration);
            long serverPingTimeoutMs = getServerPingTimeoutMs();
            boolean zIsFastRecoverEnabled = isFastRecoverEnabled();
            EndpointParameters endpointParameters = getEndpointParameters();
            Intrinsics.checkNotNull(endpointParameters);
            boolean zIsReplaceParametersInEndpointEnabled = isReplaceParametersInEndpointEnabled();
            TimeProvider timeProvider = getTimeProvider();
            Intrinsics.checkNotNull(timeProvider);
            WTSignaling wTSignaling = new WTSignaling((Http3Client) httpClientBuild, timeoutMS, reconnectTimeoutAction, signalingStat, executor, log, logConfiguration, serverPingTimeoutMs, zIsFastRecoverEnabled, endpointParameters, zIsReplaceParametersInEndpointEnabled, timeProvider, isSummaryStatsEnabled(), isSignalingLogThrottlingEnabled(), null);
            wTSignaling.init();
            return wTSignaling;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // ru.ok.android.webrtc.signaling.transport.SignalingTransport
    public boolean safelyCloseSocketWithCodeAndReason(int i, String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        WebTransportSocket webTransportSocket = this.socket;
        this.socket = null;
        if (webTransportSocket == null) {
            return false;
        }
        webTransportSocket.close(i, reason);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // ru.ok.android.webrtc.signaling.transport.SignalingTransport
    public void safelyCreateNewSocket(String endpoint, final SignalingTransport.SocketListener listener) {
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.socket = new WebTransportSocket(endpoint, getLog(), this.client, new WebTransportCompressorDecompressor(getLog()), new WebTransportSocket.Listener() { // from class: ru.ok.android.externcalls.sdk.wt.WTSignaling.safelyCreateNewSocket.1
            @Override // ru.ok.android.externcalls.sdk.wt.internal.WebTransportSocket.Listener
            public void onOpen() {
                listener.onOpen();
            }

            @Override // ru.ok.android.externcalls.sdk.wt.internal.WebTransportSocket.Listener
            public void onClosed(int i, String reason) {
                Intrinsics.checkNotNullParameter(reason, "reason");
                listener.onClosed(i, reason);
            }

            @Override // ru.ok.android.externcalls.sdk.wt.internal.WebTransportSocket.Listener
            public void onMessage(String text) {
                Intrinsics.checkNotNullParameter(text, "text");
                listener.onMessage(text);
            }

            @Override // ru.ok.android.externcalls.sdk.wt.internal.WebTransportSocket.Listener
            public void onFailure(Throwable reason) {
                Intrinsics.checkNotNullParameter(reason, "reason");
                listener.onFailure(reason);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // ru.ok.android.webrtc.signaling.transport.SignalingTransport
    public void safelyDoIfSocketExists(Function1 action) {
        Intrinsics.checkNotNullParameter(action, "action");
        WebTransportSocket webTransportSocket = this.socket;
        if (webTransportSocket != null) {
            action.invoke(webTransportSocket.getEndpoint$wtsignaling_release());
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // ru.ok.android.webrtc.signaling.transport.SignalingTransport
    public void safelyResetSocketReference() {
        this.socket = null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // ru.ok.android.webrtc.signaling.transport.SignalingTransport
    public boolean safelySendSocketMessage(String cmd) {
        Intrinsics.checkNotNullParameter(cmd, "cmd");
        WebTransportSocket webTransportSocket = this.socket;
        if (webTransportSocket == null) {
            return false;
        }
        webTransportSocket.send(cmd);
        return true;
    }

    /* JADX INFO: compiled from: WTSignaling.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final boolean isAvailable() {
            return Build.VERSION.SDK_INT >= 26;
        }

        public final String getDefaultCompression() {
            return "deflate-raw";
        }
    }
}
