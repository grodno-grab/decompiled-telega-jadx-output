package androidx.credentials.exceptions.domerrors;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ConstraintError.kt */
/* JADX INFO: loaded from: classes.dex */
public final class ConstraintError extends DomError {
    public static final Companion Companion = new Companion(null);

    /* JADX INFO: compiled from: ConstraintError.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public ConstraintError() {
        super("androidx.credentials.TYPE_CONSTRAINT_ERROR");
    }
}
