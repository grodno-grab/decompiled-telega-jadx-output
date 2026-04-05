package androidx.credentials.exceptions.domerrors;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: SecurityError.kt */
/* JADX INFO: loaded from: classes.dex */
public final class SecurityError extends DomError {
    public static final Companion Companion = new Companion(null);

    /* JADX INFO: compiled from: SecurityError.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public SecurityError() {
        super("androidx.credentials.TYPE_SECURITY_ERROR");
    }
}
