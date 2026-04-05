package androidx.credentials.exceptions.domerrors;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: NotFoundError.kt */
/* JADX INFO: loaded from: classes.dex */
public final class NotFoundError extends DomError {
    public static final Companion Companion = new Companion(null);

    /* JADX INFO: compiled from: NotFoundError.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public NotFoundError() {
        super("androidx.credentials.TYPE_NOT_FOUND_ERROR");
    }
}
