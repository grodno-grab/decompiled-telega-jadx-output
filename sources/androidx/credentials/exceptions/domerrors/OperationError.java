package androidx.credentials.exceptions.domerrors;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: OperationError.kt */
/* JADX INFO: loaded from: classes.dex */
public final class OperationError extends DomError {
    public static final Companion Companion = new Companion(null);

    /* JADX INFO: compiled from: OperationError.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public OperationError() {
        super("androidx.credentials.TYPE_OPERATION_ERROR");
    }
}
