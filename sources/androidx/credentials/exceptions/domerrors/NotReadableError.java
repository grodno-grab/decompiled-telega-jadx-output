package androidx.credentials.exceptions.domerrors;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: NotReadableError.kt */
/* JADX INFO: loaded from: classes.dex */
public final class NotReadableError extends DomError {
    public static final Companion Companion = new Companion(null);

    /* JADX INFO: compiled from: NotReadableError.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public NotReadableError() {
        super("androidx.credentials.TYPE_NOT_READABLE_ERROR");
    }
}
