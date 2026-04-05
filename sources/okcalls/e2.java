package okcalls;

import android.os.Handler;
import android.os.Looper;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.protocol.RtcCommand;
import ru.ok.android.webrtc.protocol.RtcCommandExecutor;
import ru.ok.android.webrtc.protocol.RtcFormat;
import ru.ok.android.webrtc.protocol.RtcResponse;

/* JADX INFO: loaded from: classes4.dex */
public final class e2 {
    public final RTCLog a;
    public final CopyOnWriteArrayList b = new CopyOnWriteArrayList();
    public final Handler c = new Handler(Looper.getMainLooper());

    public e2(RTCLog rTCLog) {
        if (rTCLog == null) {
            throw new IllegalArgumentException("Illegal 'uncaughtExceptionHandler' value: null");
        }
        this.a = rTCLog;
    }

    public final void a(final RtcCommand rtcCommand, final RtcResponse rtcResponse) {
        this.c.post(new Runnable() { // from class: okcalls.e2$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.b(rtcCommand, rtcResponse);
            }
        });
    }

    public final void b(final RtcCommand rtcCommand) {
        this.c.post(new Runnable() { // from class: okcalls.e2$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.e(rtcCommand);
            }
        });
    }

    public final void c(final RtcCommand rtcCommand) {
        this.c.post(new Runnable() { // from class: okcalls.e2$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.f(rtcCommand);
            }
        });
    }

    public final /* synthetic */ void d(RtcCommand rtcCommand) {
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            try {
                ((RtcCommandExecutor.Listener) it.next()).onRtcCommandRemoved(rtcCommand);
            } catch (Throwable th) {
                this.a.reportException("CallsListeners", "rtc.command.handle.listeners.oncommandremove", th);
            }
        }
    }

    public final /* synthetic */ void e(RtcCommand rtcCommand) {
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            try {
                ((RtcCommandExecutor.Listener) it.next()).onRtcCommandSent(rtcCommand);
            } catch (Throwable th) {
                this.a.reportException("CallsListeners", "rtc.command.handle.listeners.oncommandsent", th);
            }
        }
    }

    public final /* synthetic */ void f(RtcCommand rtcCommand) {
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            try {
                ((RtcCommandExecutor.Listener) it.next()).onRtcCommandSubmit(rtcCommand);
            } catch (Throwable th) {
                this.a.reportException("CallsListeners", "rtc.command.handle.listeners.oncommandsubmit", th);
            }
        }
    }

    public final void a(final RtcCommand rtcCommand, final Throwable th) {
        this.c.post(new Runnable() { // from class: okcalls.e2$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.b(rtcCommand, th);
            }
        });
    }

    public final /* synthetic */ void b(RtcCommand rtcCommand, RtcResponse rtcResponse) {
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            try {
                ((RtcCommandExecutor.Listener) it.next()).onRtcCommandSuccess(rtcCommand, rtcResponse);
            } catch (Throwable th) {
                this.a.reportException("CallsListeners", "rtc.command.handle.listeners.oncommandsuccess", th);
            }
        }
    }

    public final /* synthetic */ void c(byte[] bArr, RtcFormat rtcFormat) {
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            try {
                ((RtcCommandExecutor.Listener) it.next()).onRtcDataReceived(bArr, rtcFormat);
            } catch (Throwable th) {
                this.a.reportException("CallsListeners", "rtc.command.handle.listeners.ondatareceive", th);
            }
        }
    }

    public final void a(final Throwable th) {
        this.c.post(new Runnable() { // from class: okcalls.e2$$ExternalSyntheticLambda7
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.b(th);
            }
        });
    }

    public final /* synthetic */ void d(byte[] bArr, RtcFormat rtcFormat) {
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            try {
                ((RtcCommandExecutor.Listener) it.next()).onRtcDataSent(bArr, rtcFormat);
            } catch (Throwable th) {
                this.a.reportException("CallsListeners", "rtc.command.handle.listeners.ondatasend", th);
            }
        }
    }

    public final void a(final RtcCommand rtcCommand) {
        this.c.post(new Runnable() { // from class: okcalls.e2$$ExternalSyntheticLambda6
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.d(rtcCommand);
            }
        });
    }

    public final /* synthetic */ void b(RtcCommand rtcCommand, Throwable th) {
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            try {
                ((RtcCommandExecutor.Listener) it.next()).onRtcCommandError(rtcCommand, th);
            } catch (Throwable th2) {
                this.a.reportException("CallsListeners", "rtc.command.handle.listeners.oncommanderror", th2);
            }
        }
    }

    public final void a(final byte[] bArr, final RtcFormat rtcFormat) {
        this.c.post(new Runnable() { // from class: okcalls.e2$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.c(bArr, rtcFormat);
            }
        });
    }

    public final /* synthetic */ void b(Throwable th) {
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            try {
                ((RtcCommandExecutor.Listener) it.next()).onRtcCommandError(th);
            } catch (Throwable th2) {
                this.a.reportException("CallsListeners", "rtc.command.handle.listeners.oncommanderror", th2);
            }
        }
    }

    public final void b(final byte[] bArr, final RtcFormat rtcFormat) {
        this.c.post(new Runnable() { // from class: okcalls.e2$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.d(bArr, rtcFormat);
            }
        });
    }
}
