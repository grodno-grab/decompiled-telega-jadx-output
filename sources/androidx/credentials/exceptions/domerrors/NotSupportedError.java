package androidx.credentials.exceptions.domerrors;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: NotSupportedError.kt */
/* JADX INFO: loaded from: classes.dex */
public final class NotSupportedError extends DomError {
    public static final Companion Companion = new Companion(null);

    /* JADX INFO: compiled from: NotSupportedError.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public NotSupportedError() {
        super("androidx.credentials.TYPE_NOT_SUPPORTED_ERROR");
    }
}
