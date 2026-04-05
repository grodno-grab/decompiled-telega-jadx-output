package ru.ok.android.webrtc.stat.call.time;

import android.os.SystemClock;

/* JADX INFO: loaded from: classes5.dex */
public final class TimeDelta {
    public Long a;

    public final Long getTimeDeltaMs() {
        Long l = this.a;
        Long lValueOf = l == null ? null : Long.valueOf(SystemClock.elapsedRealtime() - l.longValue());
        this.a = Long.valueOf(SystemClock.elapsedRealtime());
        return lValueOf;
    }

    public final void reset() {
        this.a = null;
    }
}
