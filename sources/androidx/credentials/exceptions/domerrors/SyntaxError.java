package androidx.credentials.exceptions.domerrors;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: SyntaxError.kt */
/* JADX INFO: loaded from: classes.dex */
public final class SyntaxError extends DomError {
    public static final Companion Companion = new Companion(null);

    /* JADX INFO: compiled from: SyntaxError.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public SyntaxError() {
        super("androidx.credentials.TYPE_SYNTAX_ERROR");
    }
}
