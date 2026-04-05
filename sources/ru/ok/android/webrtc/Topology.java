package ru.ok.android.webrtc;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: Topology.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class Topology {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ Topology[] $VALUES;
    public static final Companion Companion;
    public static final Topology DUMMY = new Topology("DUMMY", 0);
    public static final Topology DIRECT = new Topology("DIRECT", 1);
    public static final Topology SERVER = new Topology("SERVER", 2);

    private static final /* synthetic */ Topology[] $values() {
        return new Topology[]{DUMMY, DIRECT, SERVER};
    }

    public static final Topology of(String str) {
        return Companion.of(str);
    }

    public static Topology valueOf(String str) {
        return (Topology) Enum.valueOf(Topology.class, str);
    }

    public static Topology[] values() {
        return (Topology[]) $VALUES.clone();
    }

    private Topology(String str, int i) {
    }

    static {
        Topology[] topologyArr$values = $values();
        $VALUES = topologyArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(topologyArr$values);
        Companion = new Companion(null);
    }

    /* JADX INFO: compiled from: Topology.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Topology of(String value) {
            Intrinsics.checkNotNullParameter(value, "value");
            return Intrinsics.areEqual(value, "DIRECT") ? Topology.DIRECT : Intrinsics.areEqual(value, "SERVER") ? Topology.SERVER : Topology.DUMMY;
        }
    }
}
