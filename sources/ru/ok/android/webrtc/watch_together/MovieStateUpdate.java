package ru.ok.android.webrtc.watch_together;

import kotlin.jvm.internal.Intrinsics;
import okcalls.n;
import ru.ok.android.webrtc.videotracks.CallVideoTrackParticipantKey;

/* JADX INFO: loaded from: classes5.dex */
public final class MovieStateUpdate {
    public final CallVideoTrackParticipantKey a;
    public final float b;
    public final boolean c;
    public final Long d;
    public final boolean e;

    public MovieStateUpdate(CallVideoTrackParticipantKey trackKey, float f, boolean z, Long l, boolean z2) {
        Intrinsics.checkNotNullParameter(trackKey, "trackKey");
        this.a = trackKey;
        this.b = f;
        this.c = z;
        this.d = l;
        this.e = z2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MovieStateUpdate)) {
            return false;
        }
        MovieStateUpdate movieStateUpdate = (MovieStateUpdate) obj;
        return Intrinsics.areEqual(this.a, movieStateUpdate.a) && Float.compare(this.b, movieStateUpdate.b) == 0 && this.c == movieStateUpdate.c && Intrinsics.areEqual(this.d, movieStateUpdate.d) && this.e == movieStateUpdate.e;
    }

    public final Long getPosition() {
        return this.d;
    }

    public final CallVideoTrackParticipantKey getTrackKey() {
        return this.a;
    }

    public final float getVolume() {
        return this.b;
    }

    public int hashCode() {
        int iA = n.a(this.c, (Float.hashCode(this.b) + (this.a.hashCode() * 31)) * 31, 31);
        Long l = this.d;
        return Boolean.hashCode(this.e) + ((iA + (l == null ? 0 : l.hashCode())) * 31);
    }

    public final boolean isMuted() {
        return this.e;
    }

    public final boolean isPaused() {
        return this.c;
    }

    public String toString() {
        return "MovieStateUpdate(trackKey=" + this.a + ", volume=" + this.b + ", isPaused=" + this.c + ", position=" + this.d + ", isMuted=" + this.e + ")";
    }
}
