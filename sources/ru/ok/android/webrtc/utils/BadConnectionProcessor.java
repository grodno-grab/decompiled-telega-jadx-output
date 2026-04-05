package ru.ok.android.webrtc.utils;

import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import org.json.JSONObject;
import ru.dahl.messenger.utils.Tracker;
import ru.ok.android.webrtc.connection.BadConnectionCallback;
import ru.ok.android.webrtc.stat.MediaStat;
import ru.ok.android.webrtc.stat.utils.LossCalc;

/* JADX INFO: loaded from: classes5.dex */
public class BadConnectionProcessor {
    public final boolean d;
    public final boolean l;
    public boolean m;
    public boolean n;
    public double o;
    public double p;
    public boolean q;
    public final a a = new a();
    public final CopyOnWriteArraySet k = new CopyOnWriteArraySet();
    public final Ema b = new Ema(0.3d);
    public final Ema c = new Ema(0.3d);
    public final LossCalc g = new LossCalc();
    public final LossCalc h = new LossCalc();
    public final b e = new b();
    public final b f = new b();
    public final c i = new c();
    public final c j = new c();

    public BadConnectionProcessor(boolean z, boolean z2) {
        this.l = z2;
        this.d = z;
    }

    public final void a() {
        boolean zA;
        boolean zA2;
        if (this.q) {
            return;
        }
        int i = 0;
        boolean z = this.a.b == 0;
        boolean zA3 = a(this.a, this.b.get(), this.i.a, this.j.a, BadConnectionCallback.Cause.LOCAL_RTT) | a(this.a, this.c.get(), this.i.b, this.j.b, BadConnectionCallback.Cause.LOCAL_LOSS) | (this.n ? this.a.a(BadConnectionCallback.Cause.REMOTE, this.m) : this.a.a(BadConnectionCallback.Cause.REMOTE, false));
        if (!this.l || Double.isNaN(this.o) || Double.isNaN(this.p)) {
            zA = zA3 | this.a.a(BadConnectionCallback.Cause.REMOTE_LOSS, false);
            zA2 = this.a.a(BadConnectionCallback.Cause.REMOTE_RTT, false);
        } else {
            zA = zA3 | a(this.a, this.o, this.i.a, this.j.a, BadConnectionCallback.Cause.REMOTE_RTT);
            zA2 = a(this.a, this.p, this.i.b, this.j.b, BadConnectionCallback.Cause.REMOTE_LOSS);
        }
        if (zA || zA2) {
            a aVar = this.a;
            boolean z2 = aVar.b == 0;
            HashSet hashSet = new HashSet();
            BadConnectionCallback.Cause[] causeArrValues = BadConnectionCallback.Cause.values();
            while (true) {
                boolean[] zArr = aVar.a;
                if (i >= zArr.length) {
                    break;
                }
                if (zArr[i]) {
                    hashSet.add(causeArrValues[i]);
                }
                i++;
            }
            for (BadConnectionCallback badConnectionCallback : this.k) {
                if (z2 != z) {
                    if (z2) {
                        badConnectionCallback.onGoodConnection();
                    } else {
                        badConnectionCallback.onBadConnection();
                    }
                }
                badConnectionCallback.onBadConnectionCauseSetChanged(hashSet);
            }
        }
    }

    public void notifyConnectionChanged() {
        this.c.set(0.0d);
        this.b.set(0.0d);
        this.m = false;
        this.p = Double.NaN;
        this.o = Double.NaN;
        a();
    }

    public void notifyLocalMediaStat(MediaStat mediaStat, boolean z, long j) {
        double dUpdate;
        double dUpdate2;
        long jMax = Math.max(mediaStat.getAudioRtt(), mediaStat.getVideoRtt());
        if (jMax > 0) {
            this.b.submit(jMax);
        }
        if (this.d) {
            dUpdate2 = this.g.update(mediaStat.getAudioPacketsLost(), mediaStat.getAudioPacketsSent());
            dUpdate = this.h.update(mediaStat.getVideoPacketsLost(), mediaStat.getVideoPacketsSent());
        } else {
            b bVar = this.e;
            long audioPacketsLost = mediaStat.getAudioPacketsLost();
            long audioPacketsSent = mediaStat.getAudioPacketsSent();
            long j2 = audioPacketsLost - bVar.a;
            double d = audioPacketsSent - bVar.b != 0 ? j2 / (r13 + j2) : 0.0d;
            bVar.a = audioPacketsLost;
            bVar.b = audioPacketsSent;
            b bVar2 = this.f;
            long videoPacketsLost = mediaStat.getVideoPacketsLost();
            long videoPacketsSent = mediaStat.getVideoPacketsSent();
            long j3 = videoPacketsLost - bVar2.a;
            dUpdate = videoPacketsSent - bVar2.b != 0 ? j3 / (r13 + j3) : 0.0d;
            bVar2.a = videoPacketsLost;
            bVar2.b = videoPacketsSent;
            dUpdate2 = d;
        }
        double dMax = Math.max(dUpdate2, dUpdate);
        if (dMax >= 0.0d) {
            this.c.submit(dMax);
        }
        a();
        if (this.l) {
            double sentBitrate = z ? mediaStat.getSentBitrate() : Double.NaN;
            Iterator it = this.k.iterator();
            while (it.hasNext()) {
                ((BadConnectionCallback) it.next()).onConnectionStats(this.b.get(), this.c.get(), sentBitrate, j);
            }
        }
    }

    public void notifyRemoteBadNed(JSONObject jSONObject) {
        if ("bad-net".equals(jSONObject.optString(Tracker.InviteAnalyticsConstants.PARAM_TYPE))) {
            this.m = jSONObject.optBoolean("value");
            this.n = jSONObject.has("value");
            this.o = jSONObject.optDouble("rtt");
            this.p = jSONObject.optDouble("loss");
            a();
        }
    }

    public void notifySettings(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("settings");
        if (jSONObjectOptJSONObject != null) {
            c cVar = this.j;
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("badNet");
            cVar.getClass();
            if (jSONObjectOptJSONObject2 != null) {
                cVar.a = jSONObjectOptJSONObject2.optInt("rtt");
                cVar.b = jSONObjectOptJSONObject2.optDouble("loss");
            }
            c cVar2 = this.i;
            JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject.optJSONObject("goodNet");
            cVar2.getClass();
            if (jSONObjectOptJSONObject3 == null) {
                return;
            }
            cVar2.a = jSONObjectOptJSONObject3.optInt("rtt");
            cVar2.b = jSONObjectOptJSONObject3.optDouble("loss");
        }
    }

    public void registerCallback(BadConnectionCallback badConnectionCallback) {
        if (this.q) {
            return;
        }
        this.k.add(badConnectionCallback);
    }

    public static boolean a(a aVar, double d, double d2, double d3, BadConnectionCallback.Cause cause) {
        if (d > d3 && d3 > 0.0d) {
            return aVar.a(cause, true);
        }
        if (d >= d2 || d2 <= 0.0d) {
            return false;
        }
        return aVar.a(cause, false);
    }
}
