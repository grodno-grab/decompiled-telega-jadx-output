package ru.ok.android.externcalls.sdk.id.local;

import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: LocalParticipantId.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class LocalParticipantId {
    public static final Companion Companion = new Companion(null);
    private static final AtomicInteger sequence = new AtomicInteger(0);
    private final int id;

    public /* synthetic */ LocalParticipantId(int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(i);
    }

    public static final LocalParticipantId nextId() {
        return Companion.nextId();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LocalParticipantId) && this.id == ((LocalParticipantId) obj).id;
    }

    public int hashCode() {
        return Integer.hashCode(this.id);
    }

    public String toString() {
        return "LocalParticipantId(id=" + this.id + ")";
    }

    private LocalParticipantId(int i) {
        this.id = i;
    }

    /* JADX INFO: compiled from: LocalParticipantId.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final LocalParticipantId nextId() {
            return new LocalParticipantId(LocalParticipantId.sequence.getAndIncrement(), null);
        }
    }
}
