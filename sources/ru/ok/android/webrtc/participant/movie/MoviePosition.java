package ru.ok.android.webrtc.participant.movie;

import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public abstract class MoviePosition {

    public static final class Defined extends MoviePosition {
        public final long a;
        public final TimeUnit b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Defined(long j, TimeUnit timeUnit) {
            super(null);
            Intrinsics.checkNotNullParameter(timeUnit, "timeUnit");
            this.a = j;
            this.b = timeUnit;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Defined)) {
                return false;
            }
            Defined defined = (Defined) obj;
            return this.a == defined.a && this.b == defined.b;
        }

        public int hashCode() {
            return this.b.hashCode() + (Long.hashCode(this.a) * 31);
        }

        public String toString() {
            return "Defined(position=" + this.a + ", timeUnit=" + this.b + ")";
        }
    }

    public static final class Undefined extends MoviePosition {
        public static final Undefined INSTANCE = new Undefined();

        public Undefined() {
            super(null);
        }
    }

    public MoviePosition(DefaultConstructorMarker defaultConstructorMarker) {
    }
}
