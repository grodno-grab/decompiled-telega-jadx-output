package ru.ok.android.externcalls.analytics.internal.upload;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.api.core.ApiInvocationException;

/* JADX INFO: compiled from: UploadException.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class UploadException extends Throwable {
    private static final Companion Companion = new Companion(null);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UploadException(String apiMethod, ApiInvocationException cause) {
        super(Companion.getApiInvocationErrorMessage(apiMethod, cause), cause);
        Intrinsics.checkNotNullParameter(apiMethod, "apiMethod");
        Intrinsics.checkNotNullParameter(cause, "cause");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UploadException(String apiMethod, Throwable cause) {
        super(Companion.getErrorMessage(apiMethod, cause), cause);
        Intrinsics.checkNotNullParameter(apiMethod, "apiMethod");
        Intrinsics.checkNotNullParameter(cause, "cause");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UploadException(Throwable cause) {
        super(cause);
        Intrinsics.checkNotNullParameter(cause, "cause");
    }

    /* JADX INFO: compiled from: UploadException.kt */
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final String getApiInvocationErrorMessage(String apiMethod, ApiInvocationException error) {
            Intrinsics.checkNotNullParameter(apiMethod, "apiMethod");
            Intrinsics.checkNotNullParameter(error, "error");
            return "Error executing API method " + apiMethod + ": code=" + error.getErrorCode() + ", message=" + error.getErrorMessage();
        }

        public final String getErrorMessage(String apiMethod, Throwable error) {
            Intrinsics.checkNotNullParameter(apiMethod, "apiMethod");
            Intrinsics.checkNotNullParameter(error, "error");
            return "Error executing API method " + apiMethod + ": " + error.getMessage();
        }
    }
}
