package androidx.credentials.exceptions.domerrors;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: WrongDocumentError.kt */
/* JADX INFO: loaded from: classes.dex */
public final class WrongDocumentError extends DomError {
    public static final Companion Companion = new Companion(null);

    /* JADX INFO: compiled from: WrongDocumentError.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public WrongDocumentError() {
        super("androidx.credentials.TYPE_WRONG_DOCUMENT_ERROR");
    }
}
