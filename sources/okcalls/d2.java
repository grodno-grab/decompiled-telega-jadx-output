package okcalls;

import android.os.Handler;
import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.protocol.RtcCommand;
import ru.ok.android.webrtc.protocol.RtcCommandConfig;
import ru.ok.android.webrtc.protocol.RtcCommandOnErrorListener;
import ru.ok.android.webrtc.protocol.RtcCommandOnSuccessListener;
import ru.ok.android.webrtc.protocol.RtcResponse;

/* JADX INFO: loaded from: classes4.dex */
public final class d2 {
    public final RTCLog a;
    public final long b;
    public final RtcCommand c;
    public final RtcCommandConfig d;
    public long e = 0;
    public long f = 0;

    public d2(long j, RtcCommandConfig rtcCommandConfig, RTCLog rTCLog) {
        this.b = j;
        this.c = rtcCommandConfig.command;
        this.d = rtcCommandConfig;
        this.a = rTCLog;
    }

    public final void a(Handler handler) {
        handler.post(new Runnable() { // from class: okcalls.d2$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.a();
            }
        });
    }

    public final /* synthetic */ void a() {
        try {
            this.d.getClass();
        } catch (Throwable th) {
            this.a.reportException("ProtocolInfo", "rtc.command.handle.command.onsent", th);
        }
    }

    public final void a(Handler handler, final RtcResponse rtcResponse) {
        handler.post(new Runnable() { // from class: okcalls.d2$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.a(rtcResponse);
            }
        });
    }

    public final /* synthetic */ void a(Object obj) {
        try {
            RtcCommandOnSuccessListener rtcCommandOnSuccessListener = this.d.successListener;
            if (rtcCommandOnSuccessListener != null) {
                rtcCommandOnSuccessListener.onRtcCommandSuccess(this.c, (RtcResponse) obj);
            }
        } catch (Throwable th) {
            this.a.reportException("ProtocolInfo", "rtc.command.handle.command.onsuccess", th);
        }
    }

    public final void a(Handler handler, final Throwable th) {
        handler.post(new Runnable() { // from class: okcalls.d2$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.a(th);
            }
        });
    }

    public final /* synthetic */ void a(Throwable th) {
        try {
            RtcCommandOnErrorListener rtcCommandOnErrorListener = this.d.errorListener;
            if (rtcCommandOnErrorListener != null) {
                rtcCommandOnErrorListener.onRtcCommandError(this.c, th);
            }
        } catch (Throwable th2) {
            this.a.reportException("ProtocolInfo", "rtc.command.handle.command.onerror", th2);
        }
    }
}
