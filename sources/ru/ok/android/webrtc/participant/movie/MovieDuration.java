package ru.ok.android.webrtc.participant.movie;

import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public abstract class MovieDuration {

    public static final class Undefined extends MovieDuration {
        public static final Undefined INSTANCE = new Undefined();

        public Undefined() {
            super(null);
        }
    }

    public static final class Value extends MovieDuration {
        public final long a;
        public final TimeUnit b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Value(long j, TimeUnit timeUnit) {
            super(null);
            Intrinsics.checkNotNullParameter(timeUnit, "timeUnit");
            this.a = j;
            this.b = timeUnit;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Value)) {
                return false;
            }
            Value value = (Value) obj;
            return this.a == value.a && this.b == value.b;
        }

        public int hashCode() {
            return this.b.hashCode() + (Long.hashCode(this.a) * 31);
        }

        public String toString() {
            return "Value(value=" + this.a + ", timeUnit=" + this.b + ")";
        }
    }

    public MovieDuration(DefaultConstructorMarker defaultConstructorMarker) {
    }
}
