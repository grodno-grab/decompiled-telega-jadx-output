package ru.ok.android.externcalls.sdk.watch_together.listener.states;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MovieStates.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class MovieStates {
    private final Map states;

    public final MovieStates copy(Map states) {
        Intrinsics.checkNotNullParameter(states, "states");
        return new MovieStates(states);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof MovieStates) && Intrinsics.areEqual(this.states, ((MovieStates) obj).states);
    }

    public int hashCode() {
        return this.states.hashCode();
    }

    public String toString() {
        return "MovieStates(states=" + this.states + ")";
    }

    public MovieStates(Map states) {
        Intrinsics.checkNotNullParameter(states, "states");
        this.states = states;
    }

    public final Map getStates() {
        return this.states;
    }
}
