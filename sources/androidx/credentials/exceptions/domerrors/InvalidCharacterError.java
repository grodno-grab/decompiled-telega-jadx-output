package androidx.credentials.exceptions.domerrors;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: InvalidCharacterError.kt */
/* JADX INFO: loaded from: classes.dex */
public final class InvalidCharacterError extends DomError {
    public static final Companion Companion = new Companion(null);

    /* JADX INFO: compiled from: InvalidCharacterError.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public InvalidCharacterError() {
        super("androidx.credentials.TYPE_INVALID_CHARACTER_ERROR");
    }
}
