package androidx.credentials.exceptions.domerrors;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: EncodingError.kt */
/* JADX INFO: loaded from: classes.dex */
public final class EncodingError extends DomError {
    public static final Companion Companion = new Companion(null);

    /* JADX INFO: compiled from: EncodingError.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public EncodingError() {
        super("androidx.credentials.TYPE_ENCODING_ERROR");
    }
}
