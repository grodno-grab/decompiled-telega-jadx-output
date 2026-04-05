package ru.dahl.messenger.data.rest;

import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* JADX INFO: compiled from: ApiCallback.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class ApiCallback<T> implements Callback {
    public abstract void onError(ApiError apiError);

    public abstract void onSuccess(T t);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // retrofit2.Callback
    public void onResponse(Call<T> call, Response<T> response) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(response, "response");
        if (response.isSuccessful()) {
            Object objBody = response.body();
            if (objBody != null) {
                onSuccess(objBody);
                return;
            } else {
                onError(new ApiError(response.code(), "Response body is null", null));
                return;
            }
        }
        ErrorResponse errorBody = ApiCallbackKt.parseErrorBody(response.errorBody());
        int iCode = response.code();
        String strMessage = response.message();
        Intrinsics.checkNotNullExpressionValue(strMessage, "message(...)");
        onError(new ApiError(iCode, strMessage, errorBody));
    }

    @Override // retrofit2.Callback
    public void onFailure(Call<T> call, Throwable t) {
        ApiError apiError;
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(t, "t");
        if (t instanceof IOException) {
            apiError = new ApiError(-1, "Network Error", new ErrorResponse(false, t.getMessage(), null, null, 13, null));
        } else {
            apiError = new ApiError(-2, "Conversion Error", new ErrorResponse(false, t.getMessage(), null, null, 13, null));
        }
        onError(apiError);
    }
}
