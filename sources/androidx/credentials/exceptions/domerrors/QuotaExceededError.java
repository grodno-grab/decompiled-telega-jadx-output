package androidx.credentials.exceptions.domerrors;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: QuotaExceededError.kt */
/* JADX INFO: loaded from: classes.dex */
public final class QuotaExceededError extends DomError {
    public static final Companion Companion = new Companion(null);

    /* JADX INFO: compiled from: QuotaExceededError.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public QuotaExceededError() {
        super("androidx.credentials.TYPE_QUOTA_EXCEEDED_ERROR");
    }
}
