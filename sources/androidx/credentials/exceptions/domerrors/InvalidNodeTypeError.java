package androidx.credentials.exceptions.domerrors;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: InvalidNodeTypeError.kt */
/* JADX INFO: loaded from: classes.dex */
public final class InvalidNodeTypeError extends DomError {
    public static final Companion Companion = new Companion(null);

    /* JADX INFO: compiled from: InvalidNodeTypeError.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public InvalidNodeTypeError() {
        super("androidx.credentials.TYPE_INVALID_NODE_TYPE_ERROR");
    }
}
