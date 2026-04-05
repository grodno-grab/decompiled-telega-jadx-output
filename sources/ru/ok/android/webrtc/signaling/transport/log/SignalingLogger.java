package ru.ok.android.webrtc.signaling.transport.log;

import android.os.Handler;
import android.os.Looper;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.RTCLogConfiguration;
import ru.ok.android.webrtc.log.SignalingSensitiveFilter;
import ru.ok.android.webrtc.signaling.transport.log.LogThrottler;
import ru.ok.android.webrtc.utils.time.TimeProvider;

/* JADX INFO: loaded from: classes5.dex */
public final class SignalingLogger {
    public final RTCLog a;
    public final RTCLogConfiguration b;
    public final boolean c;
    public final String d;
    public final LogThrottler e;
    public final LogThrottler f;

    public SignalingLogger(RTCLog log, RTCLogConfiguration logConfiguration, TimeProvider timeProvider, String type, boolean z) {
        Intrinsics.checkNotNullParameter(log, "log");
        Intrinsics.checkNotNullParameter(logConfiguration, "logConfiguration");
        Intrinsics.checkNotNullParameter(timeProvider, "timeProvider");
        Intrinsics.checkNotNullParameter(type, "type");
        this.a = log;
        this.b = logConfiguration;
        this.c = z;
        String str = "OK" + type + "Signaling";
        this.d = str;
        if (!z || !logConfiguration.shouldThrottleSignalingLogs()) {
            this.e = null;
            this.f = null;
            return;
        }
        Looper looperMyLooper = Looper.myLooper();
        Handler handler = looperMyLooper != null ? new Handler(looperMyLooper) : null;
        if (handler == null) {
            log.log(str, "Thread has no Looper, Handler won't be created for log throttlers");
        }
        this.e = new LogThrottler(handler, timeProvider, new a(this));
        this.f = new LogThrottler(handler, timeProvider, new b(this));
    }

    public static String a(LogThrottler.ThrottleInfo throttleInfo) {
        return "(" + throttleInfo.getCount() + " times over " + throttleInfo.getTotalIntervalMs() + "ms; intervals from " + throttleInfo.getIntervalMinMs() + "ms to " + throttleInfo.getIntervalMaxMs() + "ms)";
    }

    public final void b(String str, LogThrottler.ThrottleInfo throttleInfo) {
        String strA;
        RTCLog rTCLog = this.a;
        String str2 = this.d;
        if (throttleInfo == null || (strA = a(throttleInfo)) == null) {
            strA = "";
        }
        rTCLog.log(str2, " <- " + str + " " + strA);
    }

    public final void log(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.a.log(this.d, message);
    }

    public final void logConnect(String endpoint) {
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        if (this.b.shouldHideSensitiveInformation()) {
            endpoint = SignalingSensitiveFilter.filterEndpoint(endpoint);
            Intrinsics.checkNotNull(endpoint);
        }
        this.a.log(this.d, "Connect to " + endpoint);
    }

    public final void logException(String message, Throwable throwable) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        this.a.logException(this.d, message, throwable);
    }

    public final void logSignalingCommand(String command) {
        Intrinsics.checkNotNullParameter(command, "command");
        if (!this.c) {
            if (!this.b.shouldThrottleSignalingLogs()) {
                a(command);
                return;
            }
            String strFilterJson = SignalingSensitiveFilter.filterJson(command);
            Intrinsics.checkNotNull(strFilterJson);
            a(strFilterJson);
            return;
        }
        LogThrottler logThrottler = this.f;
        c cVar = new c(this);
        if (logThrottler != null && (Intrinsics.areEqual(command, "ping") || Intrinsics.areEqual(command, "pong"))) {
            logThrottler.onEvent();
        } else {
            if (!this.b.shouldHideSensitiveInformation()) {
                cVar.invoke(command);
                return;
            }
            String strFilterJson2 = SignalingSensitiveFilter.filterJson(command);
            Intrinsics.checkNotNull(strFilterJson2);
            cVar.invoke(strFilterJson2);
        }
    }

    public final void logSignalingMessage(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (!this.c) {
            if (!this.b.shouldThrottleSignalingLogs()) {
                b(message);
                return;
            }
            String strFilterJson = SignalingSensitiveFilter.filterJson(message);
            Intrinsics.checkNotNull(strFilterJson);
            b(strFilterJson);
            return;
        }
        LogThrottler logThrottler = this.e;
        d dVar = new d(this);
        if (logThrottler != null && (Intrinsics.areEqual(message, "ping") || Intrinsics.areEqual(message, "pong"))) {
            logThrottler.onEvent();
        } else {
            if (!this.b.shouldHideSensitiveInformation()) {
                dVar.invoke(message);
                return;
            }
            String strFilterJson2 = SignalingSensitiveFilter.filterJson(message);
            Intrinsics.checkNotNull(strFilterJson2);
            dVar.invoke(strFilterJson2);
        }
    }

    public final void logSocketAlreadyInUse(String request) {
        Intrinsics.checkNotNullParameter(request, "request");
        if (this.b.shouldHideSensitiveInformation()) {
            request = SignalingSensitiveFilter.filterEndpoint(request);
            Intrinsics.checkNotNull(request);
        }
        this.a.log(this.d, "May be ERROR, socket is already with " + request);
    }

    public final void reportException(String message, Throwable throwable) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        this.a.reportException(this.d, message, throwable);
    }

    public final void a(String str, LogThrottler.ThrottleInfo throttleInfo) {
        String strA;
        RTCLog rTCLog = this.a;
        String str2 = this.d;
        if (throttleInfo == null || (strA = a(throttleInfo)) == null) {
            strA = "";
        }
        rTCLog.log(str2, " -> " + str + " " + strA);
    }

    public final void b(String str) {
        this.a.log(this.d, " <- " + str);
    }

    public final void a(String str) {
        this.a.log(this.d, " -> " + str);
    }
}
