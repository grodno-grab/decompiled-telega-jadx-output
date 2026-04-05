package ru.ok.android.webrtc.watch_together;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class MovieStateUpdates {
    public final List a;

    public MovieStateUpdates(List updates) {
        Intrinsics.checkNotNullParameter(updates, "updates");
        this.a = updates;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof MovieStateUpdates) && Intrinsics.areEqual(this.a, ((MovieStateUpdates) obj).a);
    }

    public final List getUpdates() {
        return this.a;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public String toString() {
        return "MovieStateUpdates(updates=" + this.a + ")";
    }
}
