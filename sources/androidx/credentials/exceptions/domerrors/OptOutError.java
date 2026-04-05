package androidx.credentials.exceptions.domerrors;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: OptOutError.kt */
/* JADX INFO: loaded from: classes.dex */
public final class OptOutError extends DomError {
    public static final Companion Companion = new Companion(null);

    /* JADX INFO: compiled from: OptOutError.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public OptOutError() {
        super("androidx.credentials.TYPE_OPT_OUT_ERROR");
    }
}
