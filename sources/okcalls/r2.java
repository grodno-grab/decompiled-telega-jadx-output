package okcalls;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.mediaadaptation.MediaAdaptation$NetworkCondition;
import ru.ok.android.webrtc.mediaadaptation.MediaAdaptation$NetworkState;

/* JADX INFO: loaded from: classes4.dex */
public final class r2 {
    public final MediaAdaptation$NetworkCondition a;
    public final MediaAdaptation$NetworkState b;
    public final boolean c;

    public r2(MediaAdaptation$NetworkCondition condition, MediaAdaptation$NetworkState state, boolean z) {
        Intrinsics.checkNotNullParameter(condition, "condition");
        Intrinsics.checkNotNullParameter(state, "state");
        this.a = condition;
        this.b = state;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r2)) {
            return false;
        }
        r2 r2Var = (r2) obj;
        return this.a == r2Var.a && Intrinsics.areEqual(this.b, r2Var.b) && this.c == r2Var.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "NetworkParameters(condition=" + this.a + ", state=" + this.b + ", preferHardwareVPX=" + this.c + ")";
    }
}
