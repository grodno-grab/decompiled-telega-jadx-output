package okcalls;

import kotlin.jvm.internal.Intrinsics;
import org.webrtc.IceCandidate;

/* JADX INFO: loaded from: classes4.dex */
public final class h1 {
    public final IceCandidate a;
    public final IceCandidate b;

    public h1(IceCandidate iceCandidate, IceCandidate iceCandidate2) {
        this.a = iceCandidate;
        this.b = iceCandidate2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h1)) {
            return false;
        }
        h1 h1Var = (h1) obj;
        return Intrinsics.areEqual(this.a, h1Var.a) && Intrinsics.areEqual(this.b, h1Var.b);
    }

    public final int hashCode() {
        IceCandidate iceCandidate = this.a;
        int iHashCode = (iceCandidate == null ? 0 : iceCandidate.hashCode()) * 31;
        IceCandidate iceCandidate2 = this.b;
        return iHashCode + (iceCandidate2 != null ? iceCandidate2.hashCode() : 0);
    }

    public final String toString() {
        return "[local=" + this.a + ",remote=" + this.b + "]";
    }
}
