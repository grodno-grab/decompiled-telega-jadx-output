package androidx.credentials.exceptions.domerrors;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: NetworkError.kt */
/* JADX INFO: loaded from: classes.dex */
public final class NetworkError extends DomError {
    public static final Companion Companion = new Companion(null);

    /* JADX INFO: compiled from: NetworkError.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public NetworkError() {
        super("androidx.credentials.TYPE_NETWORK_ERROR");
    }
}
