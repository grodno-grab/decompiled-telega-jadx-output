package ru.ok.android.webrtc.signaling.transport;

import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.signaling.api.Signaling;
import ru.ok.android.webrtc.signaling.api.TransportType;
import ru.ok.android.webrtc.signaling.transport.SignalingTransportAdapter;

/* JADX INFO: loaded from: classes5.dex */
public final class SignalingTransportAdapter implements Signaling.Transport {
    public final Function1 a;
    public final SignalingTransportAdapter$fallbackListener$1 b;
    public Signaling.Transport c;
    public Signaling.Transport.Listener d;
    public Long e;
    public final ReentrantLock f;

    public static final class Builder {
        public final Function1 a;

        public Builder(Function1 delegateFactory) {
            Intrinsics.checkNotNullParameter(delegateFactory, "delegateFactory");
            this.a = delegateFactory;
        }

        public final Signaling.Transport build() {
            return new SignalingTransportAdapter(this.a, null);
        }
    }

    public interface FallbackAwareSignalingTransport {

        public interface Listener {
            void onFallbackNeeded(Signaling.Transport transport, Params params);
        }

        void setListener(Listener listener);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v1, types: [ru.ok.android.webrtc.signaling.transport.SignalingTransportAdapter$FallbackAwareSignalingTransport$Listener, ru.ok.android.webrtc.signaling.transport.SignalingTransportAdapter$fallbackListener$1] */
    public SignalingTransportAdapter(Function1 function1, DefaultConstructorMarker defaultConstructorMarker) {
        this.a = function1;
        ?? r9 = new FallbackAwareSignalingTransport.Listener() { // from class: ru.ok.android.webrtc.signaling.transport.SignalingTransportAdapter$fallbackListener$1
            @Override // ru.ok.android.webrtc.signaling.transport.SignalingTransportAdapter.FallbackAwareSignalingTransport.Listener
            public void onFallbackNeeded(Signaling.Transport requestor, SignalingTransportAdapter.Params params) {
                Intrinsics.checkNotNullParameter(requestor, "requestor");
                Intrinsics.checkNotNullParameter(params, "params");
                ReentrantLock reentrantLock = this.a.f;
                SignalingTransportAdapter signalingTransportAdapter = this.a;
                reentrantLock.lock();
                try {
                    if (requestor != signalingTransportAdapter.c) {
                        reentrantLock.unlock();
                        return;
                    }
                    SignalingTransportAdapter.FallbackAwareSignalingTransport fallbackAwareSignalingTransport = requestor instanceof SignalingTransportAdapter.FallbackAwareSignalingTransport ? (SignalingTransportAdapter.FallbackAwareSignalingTransport) requestor : null;
                    if (fallbackAwareSignalingTransport != null) {
                        fallbackAwareSignalingTransport.setListener(null);
                    }
                    requestor.registerListener(null);
                    requestor.dispose();
                    Object objInvoke = signalingTransportAdapter.a.invoke(params);
                    Signaling.Transport transport = (Signaling.Transport) objInvoke;
                    Signaling.Transport.Listener listener = signalingTransportAdapter.d;
                    if (listener != null) {
                        transport.registerListener(listener);
                    }
                    Long l = signalingTransportAdapter.e;
                    if (l != null) {
                        transport.updateActivityTimeout(l.longValue());
                    }
                    SignalingTransportAdapter.access$setUpFallbackListener(signalingTransportAdapter, transport);
                    signalingTransportAdapter.c = (Signaling.Transport) objInvoke;
                    Unit unit = Unit.INSTANCE;
                    reentrantLock.unlock();
                } catch (Throwable th) {
                    reentrantLock.unlock();
                    throw th;
                }
            }
        };
        this.b = r9;
        Signaling.Transport transport = (Signaling.Transport) function1.invoke(new Params(false, null, null, 6, null));
        FallbackAwareSignalingTransport fallbackAwareSignalingTransport = transport instanceof FallbackAwareSignalingTransport ? (FallbackAwareSignalingTransport) transport : 0;
        if (fallbackAwareSignalingTransport != 0) {
            fallbackAwareSignalingTransport.setListener(r9);
        }
        this.c = transport;
        this.f = new ReentrantLock();
    }

    public static final void access$setUpFallbackListener(SignalingTransportAdapter signalingTransportAdapter, Signaling.Transport transport) {
        signalingTransportAdapter.getClass();
        FallbackAwareSignalingTransport fallbackAwareSignalingTransport = transport instanceof FallbackAwareSignalingTransport ? (FallbackAwareSignalingTransport) transport : null;
        if (fallbackAwareSignalingTransport != null) {
            fallbackAwareSignalingTransport.setListener(signalingTransportAdapter.b);
        }
    }

    @Override // ru.ok.android.webrtc.signaling.api.Signaling.Transport
    public void dispose() {
        ReentrantLock reentrantLock = this.f;
        reentrantLock.lock();
        try {
            Signaling.Transport transport = this.c;
            if (transport != null) {
                transport.dispose();
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // ru.ok.android.webrtc.signaling.api.Signaling.Transport
    public void registerListener(Signaling.Transport.Listener listener) {
        ReentrantLock reentrantLock = this.f;
        reentrantLock.lock();
        try {
            this.d = listener;
            Signaling.Transport transport = this.c;
            if (transport != null) {
                transport.registerListener(listener);
                Unit unit = Unit.INSTANCE;
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // ru.ok.android.webrtc.signaling.api.Signaling.Transport
    public void restart(String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        ReentrantLock reentrantLock = this.f;
        reentrantLock.lock();
        try {
            Signaling.Transport transport = this.c;
            if (transport != null) {
                transport.restart(token);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // ru.ok.android.webrtc.signaling.api.Signaling.Transport
    public void send(String str) {
        ReentrantLock reentrantLock = this.f;
        reentrantLock.lock();
        try {
            Signaling.Transport transport = this.c;
            if (transport != null) {
                transport.send(str);
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // ru.ok.android.webrtc.signaling.api.Signaling.Transport
    public TransportType type() {
        Signaling.Transport transport = this.c;
        if (transport != null) {
            return transport.type();
        }
        return null;
    }

    @Override // ru.ok.android.webrtc.signaling.api.Signaling.Transport
    public void updateActivityTimeout(long j) {
        ReentrantLock reentrantLock = this.f;
        reentrantLock.lock();
        try {
            this.e = Long.valueOf(j);
            Signaling.Transport transport = this.c;
            if (transport != null) {
                transport.updateActivityTimeout(j);
                Unit unit = Unit.INSTANCE;
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    public static final class Params {
        public final boolean a;
        public final String b;
        public final Long c;

        public Params(boolean z, String str, Long l) {
            this.a = z;
            this.b = str;
            this.c = l;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Params)) {
                return false;
            }
            Params params = (Params) obj;
            return this.a == params.a && Intrinsics.areEqual(this.b, params.b) && Intrinsics.areEqual(this.c, params.c);
        }

        public final String getConversationId() {
            return this.b;
        }

        public final boolean getForceWebSocket() {
            return this.a;
        }

        public final Long getPeerId() {
            return this.c;
        }

        public int hashCode() {
            int iHashCode = Boolean.hashCode(this.a) * 31;
            String str = this.b;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            Long l = this.c;
            return iHashCode2 + (l != null ? l.hashCode() : 0);
        }

        public String toString() {
            return "Params(forceWebSocket=" + this.a + ", conversationId=" + this.b + ", peerId=" + this.c + ")";
        }

        public /* synthetic */ Params(boolean z, String str, Long l, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(z, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : l);
        }
    }
}
