package ru.ok.android.webrtc.mediaadaptation;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.PeerVideoSettings;

/* JADX INFO: loaded from: classes5.dex */
public final class MediaAdaptation$NetworkConditionChange {
    public final MediaAdaptation$NetworkCondition a;
    public final MediaAdaptation$NetworkState b;
    public final PeerVideoSettings c;
    public final boolean d;

    public MediaAdaptation$NetworkConditionChange(MediaAdaptation$NetworkCondition condition, MediaAdaptation$NetworkState state, PeerVideoSettings peerVideoSettings, boolean z) {
        Intrinsics.checkNotNullParameter(condition, "condition");
        Intrinsics.checkNotNullParameter(state, "state");
        this.a = condition;
        this.b = state;
        this.c = peerVideoSettings;
        this.d = z;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediaAdaptation$NetworkConditionChange)) {
            return false;
        }
        MediaAdaptation$NetworkConditionChange mediaAdaptation$NetworkConditionChange = (MediaAdaptation$NetworkConditionChange) obj;
        return this.a == mediaAdaptation$NetworkConditionChange.a && Intrinsics.areEqual(this.b, mediaAdaptation$NetworkConditionChange.b) && Intrinsics.areEqual(this.c, mediaAdaptation$NetworkConditionChange.c) && this.d == mediaAdaptation$NetworkConditionChange.d;
    }

    public final MediaAdaptation$NetworkCondition getCondition() {
        return this.a;
    }

    public final boolean getPreferHardwarePVXEncoder() {
        return this.d;
    }

    public final MediaAdaptation$NetworkState getState() {
        return this.b;
    }

    public final PeerVideoSettings getSuggestedVideoSettings() {
        return this.c;
    }

    public int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        PeerVideoSettings peerVideoSettings = this.c;
        return Boolean.hashCode(this.d) + ((iHashCode + (peerVideoSettings == null ? 0 : peerVideoSettings.hashCode())) * 31);
    }

    public String toString() {
        return "NetworkConditionChange(condition=" + this.a + ", state=" + this.b + ", suggestedVideoSettings=" + this.c + ", preferHardwarePVXEncoder=" + this.d + ")";
    }
}
