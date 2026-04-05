package ru.ok.android.webrtc.mediaadaptation;

/* JADX INFO: loaded from: classes5.dex */
public final class MediaAdaptation$NetworkState {
    public final double a;
    public final double b;

    public MediaAdaptation$NetworkState(double d, double d2) {
        this.a = d;
        this.b = d2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediaAdaptation$NetworkState)) {
            return false;
        }
        MediaAdaptation$NetworkState mediaAdaptation$NetworkState = (MediaAdaptation$NetworkState) obj;
        return Double.compare(this.a, mediaAdaptation$NetworkState.a) == 0 && Double.compare(this.b, mediaAdaptation$NetworkState.b) == 0;
    }

    public final double getLostPacketsFraction() {
        return this.b;
    }

    public final double getRoundTripTimeMs() {
        return this.a;
    }

    public int hashCode() {
        return Double.hashCode(this.b) + (Double.hashCode(this.a) * 31);
    }

    public String toString() {
        return "NetworkState(roundTripTimeMs=" + this.a + ", lostPacketsFraction=" + this.b + ")";
    }
}
