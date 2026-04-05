package ru.dahl.messenger.data.rest;

import io.github.aakira.napier.Napier;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.ResponseBody;
import retrofit2.Call;
import ru.dahl.messenger.utils.Json;
import ru.dahl.messenger.utils.ResultCompat;

/* JADX INFO: compiled from: ApiCallback.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class ApiCallbackKt {
    public static final ErrorResponse parseErrorBody(ResponseBody responseBody) {
        ErrorResponse errorResponse = null;
        if (responseBody != null) {
            try {
                try {
                    errorResponse = (ErrorResponse) Json.INSTANCE.getGson().fromJson(responseBody.source().getBuffer().snapshot().utf8(), ErrorResponse.class);
                } catch (Exception e) {
                    Napier.e$default(Napier.INSTANCE, "Parse error response error!", e, null, 4, null);
                }
            } catch (Exception unused) {
            }
        }
        return errorResponse;
    }

    public static final <T> void enqueueWith(Call<T> call, final Function1 success, final Function1 error) {
        Intrinsics.checkNotNullParameter(call, "<this>");
        Intrinsics.checkNotNullParameter(success, "success");
        Intrinsics.checkNotNullParameter(error, "error");
        call.enqueue(new ApiCallback<T>() { // from class: ru.dahl.messenger.data.rest.ApiCallbackKt.enqueueWith.1
            @Override // ru.dahl.messenger.data.rest.ApiCallback
            public void onSuccess(T t) {
                success.invoke(t);
            }

            @Override // ru.dahl.messenger.data.rest.ApiCallback
            public void onError(ApiError error2) {
                Intrinsics.checkNotNullParameter(error2, "error");
                error.invoke(error2);
            }
        });
    }

    public static final <T> void enqueueWith(Call<T> call, final Function1 callback) {
        Intrinsics.checkNotNullParameter(call, "<this>");
        Intrinsics.checkNotNullParameter(callback, "callback");
        enqueueWith(call, new Function1() { // from class: ru.dahl.messenger.data.rest.ApiCallbackKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ApiCallbackKt.enqueueWith$lambda$1(callback, obj);
            }
        }, new Function1() { // from class: ru.dahl.messenger.data.rest.ApiCallbackKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ApiCallbackKt.enqueueWith$lambda$2(callback, (ApiError) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit enqueueWith$lambda$1(Function1 function1, Object obj) {
        function1.invoke(ResultCompat.Companion.success(obj));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit enqueueWith$lambda$2(Function1 function1, ApiError it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(ResultCompat.Companion.failure(new Throwable(it.getMessage())));
        return Unit.INSTANCE;
    }
}
