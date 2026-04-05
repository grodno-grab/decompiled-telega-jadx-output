package ru.dahl.messenger.utils;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ResultCompat.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class ResultCompat<T> {
    public static final Companion Companion = new Companion(null);
    private final Object result;

    public ResultCompat(Object obj) {
        this.result = obj;
    }

    /* JADX INFO: renamed from: getResult-d1pmJ48, reason: not valid java name */
    public final Object m18302getResultd1pmJ48() {
        return this.result;
    }

    /* JADX INFO: compiled from: ResultCompat.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final <T> ResultCompat<T> success(T t) {
            return new ResultCompat<>(Result.m829constructorimpl(t));
        }

        public final <T> ResultCompat<T> failure(Throwable throwable) {
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            Result.Companion companion = Result.Companion;
            return new ResultCompat<>(Result.m829constructorimpl(ResultKt.createFailure(throwable)));
        }
    }

    public final boolean isSuccess() {
        return Result.m834isSuccessimpl(this.result);
    }

    public final boolean isFailure() {
        return Result.m833isFailureimpl(this.result);
    }

    public final T getOrNull() {
        T t = (T) this.result;
        if (Result.m833isFailureimpl(t)) {
            return null;
        }
        return t;
    }

    public final Throwable exceptionOrNull() {
        return Result.m831exceptionOrNullimpl(this.result);
    }

    public String toString() {
        if (isSuccess()) {
            return "ResultCompat(value = " + getOrNull() + ")";
        }
        Throwable thExceptionOrNull = exceptionOrNull();
        return "ResultCompat(error = " + (thExceptionOrNull != null ? thExceptionOrNull.getMessage() : null) + ")";
    }
}
