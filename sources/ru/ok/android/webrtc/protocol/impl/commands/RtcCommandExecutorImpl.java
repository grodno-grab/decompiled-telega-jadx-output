package ru.ok.android.webrtc.protocol.impl.commands;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.LongSparseArray;
import java.util.LinkedList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import okcalls.d2;
import okcalls.e2;
import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.protocol.RtcCommandConfig;
import ru.ok.android.webrtc.protocol.RtcCommandExecutor;
import ru.ok.android.webrtc.protocol.RtcCommandSerializer;
import ru.ok.android.webrtc.protocol.RtcFormat;
import ru.ok.android.webrtc.protocol.RtcResponse;
import ru.ok.android.webrtc.protocol.RtcTransport;
import ru.ok.android.webrtc.protocol.exceptions.RtcCommandException;
import ru.ok.android.webrtc.protocol.exceptions.RtcCommandSerializeException;
import ru.ok.android.webrtc.protocol.exceptions.RtcRetryLimitExceedException;
import ru.ok.android.webrtc.protocol.impl.utils.RetryBackoffCalculator;

/* JADX INFO: loaded from: classes5.dex */
public class RtcCommandExecutorImpl implements RtcCommandExecutor {
    public final RtcCommandSerializer a;
    public final HandlerThread e;
    public final Handler f;
    public final e2 n;
    public final RTCLog o;
    public final AtomicReference b = new AtomicReference(null);
    public final a c = new a(this);
    public final b d = new b(this);
    public final Handler g = new Handler(Looper.getMainLooper());
    public final Handler h = new Handler(Looper.getMainLooper());
    public final RetryBackoffCalculator i = new RetryBackoffCalculator();
    public final AtomicBoolean j = new AtomicBoolean(false);
    public long k = 0;
    public final LongSparseArray l = new LongSparseArray();
    public final LinkedList m = new LinkedList();

    public static class Builder {
        public RTCLog a;
        public RtcCommandSerializer b = null;

        public RtcCommandExecutorImpl build() {
            return new RtcCommandExecutorImpl(this);
        }

        public Builder setLog(RTCLog rTCLog) {
            this.a = rTCLog;
            return this;
        }

        public Builder setSerializer(RtcCommandSerializer rtcCommandSerializer) {
            this.b = rtcCommandSerializer;
            return this;
        }
    }

    public RtcCommandExecutorImpl(Builder builder) {
        RtcCommandSerializer rtcCommandSerializer = builder.b;
        if (rtcCommandSerializer == null) {
            throw new IllegalArgumentException("Illegal 'serializer' value: null");
        }
        this.a = rtcCommandSerializer;
        RTCLog rTCLog = builder.a;
        this.o = rTCLog;
        this.n = new e2(rTCLog);
        HandlerThread handlerThread = new HandlerThread("RtcCommExec");
        this.e = handlerThread;
        handlerThread.start();
        this.f = new Handler(handlerThread.getLooper());
    }

    public final /* synthetic */ void a(boolean z) {
        RtcTransport rtcTransport = (RtcTransport) this.b.get();
        if (rtcTransport != null) {
            rtcTransport.removeConnectionStateListener(this.c);
            rtcTransport.removeDataListener(this.d);
            if (z) {
                rtcTransport.dispose();
            }
        }
    }

    @Override // ru.ok.android.webrtc.protocol.RtcCommandExecutor
    public void addListener(RtcCommandExecutor.Listener listener) {
        e2 e2Var = this.n;
        if (listener != null) {
            e2Var.b.add(listener);
        } else {
            e2Var.getClass();
            throw new IllegalArgumentException("Illegal 'listener' value: null");
        }
    }

    public void awaitTermination(long j) throws InterruptedException {
        this.e.join(j);
    }

    public final /* synthetic */ void b(long j) {
        this.m.offer(Long.valueOf(j));
        b();
    }

    public final void c(final long j) {
        d2 d2Var = (d2) this.l.get(j);
        if (d2Var == null || this.j.get()) {
            return;
        }
        RtcCommandConfig rtcCommandConfig = d2Var.d;
        this.i.setMinRetryTimeoutMs(rtcCommandConfig.minRetryTimeoutMs);
        this.i.setMaxRetryTimeoutMs(rtcCommandConfig.maxRetryTimeoutMs);
        this.i.setRetryBackoffFactor(rtcCommandConfig.retryBackoffFactor);
        this.i.setRetryBackoffJitter(rtcCommandConfig.retryBackoffJitter);
        this.i.setLatestRetryTimeout(d2Var.f);
        d2Var.e++;
        d2Var.f = this.i.calculate();
        if (d2Var.e < rtcCommandConfig.maxRetryCount) {
            this.g.postDelayed(new Runnable() { // from class: ru.ok.android.webrtc.protocol.impl.commands.RtcCommandExecutorImpl$$ExternalSyntheticLambda4
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.a(j);
                }
            }, d2Var.f);
        } else {
            RtcRetryLimitExceedException rtcRetryLimitExceedException = new RtcRetryLimitExceedException();
            this.n.a(rtcCommandConfig.command, rtcRetryLimitExceedException);
            this.n.a(rtcCommandConfig.command);
            d2Var.a(this.h, rtcRetryLimitExceedException);
            this.l.remove(j);
        }
    }

    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final void a(final long j) {
        this.f.post(new Runnable() { // from class: ru.ok.android.webrtc.protocol.impl.commands.RtcCommandExecutorImpl$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.b(j);
            }
        });
    }

    public void dispose(final boolean z) {
        if (this.j.compareAndSet(false, true)) {
            this.g.removeCallbacksAndMessages(null);
            this.f.removeCallbacksAndMessages(null);
            this.f.post(new Runnable() { // from class: ru.ok.android.webrtc.protocol.impl.commands.RtcCommandExecutorImpl$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.a(z);
                }
            });
            this.e.quitSafely();
        }
    }

    @Override // ru.ok.android.webrtc.protocol.RtcCommandExecutor
    public void execute(final RtcCommandConfig rtcCommandConfig) {
        if (this.j.get()) {
            this.o.log("RTCCommand", "execute on disposed");
        }
        if (rtcCommandConfig != null) {
            this.f.post(new Runnable() { // from class: ru.ok.android.webrtc.protocol.impl.commands.RtcCommandExecutorImpl$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.a(rtcCommandConfig);
                }
            });
        } else {
            throw new IllegalArgumentException("Illegal 'config' value: " + rtcCommandConfig);
        }
    }

    @Override // ru.ok.android.webrtc.protocol.RtcCommandExecutor
    public void removeListener(RtcCommandExecutor.Listener listener) {
        e2 e2Var = this.n;
        if (listener != null) {
            e2Var.b.remove(listener);
        } else {
            e2Var.getClass();
            throw new IllegalArgumentException("Illegal 'listener' value: null");
        }
    }

    public void setTransport(final RtcTransport rtcTransport) {
        if (this.j.get()) {
            throw new IllegalStateException("Instance is disposed");
        }
        this.f.post(new Runnable() { // from class: ru.ok.android.webrtc.protocol.impl.commands.RtcCommandExecutorImpl$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.a(rtcTransport);
            }
        });
    }

    public final void b() {
        RtcTransport rtcTransport = (RtcTransport) this.b.get();
        if (rtcTransport == null || !rtcTransport.isConnected()) {
            return;
        }
        Long l = (Long) this.m.poll();
        while (l != null) {
            d2 d2Var = (d2) this.l.get(l.longValue());
            if (d2Var != null) {
                try {
                    RtcCommandSerializer.SerializeResult serializeResultSerialize = this.a.serialize(d2Var.b, d2Var.c);
                    boolean zSend = rtcTransport.send(serializeResultSerialize.value, serializeResultSerialize.format);
                    if (zSend) {
                        this.n.b(d2Var.c);
                        this.n.b(serializeResultSerialize.value, serializeResultSerialize.format);
                    }
                    if (zSend) {
                        if (d2Var.c.isNotify()) {
                            this.n.a(d2Var.c);
                            this.l.remove(d2Var.b);
                        }
                        d2Var.a(this.h);
                    } else {
                        c(d2Var.b);
                    }
                } catch (Throwable th) {
                    this.n.a(d2Var.c, th);
                    this.n.a(d2Var.c);
                    d2Var.a(this.h, th);
                    this.l.remove(d2Var.b);
                }
            }
            l = (Long) this.m.poll();
        }
    }

    public final void a(RtcTransport rtcTransport) {
        RtcTransport rtcTransport2;
        if (this.j.get() || (rtcTransport2 = (RtcTransport) this.b.get()) == rtcTransport) {
            return;
        }
        this.b.set(rtcTransport);
        if (rtcTransport2 != null) {
            rtcTransport2.removeConnectionStateListener(this.c);
            rtcTransport2.removeDataListener(this.d);
        }
        a();
        if (rtcTransport != null) {
            rtcTransport.addDataListener(this.d);
            rtcTransport.addConnectionStateListener(this.c);
            boolean zIsConnected = rtcTransport.isConnected();
            RtcTransport rtcTransport3 = (RtcTransport) this.b.get();
            if (this.j.get() || rtcTransport3 != rtcTransport) {
                return;
            }
            if (zIsConnected) {
                b();
            } else {
                a();
            }
        }
    }

    public final void a(RtcCommandConfig rtcCommandConfig) {
        if (this.j.get()) {
            return;
        }
        long j = this.k + 1;
        this.k = j;
        this.l.put(j, new d2(j, rtcCommandConfig, this.o));
        this.n.c(rtcCommandConfig.command);
        a(j);
    }

    public final void a(RtcTransport rtcTransport, byte[] bArr, RtcFormat rtcFormat) {
        RtcTransport rtcTransport2 = (RtcTransport) this.b.get();
        if (this.j.get() || rtcTransport2 != rtcTransport) {
            return;
        }
        this.n.a(bArr, rtcFormat);
        try {
            RtcCommandSerializer.DeserializeResult deserializeResultDeserialize = this.a.deserialize(bArr, rtcFormat);
            if (deserializeResultDeserialize == null) {
                return;
            }
            long j = deserializeResultDeserialize.commandId;
            RtcResponse rtcResponse = deserializeResultDeserialize.commandResponse;
            d2 d2Var = (d2) this.l.get(j);
            if (d2Var == null) {
                return;
            }
            if (rtcResponse == null) {
                throw new RtcCommandSerializeException(Long.valueOf(j), false, new ClassCastException("Unable to cast response to valid type. Response: " + rtcResponse));
            }
            this.n.a(d2Var.c, rtcResponse);
            this.n.a(d2Var.c);
            d2Var.a(this.h, rtcResponse);
            this.l.remove(j);
        } catch (RtcCommandException e) {
            Long commandId = e.getCommandId();
            d2 d2Var2 = commandId == null ? null : (d2) this.l.get(commandId.longValue());
            boolean zIsRecoverable = e.isRecoverable();
            if (commandId != null && d2Var2 != null) {
                this.n.a(d2Var2.c, e);
                if (zIsRecoverable) {
                    c(commandId.longValue());
                    return;
                }
                this.n.a(d2Var2.c);
                d2Var2.a(this.h, e);
                this.l.remove(commandId.longValue());
                return;
            }
            this.n.a(e);
        } catch (Throwable th) {
            this.n.a(th);
        }
    }

    public final void a() {
        this.g.removeCallbacksAndMessages(null);
        this.m.clear();
        for (int i = 0; i < this.l.size(); i++) {
            long jKeyAt = this.l.keyAt(i);
            d2 d2Var = (d2) this.l.valueAt(i);
            d2Var.e = 0L;
            d2Var.f = 0L;
            this.m.offer(Long.valueOf(jKeyAt));
        }
    }
}
