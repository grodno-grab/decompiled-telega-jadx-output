package ru.ok.android.externcalls.sdk.rate.connection;

import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CandidateTypeHintConfig.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class CandidateTypeHintConfig {
    public static final Companion Companion = new Companion(null);
    private final Map limits;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof CandidateTypeHintConfig) && Intrinsics.areEqual(this.limits, ((CandidateTypeHintConfig) obj).limits);
    }

    public int hashCode() {
        return this.limits.hashCode();
    }

    public String toString() {
        return "CandidateTypeHintConfig(limits=" + this.limits + ")";
    }

    public CandidateTypeHintConfig(Map limits) {
        Intrinsics.checkNotNullParameter(limits, "limits");
        this.limits = limits;
    }

    public /* synthetic */ CandidateTypeHintConfig(Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? MapsKt.emptyMap() : map);
    }

    public final Map getLimits() {
        return this.limits;
    }

    public final boolean isNotEmpty() {
        return !this.limits.isEmpty();
    }

    public final boolean isEmpty() {
        return this.limits.isEmpty();
    }

    /* JADX INFO: compiled from: CandidateTypeHintConfig.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
