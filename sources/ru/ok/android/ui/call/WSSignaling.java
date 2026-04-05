package ru.ok.android.ui.call;

import java.util.Objects;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.WebSocket;
import okhttp3.WebSocketListener;
import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.RTCLogConfiguration;
import ru.ok.android.webrtc.signaling.api.EndpointParameters;
import ru.ok.android.webrtc.signaling.api.SignalingBuilder;
import ru.ok.android.webrtc.signaling.api.SignalingStat;
import ru.ok.android.webrtc.signaling.api.TransportType;
import ru.ok.android.webrtc.signaling.transport.SignalingTransport;
import ru.ok.android.webrtc.utils.time.TimeProvider;

/* JADX INFO: compiled from: WSSignaling.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class WSSignaling extends SignalingTransport {
    private final OkHttpClient http;
    private WebSocket socket;

    public /* synthetic */ WSSignaling(long j, Runnable runnable, SignalingStat signalingStat, ExecutorService executorService, RTCLog rTCLog, RTCLogConfiguration rTCLogConfiguration, long j2, boolean z, EndpointParameters endpointParameters, boolean z2, TimeProvider timeProvider, boolean z3, boolean z4, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, runnable, signalingStat, executorService, rTCLog, rTCLogConfiguration, j2, z, endpointParameters, z2, timeProvider, z3, z4);
    }

    private WSSignaling(long j, Runnable runnable, SignalingStat signalingStat, ExecutorService executorService, RTCLog rTCLog, RTCLogConfiguration rTCLogConfiguration, long j2, boolean z, EndpointParameters endpointParameters, boolean z2, TimeProvider timeProvider, boolean z3, boolean z4) {
        super(TransportType.WS.INSTANCE, j, runnable, signalingStat, executorService, rTCLog, rTCLogConfiguration, j2, z, endpointParameters, z2, new SignalingStat.SignalingType("websocket_restart", "websocket_connected", "websocket_reconnected", "websocket_failed_pings", "websocket_failed_exception", "websocket_timeout"), timeProvider, z3, z4);
        this.http = new OkHttpClient();
    }

    /* JADX INFO: compiled from: WSSignaling.kt */
    public static final class Builder extends SignalingBuilder {
        @Override // ru.ok.android.webrtc.signaling.api.SignalingBuilder
        public WSSignaling build() {
            Objects.requireNonNull(getSignalingStat(), "Signaling statistics is required");
            Objects.requireNonNull(getExecutor(), "executor is required");
            Objects.requireNonNull(getLog(), "log is required");
            Objects.requireNonNull(getTimeProvider(), "time provider is required");
            Objects.requireNonNull(getLogConfiguration(), "log configuration is required");
            Objects.requireNonNull(getEndpointParameters(), "endpoing parameters are required");
            long timeoutMS = getTimeoutMS();
            Runnable reconnectTimeoutAction = getReconnectTimeoutAction();
            SignalingStat signalingStat = getSignalingStat();
            Intrinsics.checkNotNull(signalingStat);
            ExecutorService executor = getExecutor();
            Intrinsics.checkNotNull(executor);
            RTCLog log = getLog();
            Intrinsics.checkNotNull(log);
            RTCLogConfiguration logConfiguration = getLogConfiguration();
            Intrinsics.checkNotNull(logConfiguration);
            long serverPingTimeoutMs = getServerPingTimeoutMs();
            boolean zIsFastRecoverEnabled = isFastRecoverEnabled();
            EndpointParameters endpointParameters = getEndpointParameters();
            Intrinsics.checkNotNull(endpointParameters);
            boolean zIsReplaceParametersInEndpointEnabled = isReplaceParametersInEndpointEnabled();
            TimeProvider timeProvider = getTimeProvider();
            Intrinsics.checkNotNull(timeProvider);
            WSSignaling wSSignaling = new WSSignaling(timeoutMS, reconnectTimeoutAction, signalingStat, executor, log, logConfiguration, serverPingTimeoutMs, zIsFastRecoverEnabled, endpointParameters, zIsReplaceParametersInEndpointEnabled, timeProvider, isSummaryStatsEnabled(), isSignalingLogThrottlingEnabled(), null);
            wSSignaling.init();
            return wSSignaling;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // ru.ok.android.webrtc.signaling.transport.SignalingTransport
    public void safelyCreateNewSocket(String endpoint, final SignalingTransport.SocketListener listener) {
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.socket = this.http.newWebSocket(new Request.Builder().url(endpoint).build(), new WebSocketListener() { // from class: ru.ok.android.ui.call.WSSignaling.safelyCreateNewSocket.1
            @Override // okhttp3.WebSocketListener
            public void onOpen(WebSocket webSocket, Response response) {
                Intrinsics.checkNotNullParameter(webSocket, "webSocket");
                Intrinsics.checkNotNullParameter(response, "response");
                listener.onOpen();
            }

            @Override // okhttp3.WebSocketListener
            public void onMessage(WebSocket webSocket, String text) {
                Intrinsics.checkNotNullParameter(webSocket, "webSocket");
                Intrinsics.checkNotNullParameter(text, "text");
                listener.onMessage(text);
            }

            @Override // okhttp3.WebSocketListener
            public void onClosed(WebSocket webSocket, int i, String reason) {
                Intrinsics.checkNotNullParameter(webSocket, "webSocket");
                Intrinsics.checkNotNullParameter(reason, "reason");
                listener.onClosed(i, reason);
            }

            @Override // okhttp3.WebSocketListener
            public void onFailure(WebSocket webSocket, Throwable t, Response response) {
                Intrinsics.checkNotNullParameter(webSocket, "webSocket");
                Intrinsics.checkNotNullParameter(t, "t");
                listener.onFailure(t);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // ru.ok.android.webrtc.signaling.transport.SignalingTransport
    public boolean safelySendSocketMessage(String cmd) {
        Intrinsics.checkNotNullParameter(cmd, "cmd");
        WebSocket webSocket = this.socket;
        if (webSocket == null) {
            return false;
        }
        webSocket.send(cmd);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // ru.ok.android.webrtc.signaling.transport.SignalingTransport
    public void safelyResetSocketReference() {
        this.socket = null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // ru.ok.android.webrtc.signaling.transport.SignalingTransport
    public void safelyDoIfSocketExists(Function1 action) {
        Intrinsics.checkNotNullParameter(action, "action");
        WebSocket webSocket = this.socket;
        if (webSocket != null) {
            String string = webSocket.request().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            action.invoke(string);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // ru.ok.android.webrtc.signaling.transport.SignalingTransport
    public boolean safelyCloseSocketWithCodeAndReason(int i, String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        WebSocket webSocket = this.socket;
        this.socket = null;
        if (webSocket == null) {
            return false;
        }
        webSocket.close(i, reason);
        return true;
    }
}
