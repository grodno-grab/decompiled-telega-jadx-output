package ru.ok.android.webrtc;

/* JADX INFO: loaded from: classes5.dex */
public final class CallFlags {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;

    public CallFlags(boolean z, boolean z2, boolean z3, boolean z4) {
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CallFlags)) {
            return false;
        }
        CallFlags callFlags = (CallFlags) obj;
        return this.a == callFlags.a && this.b == callFlags.b && this.c == callFlags.c && this.d == callFlags.d;
    }

    public final boolean getForceRelayPolicy() {
        return this.c;
    }

    public final boolean getInitialVideoEnabled() {
        return this.b;
    }

    public final boolean getStartedAsP2P() {
        return this.a;
    }

    public int hashCode() {
        return Boolean.hashCode(this.d) + okcalls.n.a(this.c, okcalls.n.a(this.b, Boolean.hashCode(this.a) * 31, 31), 31);
    }

    public final boolean isSessionStateEnabled() {
        return this.d;
    }

    public String toString() {
        return "CallFlags(startedAsP2P=" + this.a + ", initialVideoEnabled=" + this.b + ", forceRelayPolicy=" + this.c + ", isSessionStateEnabled=" + this.d + ")";
    }
}
