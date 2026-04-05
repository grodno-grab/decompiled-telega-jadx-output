package androidx.credentials.exceptions.domerrors;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: NoModificationAllowedError.kt */
/* JADX INFO: loaded from: classes.dex */
public final class NoModificationAllowedError extends DomError {
    public static final Companion Companion = new Companion(null);

    /* JADX INFO: compiled from: NoModificationAllowedError.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public NoModificationAllowedError() {
        super("androidx.credentials.TYPE_NO_MODIFICATION_ALLOWED_ERROR");
    }
}
