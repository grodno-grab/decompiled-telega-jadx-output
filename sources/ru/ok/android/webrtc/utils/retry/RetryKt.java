package ru.ok.android.webrtc.utils.retry;

import io.reactivex.rxjava3.core.Observable;
import io.reactivex.rxjava3.core.ObservableSource;
import io.reactivex.rxjava3.core.Scheduler;
import io.reactivex.rxjava3.core.Single;
import io.reactivex.rxjava3.functions.Function;
import io.reactivex.rxjava3.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import okcalls.d3;
import okcalls.x2;
import okcalls.y2;
import okcalls.z2;

/* JADX INFO: loaded from: classes5.dex */
public abstract class RetryKt {
    public static final ObservableSource a(Function1 filter, Backoff backoff, Function2 doOnRetry, Scheduler intervalScheduler, Function1 doOnAbort, Observable attempts) {
        Intrinsics.checkNotNullParameter(filter, "$filter");
        Intrinsics.checkNotNullParameter(backoff, "$backoff");
        Intrinsics.checkNotNullParameter(doOnRetry, "$doOnRetry");
        Intrinsics.checkNotNullParameter(intervalScheduler, "$intervalScheduler");
        Intrinsics.checkNotNullParameter(doOnAbort, "$doOnAbort");
        Intrinsics.checkNotNullParameter(attempts, "attempts");
        return attempts.flatMap(new d3(filter, backoff, doOnRetry, intervalScheduler, doOnAbort));
    }

    public static final Single retryWithBackoff(Single single, Backoff backoff, Function1 filter, Function2 doOnRetry, Function1 doOnAbort, Scheduler intervalScheduler) {
        Intrinsics.checkNotNullParameter(single, "<this>");
        Intrinsics.checkNotNullParameter(backoff, "backoff");
        Intrinsics.checkNotNullParameter(filter, "filter");
        Intrinsics.checkNotNullParameter(doOnRetry, "doOnRetry");
        Intrinsics.checkNotNullParameter(doOnAbort, "doOnAbort");
        Intrinsics.checkNotNullParameter(intervalScheduler, "intervalScheduler");
        Observable observable = single.toObservable();
        Intrinsics.checkNotNullExpressionValue(observable, "toObservable(...)");
        Single singleSingleOrError = retryWithBackoff(observable, backoff, filter, doOnRetry, doOnAbort, intervalScheduler).singleOrError();
        Intrinsics.checkNotNullExpressionValue(singleSingleOrError, "singleOrError(...)");
        return singleSingleOrError;
    }

    public static /* synthetic */ Single retryWithBackoff$default(Single single, Backoff backoff, Function1 function1, Function2 function2, Function1 function12, Scheduler scheduler, int i, Object obj) {
        if ((i & 2) != 0) {
            function1 = x2.a;
        }
        Function1 function13 = function1;
        if ((i & 4) != 0) {
            function2 = y2.a;
        }
        Function2 function22 = function2;
        if ((i & 8) != 0) {
            function12 = z2.a;
        }
        Function1 function14 = function12;
        if ((i & 16) != 0) {
            scheduler = Schedulers.computation();
            Intrinsics.checkNotNullExpressionValue(scheduler, "computation(...)");
        }
        return retryWithBackoff(single, backoff, function13, function22, function14, scheduler);
    }

    public static final Observable retryWithBackoff(Observable observable, final Backoff backoff, final Function1 filter, final Function2 doOnRetry, final Function1 doOnAbort, final Scheduler intervalScheduler) {
        Intrinsics.checkNotNullParameter(observable, "<this>");
        Intrinsics.checkNotNullParameter(backoff, "backoff");
        Intrinsics.checkNotNullParameter(filter, "filter");
        Intrinsics.checkNotNullParameter(doOnRetry, "doOnRetry");
        Intrinsics.checkNotNullParameter(doOnAbort, "doOnAbort");
        Intrinsics.checkNotNullParameter(intervalScheduler, "intervalScheduler");
        Observable observableRetryWhen = observable.retryWhen(new Function() { // from class: ru.ok.android.webrtc.utils.retry.RetryKt$$ExternalSyntheticLambda0
            @Override // io.reactivex.rxjava3.functions.Function
            public final Object apply(Object obj) {
                return RetryKt.a(filter, backoff, doOnRetry, intervalScheduler, doOnAbort, (Observable) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableRetryWhen, "retryWhen(...)");
        return observableRetryWhen;
    }
}
