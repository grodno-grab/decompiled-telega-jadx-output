package ru.ok.android.webrtc.participant.media;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class MuteState {
    public final MuteEvent a;
    public final boolean b;

    public MuteState(MuteEvent muteEvent, boolean z) {
        Intrinsics.checkNotNullParameter(muteEvent, "muteEvent");
        this.a = muteEvent;
        this.b = z;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MuteState)) {
            return false;
        }
        MuteState muteState = (MuteState) obj;
        return Intrinsics.areEqual(this.a, muteState.a) && this.b == muteState.b;
    }

    public final MuteEvent getMuteEvent() {
        return this.a;
    }

    public int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final boolean isForAll() {
        return this.b;
    }

    public String toString() {
        return "MuteState(muteEvent=" + this.a + ", isForAll=" + this.b + ")";
    }
}
