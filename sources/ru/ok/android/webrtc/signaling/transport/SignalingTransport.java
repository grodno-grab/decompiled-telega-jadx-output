package ru.ok.android.webrtc.signaling.transport;

import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okcalls.g3;
import okcalls.h3;
import okcalls.i3;
import org.json.JSONException;
import org.json.JSONObject;
import ru.dahl.messenger.utils.Tracker;
import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.RTCLogConfiguration;
import ru.ok.android.webrtc.signaling.api.EndpointParameters;
import ru.ok.android.webrtc.signaling.api.Signaling;
import ru.ok.android.webrtc.signaling.api.SignalingStat;
import ru.ok.android.webrtc.signaling.api.TransportType;
import ru.ok.android.webrtc.signaling.transport.SignalingTransportAdapter;
import ru.ok.android.webrtc.signaling.transport.log.SignalingLogger;
import ru.ok.android.webrtc.utils.time.TimeProvider;

/* JADX INFO: loaded from: classes5.dex */
public abstract class SignalingTransport implements Signaling.Transport, SignalingTransportAdapter.FallbackAwareSignalingTransport {
    public static final Companion Companion = new Companion(null);
    public final TransportType a;
    public long b;
    public final Runnable c;
    public final SignalingStat d;
    public final ExecutorService e;
    public final RTCLog f;
    public long g;
    public final boolean h;
    public final EndpointParameters i;
    public final boolean j;
    public final SignalingStat.SignalingType k;
    public final TimeProvider l;
    public final boolean m;
    public final Handler n;
    public final Object o;
    public boolean p;
    public volatile String q;
    public volatile long r;
    public volatile long s;
    public Signaling.Transport.Listener t;
    public volatile h3 u;
    public final SignalingLogger v;
    public final Object w;
    public volatile SignalingTransportAdapter.FallbackAwareSignalingTransport.Listener x;

    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        public static String a(Uri.Builder builder, EndpointParameters endpointParameters) {
            Uri.Builder builderAppendQueryParameter = builder.appendQueryParameter("version", String.valueOf(endpointParameters.getProtocolVersion())).appendQueryParameter("capabilities", endpointParameters.getCapabilities()).appendQueryParameter("device", Build.MANUFACTURER + "/" + Build.MODEL).appendQueryParameter("platform", "ANDROID").appendQueryParameter("clientType", endpointParameters.getClientType()).appendQueryParameter("appVersion", endpointParameters.getAppVersion()).appendQueryParameter("osVersion", String.valueOf(Build.VERSION.SDK_INT)).appendQueryParameter("ispAsOrg", endpointParameters.getIspAsOrg()).appendQueryParameter("locCc", endpointParameters.getLocCc()).appendQueryParameter("locReg", endpointParameters.getLocReg());
            Integer ispAsNo = endpointParameters.getIspAsNo();
            if (ispAsNo != null) {
                builderAppendQueryParameter.appendQueryParameter("ispAsNo", String.valueOf(ispAsNo.intValue()));
            }
            String startUrlType = endpointParameters.getStartUrlType();
            if (startUrlType != null) {
                builderAppendQueryParameter.appendQueryParameter("tgt", startUrlType);
            }
            String compression = endpointParameters.getCompression();
            if (compression != null) {
                builderAppendQueryParameter.appendQueryParameter("compression", compression);
            }
            String string = builderAppendQueryParameter.build().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }

        public static final String access$copyEndpointWithRecoverTs(Companion companion, String str, long j) {
            if (j > 0) {
                return companion.replaceOrAppendQueryParam(str, "recoverTs", String.valueOf(j));
            }
            companion.getClass();
            return str;
        }

        public static final String access$copyEndpointWithTgt(Companion companion, String str, String str2) {
            return companion.replaceOrAppendQueryParam(str, "tgt", str2);
        }

        public static final String access$copyEndpointWithToken(Companion companion, String str, String str2) {
            return companion.replaceOrAppendQueryParam(str, "token", str2);
        }

        public final String createEndpointUrl(EndpointParameters parameters) {
            Intrinsics.checkNotNullParameter(parameters, "parameters");
            Uri.Builder builderBuildUpon = Uri.parse(parameters.getEndpointBaseUrl()).buildUpon();
            String userId = parameters.getUserId();
            if (userId != null) {
                builderBuildUpon.appendQueryParameter("userId", userId);
            }
            builderBuildUpon.appendQueryParameter("token", parameters.getToken()).appendQueryParameter("conversationId", parameters.getConversationId());
            if (parameters.getProtocolVersion() >= 6) {
                builderBuildUpon.appendQueryParameter("deviceIdx", String.valueOf(parameters.getDeviceIndex()));
            }
            Long peerId = parameters.getPeerId();
            if (peerId != null) {
                builderBuildUpon.appendQueryParameter("peerId", String.valueOf(peerId.longValue()));
            }
            Locale locale = parameters.getLocale();
            if (locale != null) {
                builderBuildUpon.appendQueryParameter(CommonUrlParts.LOCALE, locale.getLanguage());
            }
            Intrinsics.checkNotNull(builderBuildUpon);
            return a(builderBuildUpon, parameters);
        }

        public final String replaceOrAppendQueryParam(String endpoint, String paramName, String paramValue) {
            Uri.Builder builderBuildUpon;
            Intrinsics.checkNotNullParameter(endpoint, "endpoint");
            Intrinsics.checkNotNullParameter(paramName, "paramName");
            Intrinsics.checkNotNullParameter(paramValue, "paramValue");
            Uri uri = Uri.parse(endpoint);
            Set<String> queryParameterNames = uri.getQueryParameterNames();
            if (queryParameterNames.contains(paramName)) {
                builderBuildUpon = uri.buildUpon().clearQuery();
                Intrinsics.checkNotNullExpressionValue(builderBuildUpon, "clearQuery(...)");
                for (String str : queryParameterNames) {
                    if (Intrinsics.areEqual(paramName, str)) {
                        builderBuildUpon.appendQueryParameter(str, paramValue);
                    } else {
                        builderBuildUpon.appendQueryParameter(str, uri.getQueryParameter(str));
                    }
                }
            } else {
                builderBuildUpon = uri.buildUpon();
                Intrinsics.checkNotNullExpressionValue(builderBuildUpon, "buildUpon(...)");
                builderBuildUpon.appendQueryParameter(paramName, paramValue);
            }
            String string = builderBuildUpon.build().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
    }

    public interface SocketListener {
        void onClosed(int i, String str);

        void onFailure(Throwable th);

        void onMessage(String str);

        void onOpen();
    }

    public SignalingTransport(TransportType type, long j, Runnable runnable, SignalingStat signalingStat, ExecutorService executor, RTCLog log, RTCLogConfiguration logConfiguration, long j2, boolean z, EndpointParameters endpointParameters, boolean z2, SignalingStat.SignalingType statType, TimeProvider timeProvider, boolean z3, boolean z4) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(signalingStat, "signalingStat");
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(log, "log");
        Intrinsics.checkNotNullParameter(logConfiguration, "logConfiguration");
        Intrinsics.checkNotNullParameter(endpointParameters, "endpointParameters");
        Intrinsics.checkNotNullParameter(statType, "statType");
        Intrinsics.checkNotNullParameter(timeProvider, "timeProvider");
        this.a = type;
        this.b = j;
        this.c = runnable;
        this.d = signalingStat;
        this.e = executor;
        this.f = log;
        this.g = j2;
        this.h = z;
        this.i = endpointParameters;
        this.j = z2;
        this.k = statType;
        this.l = timeProvider;
        this.m = z3;
        this.o = new Object();
        this.r = timeProvider.getMsSinceBoot();
        this.u = new h3(null, null);
        this.v = new SignalingLogger(log, logConfiguration, timeProvider, type.getKey(), z4);
        this.w = new Object();
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper == null) {
            throw new IllegalStateException("Looper thread is required to create signaling transport");
        }
        this.q = z2 ? EndpointParametersUtilsKt.createEndpointUrlWithReplaceParameters(endpointParameters) : Companion.createEndpointUrl(endpointParameters);
        this.n = new Handler(looperMyLooper, new Handler.Callback() { // from class: ru.ok.android.webrtc.signaling.transport.SignalingTransport$$ExternalSyntheticLambda1
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                return SignalingTransport.a(this.f$0, message);
            }
        });
    }

    public static final boolean a(SignalingTransport this$0, Message msg) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(msg, "msg");
        this$0.a(msg);
        return true;
    }

    public static final void access$handleSocketFailure(SignalingTransport signalingTransport, boolean z, Throwable th) {
        signalingTransport.v.logException("handleWebSocketFailure", th);
        signalingTransport.d.onFailedByException(signalingTransport.k, th);
        signalingTransport.a(z);
    }

    public static final void access$handleSocketMessage(SignalingTransport signalingTransport, String str) {
        String strOptString;
        signalingTransport.v.logSignalingMessage(str);
        if (!signalingTransport.m) {
            signalingTransport.d.onMessageReceived(signalingTransport.k, null, true);
        } else if (Intrinsics.areEqual(str, "ping")) {
            signalingTransport.d.onMessageReceived(signalingTransport.k, str, true);
        } else {
            signalingTransport.d.onMessageReceived(signalingTransport.k, a(str, "response"), false);
        }
        if (signalingTransport.g > 0) {
            signalingTransport.n.removeMessages(2);
            synchronized (signalingTransport.w) {
                signalingTransport.safelyDoIfSocketExists(new i3(signalingTransport));
                Unit unit = Unit.INSTANCE;
            }
        }
        if (Intrinsics.areEqual(str, "ping")) {
            synchronized (signalingTransport.w) {
                try {
                    if (signalingTransport.safelySendSocketMessage("pong")) {
                        signalingTransport.v.logSignalingCommand("pong");
                        if (signalingTransport.m) {
                            signalingTransport.d.onCommandSent(signalingTransport.k, "pong", true);
                        }
                        signalingTransport.r = signalingTransport.l.getMsSinceBoot();
                    }
                    Unit unit2 = Unit.INSTANCE;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString2 = jSONObject.optString(Tracker.InviteAnalyticsConstants.PARAM_TYPE, null);
            String strOptString3 = jSONObject.optString("error", null);
            if (Intrinsics.areEqual("error", strOptString2) && Intrinsics.areEqual("conversation-ended", strOptString3)) {
                signalingTransport.dispose();
            }
            long jOptLong = jSONObject.optLong("stamp", 0L);
            if (jOptLong > 0) {
                synchronized (signalingTransport.w) {
                    signalingTransport.s = Math.max(jOptLong, signalingTransport.s);
                    Unit unit3 = Unit.INSTANCE;
                }
            }
            Signaling.Transport.Listener listener = signalingTransport.t;
            if (listener != null) {
                listener.onMessage(jSONObject);
            }
            String strOptString4 = jSONObject.optString("notification", null);
            if (Intrinsics.areEqual("notification", strOptString2) && Intrinsics.areEqual("connection", strOptString4)) {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("peerId");
                Long longOrNull = (jSONObjectOptJSONObject == null || (strOptString = jSONObjectOptJSONObject.optString("id", null)) == null) ? null : StringsKt.toLongOrNull(strOptString);
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("conversation");
                String strOptString5 = jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optString("id", null) : null;
                if (strOptString5 == null || longOrNull == null) {
                    return;
                }
                synchronized (signalingTransport.w) {
                    try {
                        signalingTransport.u = new h3(longOrNull, strOptString5);
                        EndpointParameters endpointParameters = signalingTransport.i;
                        EndpointParameters endpointParametersCopy = endpointParameters.copy((131006 & 1) != 0 ? endpointParameters.a : strOptString5, (131006 & 2) != 0 ? endpointParameters.b : null, (131006 & 4) != 0 ? endpointParameters.c : null, (131006 & 8) != 0 ? endpointParameters.d : 0, (131006 & 16) != 0 ? endpointParameters.e : null, (131006 & 32) != 0 ? endpointParameters.f : null, (131006 & 64) != 0 ? endpointParameters.g : longOrNull, (131006 & 128) != 0 ? endpointParameters.h : null, (131006 & 256) != 0 ? endpointParameters.i : null, (131006 & 512) != 0 ? endpointParameters.j : 0, (131006 & 1024) != 0 ? endpointParameters.k : null, (131006 & 2048) != 0 ? endpointParameters.l : null, (131006 & 4096) != 0 ? endpointParameters.m : null, (131006 & 8192) != 0 ? endpointParameters.n : null, (131006 & 16384) != 0 ? endpointParameters.o : null, (131006 & 32768) != 0 ? endpointParameters.p : null, (131006 & 65536) != 0 ? endpointParameters.q : null);
                        signalingTransport.q = signalingTransport.j ? EndpointParametersUtilsKt.createEndpointUrlWithReplaceParameters(endpointParametersCopy) : Companion.createEndpointUrl(endpointParametersCopy);
                        Unit unit4 = Unit.INSTANCE;
                    } finally {
                    }
                }
            }
        } catch (JSONException e) {
            signalingTransport.v.reportException("ws.signaling.json", e);
        } catch (Throwable th2) {
            signalingTransport.v.reportException("ws.signaling.unexpected_throwable", th2);
        }
    }

    public static final void access$handleSocketOpen(SignalingTransport signalingTransport) {
        signalingTransport.v.log("handleWebSocketOpen");
        signalingTransport.d.onConnected(signalingTransport.k);
        Signaling.Transport.Listener listener = signalingTransport.t;
        if (listener != null) {
            listener.onConnected();
        }
    }

    public static final void b(SignalingTransport this$0, String str) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        synchronized (this$0.w) {
            try {
                if (this$0.safelySendSocketMessage(str)) {
                    this$0.v.logSignalingCommand(str);
                    if (this$0.m) {
                        this$0.d.onCommandSent(this$0.k, a(str, "command"), false);
                    }
                } else {
                    this$0.v.log("Socket is absent, waiting?");
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // ru.ok.android.webrtc.signaling.api.Signaling.Transport
    public void dispose() {
        this.v.log("transport.dispose");
        synchronized (this.o) {
            if (this.p) {
                return;
            }
            this.p = true;
            this.n.removeCallbacksAndMessages(null);
            this.e.execute(new g3(this));
            Unit unit = Unit.INSTANCE;
        }
    }

    public final RTCLog getLog() {
        return this.f;
    }

    public final SignalingLogger getSignalingLogger() {
        return this.v;
    }

    public final Object getSocketLock() {
        return this.w;
    }

    public final void init() {
        a("init", true);
    }

    public boolean isFallbackSupported() {
        return false;
    }

    @Override // ru.ok.android.webrtc.signaling.api.Signaling.Transport
    public void registerListener(Signaling.Transport.Listener listener) {
        this.t = listener;
    }

    @Override // ru.ok.android.webrtc.signaling.api.Signaling.Transport
    public void restart(final String str) {
        if (str == null) {
            return;
        }
        this.d.onRestart(this.k);
        this.e.execute(new Runnable() { // from class: ru.ok.android.webrtc.signaling.transport.SignalingTransport$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                SignalingTransport.a(this.f$0, str);
            }
        });
    }

    public abstract boolean safelyCloseSocketWithCodeAndReason(int i, String str);

    public abstract void safelyCreateNewSocket(String str, SocketListener socketListener);

    public abstract void safelyDoIfSocketExists(Function1 function1);

    public abstract void safelyResetSocketReference();

    public abstract boolean safelySendSocketMessage(String str);

    @Override // ru.ok.android.webrtc.signaling.api.Signaling.Transport
    public void send(final String str) {
        if (str == null) {
            return;
        }
        this.e.execute(new Runnable() { // from class: ru.ok.android.webrtc.signaling.transport.SignalingTransport$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                SignalingTransport.b(this.f$0, str);
            }
        });
    }

    @Override // ru.ok.android.webrtc.signaling.transport.SignalingTransportAdapter.FallbackAwareSignalingTransport
    public void setListener(SignalingTransportAdapter.FallbackAwareSignalingTransport.Listener listener) {
        this.x = listener;
    }

    @Override // ru.ok.android.webrtc.signaling.api.Signaling.Transport
    public TransportType type() {
        return this.a;
    }

    @Override // ru.ok.android.webrtc.signaling.api.Signaling.Transport
    public void updateActivityTimeout(long j) {
        this.b = Math.max(Math.max(j / ((long) 2), j - ((long) 60000)), 30000L);
        if (this.g > 0) {
            this.g = Math.max(Math.min(j / ((long) 4), 61000L), 11000L);
        }
        this.v.log("updateTimeoutMS timeoutMS=" + this.b + " serverPingTimeoutMs=" + this.g);
    }

    public static final void a(SignalingTransport this$0, String str) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        String str2 = this$0.q;
        Companion companion = Companion;
        String strAccess$copyEndpointWithTgt = Companion.access$copyEndpointWithTgt(companion, Companion.access$copyEndpointWithToken(companion, str2, str), "retry");
        if (this$0.h) {
            strAccess$copyEndpointWithTgt = Companion.access$copyEndpointWithRecoverTs(companion, strAccess$copyEndpointWithTgt, this$0.s);
        }
        this$0.v.log("transport.restart");
        synchronized (this$0.w) {
            this$0.q = strAccess$copyEndpointWithTgt;
            Unit unit = Unit.INSTANCE;
        }
        synchronized (this$0.o) {
            this$0.p = false;
            this$0.a("restart", false);
        }
    }

    public final void b() {
        this.v.log("reconnect requested");
        this.e.execute(new Runnable() { // from class: ru.ok.android.webrtc.signaling.transport.SignalingTransport$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                SignalingTransport.a(this.f$0);
            }
        });
    }

    public final boolean b(boolean z) {
        if (!z) {
            this.v.log("not an initial connection, avoid fallback in this case");
            return false;
        }
        if (!isFallbackSupported()) {
            this.v.log("fallback is not supported for this kind of transport");
            return false;
        }
        SignalingTransportAdapter.FallbackAwareSignalingTransport.Listener listener = this.x;
        if (listener == null) {
            this.v.log("no fallback request listener provided, will not request fallback");
            return false;
        }
        this.n.removeMessages(3);
        Handler handler = this.n;
        h3 h3Var = this.u;
        handler.sendMessage(handler.obtainMessage(3, new b(listener, new h3(h3Var.a, h3Var.b))));
        this.v.log("fallback to another instance request submitted");
        return true;
    }

    public static final void a(SignalingTransport this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        String strAccess$copyEndpointWithRecoverTs = this$0.q;
        if (this$0.h) {
            strAccess$copyEndpointWithRecoverTs = Companion.access$copyEndpointWithRecoverTs(Companion, strAccess$copyEndpointWithRecoverTs, this$0.s);
        }
        this$0.v.log("transport.reconnect");
        synchronized (this$0.w) {
            this$0.q = strAccess$copyEndpointWithRecoverTs;
            Unit unit = Unit.INSTANCE;
        }
        synchronized (this$0.o) {
            this$0.p = false;
            this$0.a("reconnect", false);
        }
    }

    public final void a(String str, boolean z) {
        this.v.log("connect, " + str);
        if (this.g > 0) {
            this.n.removeMessages(2);
        }
        synchronized (this.o) {
            if (this.p) {
                this.v.log("cant connect because released");
                return;
            }
            long msSinceBoot = this.l.getMsSinceBoot();
            long j = this.r;
            if (j != 0 && msSinceBoot - j > this.b) {
                this.d.onTimeout(this.k);
                this.v.log("not connecting, lastPongTime = " + j + " time = " + msSinceBoot);
                Runnable runnable = this.c;
                if (runnable != null) {
                    runnable.run();
                }
                dispose();
            } else {
                this.d.onConnect(this.k);
                this.e.execute(new a(this, z));
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    public final void a(Message message) {
        int i = message.what;
        if (i == 1) {
            b();
            return;
        }
        if (i == 2) {
            a();
            return;
        }
        if (i == 3) {
            Object obj = message.obj;
            b bVar = obj instanceof b ? (b) obj : null;
            if (bVar == null) {
                return;
            }
            SignalingTransportAdapter.FallbackAwareSignalingTransport.Listener listener = bVar.a;
            h3 h3Var = bVar.b;
            listener.onFallbackNeeded(this, new SignalingTransportAdapter.Params(true, h3Var.b, h3Var.a));
            return;
        }
        throw new RuntimeException("unhandled message " + message.what);
    }

    public final void a() {
        boolean zSafelyCloseSocketWithCodeAndReason;
        this.v.log("handleServerPingTimeout, timeout=" + this.g);
        synchronized (this.w) {
            zSafelyCloseSocketWithCodeAndReason = safelyCloseSocketWithCodeAndReason(4000, "dispose");
            Unit unit = Unit.INSTANCE;
        }
        if (zSafelyCloseSocketWithCodeAndReason) {
            this.d.onFailedByPings(this.k);
        }
        a(false);
    }

    public final void a(boolean z) {
        this.v.log("handleDisconnected");
        if (this.g > 0) {
            this.n.removeMessages(2);
        }
        synchronized (this.w) {
            safelyResetSocketReference();
            Unit unit = Unit.INSTANCE;
        }
        synchronized (this.o) {
            if (!this.p && !b(z)) {
                this.v.log("submit request to reconnect in 2000 ms");
                this.n.removeMessages(1);
                this.n.sendEmptyMessageDelayed(1, 2000L);
            }
        }
        Signaling.Transport.Listener listener = this.t;
        if (listener != null) {
            listener.onDisconnected();
        }
    }

    public static String a(String str, String str2) {
        Object objM829constructorimpl;
        String strOptString;
        try {
            Result.Companion companion = Result.Companion;
            objM829constructorimpl = Result.m829constructorimpl(new JSONObject(str));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            objM829constructorimpl = Result.m829constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m833isFailureimpl(objM829constructorimpl)) {
            objM829constructorimpl = null;
        }
        JSONObject jSONObject = (JSONObject) objM829constructorimpl;
        if (jSONObject == null || (strOptString = jSONObject.optString(str2)) == null || strOptString.length() <= 0) {
            return null;
        }
        return strOptString;
    }

    public final void a(String str) {
        this.v.log("handleWebSocketClosed, reason=" + str);
        this.d.onDisconnectedSuccessfully(this.k);
        a(false);
    }
}
