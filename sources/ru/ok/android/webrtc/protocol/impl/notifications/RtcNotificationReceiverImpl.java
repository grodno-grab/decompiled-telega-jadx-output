package ru.ok.android.webrtc.protocol.impl.notifications;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.protocol.RtcFormat;
import ru.ok.android.webrtc.protocol.RtcNotification;
import ru.ok.android.webrtc.protocol.RtcNotificationReceiver;
import ru.ok.android.webrtc.protocol.RtcNotificationSerializer;
import ru.ok.android.webrtc.protocol.RtcTransport;

/* JADX INFO: loaded from: classes5.dex */
public class RtcNotificationReceiverImpl implements RtcNotificationReceiver {
    public final RtcNotificationSerializer a;
    public final RTCLog b;
    public final HandlerThread d;
    public final Handler e;
    public final CopyOnWriteArrayList c = new CopyOnWriteArrayList();
    public final Handler f = new Handler(Looper.getMainLooper());
    public final AtomicBoolean g = new AtomicBoolean(false);
    public final AtomicReference h = new AtomicReference(null);
    public final a i = new a(this);

    public static class Builder {
        public RtcNotificationSerializer a = null;
        public RTCLog b = null;

        public RtcNotificationReceiverImpl build() {
            return new RtcNotificationReceiverImpl(this);
        }

        public Builder setLog(RTCLog rTCLog) {
            this.b = rTCLog;
            return this;
        }

        public Builder setSerializer(RtcNotificationSerializer rtcNotificationSerializer) {
            this.a = rtcNotificationSerializer;
            return this;
        }
    }

    public RtcNotificationReceiverImpl(Builder builder) {
        RtcNotificationSerializer rtcNotificationSerializer = builder.a;
        if (rtcNotificationSerializer == null) {
            throw new IllegalArgumentException("Illegal 'serializer' value: null");
        }
        RTCLog rTCLog = builder.b;
        if (rTCLog == null) {
            throw new IllegalArgumentException("Illegal 'log' value: null");
        }
        this.a = rtcNotificationSerializer;
        this.b = rTCLog;
        HandlerThread handlerThread = new HandlerThread("RtcNotifRecv");
        this.d = handlerThread;
        handlerThread.start();
        this.e = new Handler(handlerThread.getLooper());
    }

    public final /* synthetic */ void a(boolean z) {
        RtcTransport rtcTransport = (RtcTransport) this.h.get();
        if (rtcTransport != null) {
            rtcTransport.removeDataListener(this.i);
            if (z) {
                rtcTransport.dispose();
            }
        }
    }

    @Override // ru.ok.android.webrtc.protocol.RtcNotificationReceiver
    public void addListener(RtcNotificationReceiver.Listener listener) {
        if (listener == null) {
            throw new IllegalArgumentException("Illegal 'listener' value: null");
        }
        this.c.add(listener);
    }

    public void awaitTermination(int i) throws InterruptedException {
        this.d.join(i);
    }

    public final /* synthetic */ void b(RtcNotification rtcNotification) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            try {
                ((RtcNotificationReceiver.Listener) it.next()).onNotificationReceived(rtcNotification);
            } catch (Throwable th) {
                this.b.reportException("RtcNotificationReceiver", "rtc.notification.handle.notificationreceived", th);
            }
        }
    }

    public void dispose(final boolean z) {
        if (this.g.compareAndSet(false, true)) {
            this.e.removeCallbacksAndMessages(null);
            this.e.post(new Runnable() { // from class: ru.ok.android.webrtc.protocol.impl.notifications.RtcNotificationReceiverImpl$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.a(z);
                }
            });
            this.d.quitSafely();
        }
    }

    @Override // ru.ok.android.webrtc.protocol.RtcNotificationReceiver
    public void removeListener(RtcNotificationReceiver.Listener listener) {
        if (listener == null) {
            throw new IllegalArgumentException("Illegal 'listener' value: null");
        }
        this.c.remove(listener);
    }

    public void setTransport(final RtcTransport rtcTransport) {
        if (this.g.get()) {
            throw new IllegalStateException("Instance is disposed");
        }
        this.e.post(new Runnable() { // from class: ru.ok.android.webrtc.protocol.impl.notifications.RtcNotificationReceiverImpl$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.a(rtcTransport);
            }
        });
    }

    public final void a(RtcTransport rtcTransport) {
        RtcTransport rtcTransport2;
        if (this.g.get() || (rtcTransport2 = (RtcTransport) this.h.get()) == rtcTransport) {
            return;
        }
        this.h.set(rtcTransport);
        if (rtcTransport2 != null) {
            rtcTransport2.removeDataListener(this.i);
        }
        if (rtcTransport != null) {
            rtcTransport.addDataListener(this.i);
        }
    }

    public final /* synthetic */ void b(Throwable th) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            try {
                ((RtcNotificationReceiver.Listener) it.next()).onNotificationError(th);
            } catch (Throwable th2) {
                this.b.reportException("RtcNotificationReceiver", "rtc.notification.handle.notificationerror", th2);
            }
        }
    }

    public final /* synthetic */ void b(byte[] bArr, RtcFormat rtcFormat) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            try {
                ((RtcNotificationReceiver.Listener) it.next()).onRtcDataReceived(bArr, rtcFormat);
            } catch (Throwable th) {
                this.b.reportException("RtcNotificationReceiver", "rtc.notification.handle.datareceived", th);
            }
        }
    }

    public final void a(final RtcNotification rtcNotification) {
        this.f.post(new Runnable() { // from class: ru.ok.android.webrtc.protocol.impl.notifications.RtcNotificationReceiverImpl$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.b(rtcNotification);
            }
        });
    }

    public final void a(final Throwable th) {
        this.f.post(new Runnable() { // from class: ru.ok.android.webrtc.protocol.impl.notifications.RtcNotificationReceiverImpl$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.b(th);
            }
        });
    }

    public final void a(final byte[] bArr, final RtcFormat rtcFormat) {
        this.f.post(new Runnable() { // from class: ru.ok.android.webrtc.protocol.impl.notifications.RtcNotificationReceiverImpl$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.b(bArr, rtcFormat);
            }
        });
    }
}
