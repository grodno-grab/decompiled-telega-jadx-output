package ru.ok.android.webrtc.signaling.api;

import android.os.Handler;
import android.os.Looper;
import android.util.LongSparseArray;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.jvm.functions.Function2;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import ru.dahl.messenger.utils.Tracker;
import ru.ok.android.webrtc.CidExtKt;
import ru.ok.android.webrtc.ConversationIdProvider;
import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.RTCStatistics;
import ru.ok.android.webrtc.StatKeys;
import ru.ok.android.webrtc.signaling.command.GenericCommand;
import ru.ok.android.webrtc.signaling.command.SignalingCommand;
import ru.ok.android.webrtc.signaling.command.SignalingCommandQueueIterator;
import ru.ok.android.webrtc.signaling.command.merge.SignalingCommandMerge;
import ru.ok.android.webrtc.utils.MiscHelper;

/* JADX INFO: loaded from: classes5.dex */
public class Signaling {
    public final RTCStatistics a;
    public final RTCLog b;
    public final Transport g;
    public final int n;
    public final int o;
    public final ConversationIdProvider p;
    public boolean r;
    public boolean s;
    public volatile long t;
    public final TransportType transportType;
    public volatile long u;
    public final boolean v;
    public final boolean w;
    public final boolean x;
    public final Handler c = new Handler(Looper.getMainLooper());
    public final Handler d = new Handler(Looper.getMainLooper());
    public final AtomicLong e = new AtomicLong(1);
    public final Object f = new Object();
    public final ArrayList h = new ArrayList();
    public final LongSparseArray i = new LongSparseArray();
    public final ArrayList j = new ArrayList();
    public final CopyOnWriteArraySet k = new CopyOnWriteArraySet();
    public final CopyOnWriteArraySet l = new CopyOnWriteArraySet();
    public final CopyOnWriteArraySet m = new CopyOnWriteArraySet();
    public boolean q = true;

    public interface ConnectionListener {
        void onConnectedStateChanged(boolean z);
    }

    public interface Listener {
        void onResponse(JSONObject jSONObject);
    }

    public interface Transport {

        public interface Listener {
            void onConnected();

            void onDisconnected();

            void onMessage(JSONObject jSONObject);
        }

        void dispose();

        void registerListener(Listener listener);

        void restart(String str);

        void send(String str);

        TransportType type();

        void updateActivityTimeout(long j);
    }

    public Signaling(Transport transport, String str, ConversationIdProvider conversationIdProvider, RTCLog rTCLog, RTCStatistics rTCStatistics, int i, int i2, boolean z, boolean z2, boolean z3) {
        this.g = transport;
        this.p = conversationIdProvider;
        this.b = rTCLog;
        this.a = rTCStatistics;
        this.o = i;
        this.n = i2;
        this.v = z;
        this.w = z2;
        this.x = z3;
        this.transportType = transport.type();
        transport.registerListener(new a(this));
    }

    public final void a(final boolean z) {
        this.c.post(new Runnable() { // from class: ru.ok.android.webrtc.signaling.api.Signaling$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.b(z);
            }
        });
    }

    public void addConnectionListener(ConnectionListener connectionListener) {
        this.m.add(connectionListener);
    }

    public void addErrorListener(Listener listener) {
        this.l.add(listener);
    }

    public void addNotificationListener(Listener listener) {
        this.k.add(listener);
    }

    public final /* synthetic */ void b(boolean z) {
        Iterator it = this.m.iterator();
        while (it.hasNext()) {
            ((ConnectionListener) it.next()).onConnectedStateChanged(z);
        }
    }

    public final void c(final JSONObject jSONObject) throws JSONException {
        if (this.x) {
            a(new JSONObject().put("error", "service-unavailable").put(Tracker.InviteAnalyticsConstants.PARAM_TYPE, "error"), "emulated signaling unavailable error");
            return;
        }
        String string = jSONObject.getString(Tracker.InviteAnalyticsConstants.PARAM_TYPE);
        long jOptLong = jSONObject.optLong("stamp", 0L);
        if (jOptLong != 0) {
            this.t = Math.max(jOptLong, this.t);
        }
        if (string.equals("response")) {
            String strOptString = jSONObject.optString("response", null);
            long j = jSONObject.getLong("sequence");
            if (!"recover".equals(strOptString) || this.v) {
                e eVarA = a(j);
                final Listener listener = eVarA != null ? eVarA.d : null;
                if (listener != null) {
                    this.c.post(new Runnable() { // from class: ru.ok.android.webrtc.signaling.api.Signaling$$ExternalSyntheticLambda2
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f$0.a(listener, jSONObject);
                        }
                    });
                    return;
                }
                return;
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("messages");
            if (jSONArrayOptJSONArray != null) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    c(jSONArrayOptJSONArray.getJSONObject(i));
                }
            }
            synchronized (this.f) {
                for (int i2 = 0; i2 < this.i.size(); i2++) {
                    try {
                        c cVar = ((e) this.i.valueAt(i2)).c;
                        if (cVar.b <= j) {
                            this.g.send(cVar.a);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return;
        }
        if (string.equals("notification")) {
            if ("connection".equals(jSONObject.getString("notification"))) {
                b(jSONObject);
            }
            a(jSONObject);
            return;
        }
        if (string.equals("error")) {
            if (!jSONObject.has("sequence")) {
                a(jSONObject, "listener.response.error");
                return;
            }
            long j2 = jSONObject.getLong("sequence");
            e eVarA2 = a(j2);
            final Listener listener2 = eVarA2 == null ? null : eVarA2.e;
            if (listener2 != null) {
                this.c.post(new Runnable() { // from class: ru.ok.android.webrtc.signaling.api.Signaling$$ExternalSyntheticLambda3
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.b(listener2, jSONObject);
                    }
                });
            }
            String string2 = jSONObject.getString("error");
            if ("service-unavailable".equals(string2)) {
                this.a.log(StatKeys.app_event, "rtc.cmd.service.unavailable", (String) null);
                if (jSONObject.optBoolean("recoverable", false)) {
                    b(j2);
                    return;
                } else {
                    a(jSONObject, "signaling.listener.response.error.seq");
                    return;
                }
            }
            this.a.log(StatKeys.app_event, "rtc.cmd.error." + string2, (String) null);
            a(jSONObject, "signaling.listener.response.error.seq");
        }
    }

    public void dispose() {
        this.g.dispose();
        synchronized (this.f) {
            try {
                ArrayList arrayList = this.j;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    this.d.removeCallbacks((Runnable) obj);
                }
                this.j.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void removeConnectionListener(ConnectionListener connectionListener) {
        this.m.remove(connectionListener);
    }

    public void removeErrorListener(Listener listener) {
        this.l.remove(listener);
    }

    public void removeNotificationListener(Listener listener) {
        this.k.remove(listener);
    }

    public void sendLastCommand(JSONObject jSONObject) {
        this.q = false;
        MiscHelper.throwIfNotMainThread();
        Runnable runnable = new Runnable() { // from class: ru.ok.android.webrtc.signaling.api.Signaling$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.dispose();
            }
        };
        this.c.postDelayed(runnable, 8000L);
        a((SignalingCommand) new GenericCommand(jSONObject), true, (Listener) new b(this, runnable), (Listener) null);
    }

    public final /* synthetic */ void a(Listener listener, JSONObject jSONObject) {
        try {
            if (listener instanceof d) {
                listener.onResponse(jSONObject);
                return;
            }
            if (this.q) {
                listener.onResponse(jSONObject);
                return;
            }
            this.b.log("OKSignaling", "<!> ignoring " + jSONObject);
        } catch (Exception e) {
            this.b.reportException("OKSignaling", "signaling.response", e);
        }
    }

    public final /* synthetic */ void b(Listener listener, JSONObject jSONObject) {
        try {
            if (listener instanceof d) {
                listener.onResponse(jSONObject);
                return;
            }
            if (this.q) {
                listener.onResponse(jSONObject);
                return;
            }
            this.b.log("OKSignaling", "<!> ignoring " + jSONObject);
        } catch (Exception e) {
            this.b.reportException("OKSignaling", "signaling.response", e);
        }
    }

    public void send(JSONObject jSONObject, Listener listener, Listener listener2) {
        send(new GenericCommand(jSONObject), listener, listener2);
    }

    public void send(SignalingCommand signalingCommand) {
        a(signalingCommand, false, (Listener) null, (Listener) null);
    }

    public void send(SignalingCommand signalingCommand, Listener listener) {
        a(signalingCommand, false, listener, (Listener) null);
    }

    public void send(SignalingCommand signalingCommand, Listener listener, Listener listener2) {
        a(signalingCommand, false, listener, listener2);
    }

    public final void a(final JSONObject jSONObject, final String str) {
        this.c.post(new Runnable() { // from class: ru.ok.android.webrtc.signaling.api.Signaling$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.b(jSONObject, str);
            }
        });
    }

    public final void a(final JSONObject jSONObject) {
        final String str = "signaling.listener.response.notification";
        this.c.post(new Runnable() { // from class: ru.ok.android.webrtc.signaling.api.Signaling$$ExternalSyntheticLambda6
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.c(jSONObject, str);
            }
        });
    }

    public final void b(JSONObject jSONObject) throws JSONException {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("recoverMessages");
        if (jSONArrayOptJSONArray != null && this.v) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                c(jSONArrayOptJSONArray.getJSONObject(i));
            }
        }
        String string = jSONObject.getJSONObject("conversation").getString("id");
        this.b.log("OKSignaling", "cur cid=" + this.p.getConversationId() + ", new cid=" + string);
        CidExtKt.update(this.p, string);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("conversationParams");
        if (jSONObjectOptJSONObject != null) {
            long jOptLong = jSONObjectOptJSONObject.optLong("activityTimeout", -1L);
            if (jOptLong > 0) {
                this.g.updateActivityTimeout(jOptLong);
            }
        }
        synchronized (this.f) {
            this.s = true;
            if (this.r && !this.v) {
                try {
                    c cVarA = a(SignalingProtocol.createRequestRecovery(this.u), this.e.getAndIncrement());
                    if (cVarA != null) {
                        this.g.send(cVarA.a);
                    }
                } catch (JSONException e) {
                    this.b.reportException("OKSignaling", "signaling.recover", e);
                }
            }
            this.r = true;
            while (!this.h.isEmpty()) {
                e eVar = (e) this.h.remove(0);
                c cVar = eVar.c;
                this.b.log("OKSignaling", "send postponed " + cVar);
                c cVar2 = eVar.c;
                this.i.put(cVar2.b, eVar);
                this.g.send(cVar2.a);
            }
        }
    }

    public final c a(SignalingCommand signalingCommand, long j) {
        try {
            return new c(signalingCommand.extractParams().put("sequence", j).toString(), j);
        } catch (JSONException e) {
            this.b.reportException("OKSignaling", "signaling.create.command", e);
            return null;
        }
    }

    public final void a(SignalingCommand signalingCommand, boolean z, Listener listener, Listener listener2) {
        synchronized (this.f) {
            try {
                boolean z2 = this.v;
                boolean z3 = false;
                boolean z4 = !z2 && this.r;
                if (z2 && this.s) {
                    z3 = true;
                }
                if (!z4 && !z3 && !z) {
                    a(signalingCommand, listener, listener2);
                } else {
                    c cVarA = a(signalingCommand, this.e.getAndIncrement());
                    if (cVarA == null) {
                        return;
                    }
                    e eVar = new e(this, signalingCommand, cVarA, listener, listener2);
                    c cVar = eVar.c;
                    this.i.put(cVar.b, eVar);
                    this.g.send(cVar.a);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void a(SignalingCommand signalingCommand, Listener listener, Listener listener2) {
        synchronized (this.f) {
            try {
                this.b.log("OKSignaling", "<!> postpone send " + signalingCommand);
                if (this.w && b(signalingCommand, listener, listener2)) {
                    return;
                }
                c cVarA = a(signalingCommand, this.e.getAndIncrement());
                if (cVarA == null) {
                    return;
                }
                this.h.add(new e(this, signalingCommand, cVarA, listener, listener2));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final /* synthetic */ e a(Listener listener, Listener listener2, SignalingCommand signalingCommand, Long l) {
        c cVarA = a(signalingCommand, l == null ? this.e.getAndIncrement() : l.longValue());
        if (cVarA == null) {
            return null;
        }
        return new e(this, signalingCommand, cVarA, listener, listener2);
    }

    public final e a(long j) {
        e eVar;
        synchronized (this.f) {
            try {
                int iIndexOfKey = this.i.indexOfKey(j);
                if (iIndexOfKey >= 0) {
                    eVar = (e) this.i.valueAt(iIndexOfKey);
                    this.i.removeAt(iIndexOfKey);
                } else {
                    eVar = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return eVar;
    }

    public final /* synthetic */ void b(JSONObject jSONObject, String str) {
        if (!this.q) {
            this.b.log("OKSignaling", "<!> ignoring " + jSONObject.toString());
            return;
        }
        try {
            Iterator it = this.l.iterator();
            while (it.hasNext()) {
                ((Listener) it.next()).onResponse(jSONObject);
            }
        } catch (JSONException e) {
            this.b.reportException("OKSignaling", str, e);
        }
    }

    public final void b(long j) {
        synchronized (this.f) {
            try {
                int iIndexOfKey = this.i.indexOfKey(j);
                e eVar = iIndexOfKey >= 0 ? (e) this.i.valueAt(iIndexOfKey) : null;
                if (eVar != null) {
                    c cVar = eVar.c;
                    long j2 = cVar.d + 1;
                    cVar.d = j2;
                    if (j2 >= this.o) {
                        this.b.log("OKSignaling", "<!> quit retrying " + this.p.getConversationId() + " " + cVar);
                        this.b.reportException("OKSignaling", "signaling.retry", new RuntimeException("retry.fail"));
                        this.i.removeAt(iIndexOfKey);
                        return;
                    }
                    f fVar = new f(this, cVar);
                    this.j.add(fVar);
                    this.b.log("OKSignaling", "<!> retrying " + cVar);
                    this.d.postDelayed(fVar, cVar.c);
                    long j3 = cVar.c * 2;
                    cVar.c = j3;
                    cVar.c = Math.min(j3, this.n);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean b(SignalingCommand signalingCommand, Listener listener, Listener listener2) {
        Long permittedEnqueueTime = signalingCommand.getPermittedEnqueueTime();
        if (permittedEnqueueTime != null && permittedEnqueueTime.longValue() == 0) {
            this.b.log("OKSignaling", "Enqueue is not supported, fail command " + signalingCommand);
            if (listener2 == null) {
                return true;
            }
            try {
                listener2.onResponse(new JSONObject().put("error", "command-can-not-be-postponed"));
                return true;
            } catch (JSONException e) {
                this.b.logException("OKSignaling", "Can't handle enqueue error", e);
                return true;
            }
        }
        return c(signalingCommand, listener, listener2);
    }

    public final /* synthetic */ void c(JSONObject jSONObject, String str) {
        if (!this.q) {
            this.b.log("OKSignaling", "<!> ignoring " + jSONObject.toString());
            return;
        }
        try {
            Iterator it = this.k.iterator();
            while (it.hasNext()) {
                ((Listener) it.next()).onResponse(jSONObject);
            }
        } catch (JSONException e) {
            this.b.reportException("OKSignaling", str, e);
        }
    }

    public final boolean c(SignalingCommand signalingCommand, final Listener listener, final Listener listener2) {
        SignalingCommandMerge signalingCommandMergeCreate = SignalingCommandMerge.create(signalingCommand);
        if (signalingCommandMergeCreate == null) {
            return false;
        }
        return signalingCommandMergeCreate.merge(new SignalingCommandQueueIterator(this.h, this.b, new Function2() { // from class: ru.ok.android.webrtc.signaling.api.Signaling$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return this.f$0.a(listener, listener2, (SignalingCommand) obj, (Long) obj2);
            }
        }));
    }
}
