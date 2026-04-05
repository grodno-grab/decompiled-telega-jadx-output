package androidx.credentials.exceptions.domerrors;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: TimeoutError.kt */
/* JADX INFO: loaded from: classes.dex */
public final class TimeoutError extends DomError {
    public static final Companion Companion = new Companion(null);

    /* JADX INFO: compiled from: TimeoutError.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public TimeoutError() {
        super("androidx.credentials.TYPE_TIMEOUT_ERROR");
    }
}
