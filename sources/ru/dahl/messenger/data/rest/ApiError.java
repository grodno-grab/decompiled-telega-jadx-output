package ru.dahl.messenger.data.rest;

import java.io.IOException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.HttpException;
import retrofit2.Response;

/* JADX INFO: compiled from: ApiError.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class ApiError {
    public static final int CODE_CONVERSION_ERROR = -2;
    public static final int CODE_NETWORK_ERROR = -1;
    public static final Companion Companion = new Companion(null);
    private final ErrorResponse errorResponse;
    private final String message;
    private final int statusCode;

    public static /* synthetic */ ApiError copy$default(ApiError apiError, int i, String str, ErrorResponse errorResponse, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = apiError.statusCode;
        }
        if ((i2 & 2) != 0) {
            str = apiError.message;
        }
        if ((i2 & 4) != 0) {
            errorResponse = apiError.errorResponse;
        }
        return apiError.copy(i, str, errorResponse);
    }

    public final int component1() {
        return this.statusCode;
    }

    public final String component2() {
        return this.message;
    }

    public final ErrorResponse component3() {
        return this.errorResponse;
    }

    public final ApiError copy(int i, String message, ErrorResponse errorResponse) {
        Intrinsics.checkNotNullParameter(message, "message");
        return new ApiError(i, message, errorResponse);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ApiError)) {
            return false;
        }
        ApiError apiError = (ApiError) obj;
        return this.statusCode == apiError.statusCode && Intrinsics.areEqual(this.message, apiError.message) && Intrinsics.areEqual(this.errorResponse, apiError.errorResponse);
    }

    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.statusCode) * 31) + this.message.hashCode()) * 31;
        ErrorResponse errorResponse = this.errorResponse;
        return iHashCode + (errorResponse == null ? 0 : errorResponse.hashCode());
    }

    public String toString() {
        return "ApiError(statusCode=" + this.statusCode + ", message=" + this.message + ", errorResponse=" + this.errorResponse + ")";
    }

    public ApiError(int i, String message, ErrorResponse errorResponse) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.statusCode = i;
        this.message = message;
        this.errorResponse = errorResponse;
    }

    public /* synthetic */ ApiError(int i, String str, ErrorResponse errorResponse, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(i, str, (i2 & 4) != 0 ? null : errorResponse);
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public final String getMessage() {
        return this.message;
    }

    public final ErrorResponse getErrorResponse() {
        return this.errorResponse;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ApiError(Throwable throwable) {
        int iCode;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        if (throwable instanceof HttpException) {
            iCode = ((HttpException) throwable).code();
        } else {
            iCode = throwable instanceof IOException ? -1 : -2;
        }
        String message = throwable.getMessage();
        message = message == null ? "Error occurred" : message;
        ErrorResponse errorBody = null;
        if (throwable instanceof HttpException) {
            Response response = ((HttpException) throwable).response();
            errorBody = ApiCallbackKt.parseErrorBody(response != null ? response.errorBody() : null);
        }
        this(iCode, message, errorBody);
    }

    public final boolean isNetworkError() {
        return this.statusCode == -1;
    }

    public final boolean isConversionError() {
        return this.statusCode == -2;
    }

    public final String getDisplayMessage() {
        String message;
        ErrorResponse errorResponse = this.errorResponse;
        return (errorResponse == null || (message = errorResponse.getMessage()) == null) ? this.message : message;
    }

    /* JADX INFO: compiled from: ApiError.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
