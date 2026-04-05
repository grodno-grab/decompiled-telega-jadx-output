package ru.ok.android.webrtc.protocol.screenshare.recv.stat;

/* JADX INFO: loaded from: classes5.dex */
public final class FreezeStat {
    public final int a;
    public final long b;

    public FreezeStat(int i, long j) {
        this.a = i;
        this.b = j;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FreezeStat)) {
            return false;
        }
        FreezeStat freezeStat = (FreezeStat) obj;
        return this.a == freezeStat.a && this.b == freezeStat.b;
    }

    public final int getFreezeCount() {
        return this.a;
    }

    public final long getTotalFreezeDuration() {
        return this.b;
    }

    public int hashCode() {
        return Long.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public String toString() {
        return "FreezeStat(freezeCount=" + this.a + ", totalFreezeDuration=" + this.b + ")";
    }
}
