package androidx.credentials.exceptions.domerrors;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: HierarchyRequestError.kt */
/* JADX INFO: loaded from: classes.dex */
public final class HierarchyRequestError extends DomError {
    public static final Companion Companion = new Companion(null);

    /* JADX INFO: compiled from: HierarchyRequestError.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public HierarchyRequestError() {
        super("androidx.credentials.TYPE_HIERARCHY_REQUEST_ERROR");
    }
}
