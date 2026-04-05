package androidx.credentials.exceptions.domerrors;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: UnknownError.kt */
/* JADX INFO: loaded from: classes.dex */
public final class UnknownError extends DomError {
    public static final Companion Companion = new Companion(null);

    /* JADX INFO: compiled from: UnknownError.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public UnknownError() {
        super("androidx.credentials.TYPE_UNKNOWN_ERROR");
    }
}
