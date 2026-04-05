package androidx.credentials.exceptions.domerrors;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: TransactionInactiveError.kt */
/* JADX INFO: loaded from: classes.dex */
public final class TransactionInactiveError extends DomError {
    public static final Companion Companion = new Companion(null);

    /* JADX INFO: compiled from: TransactionInactiveError.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public TransactionInactiveError() {
        super("androidx.credentials.TYPE_TRANSACTION_INACTIVE_ERROR");
    }
}
