package ru.ok.android.webrtc.utils.time;

import io.reactivex.rxjava3.core.Single;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import okcalls.n3;
import okcalls.o3;

/* JADX INFO: loaded from: classes5.dex */
public abstract class TimeProviderExtKt {
    public static final Single measureExecutionTime(Single single, TimeProvider timeProvider, Function1 onTimeMeasured) {
        Intrinsics.checkNotNullParameter(single, "<this>");
        Intrinsics.checkNotNullParameter(timeProvider, "timeProvider");
        Intrinsics.checkNotNullParameter(onTimeMeasured, "onTimeMeasured");
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        Single singleDoOnSuccess = single.doOnSubscribe(new n3(ref$ObjectRef, timeProvider)).doOnSuccess(new o3(ref$ObjectRef, onTimeMeasured, timeProvider));
        Intrinsics.checkNotNullExpressionValue(singleDoOnSuccess, "doOnSuccess(...)");
        return singleDoOnSuccess;
    }

    public static final TimeProvider newInstance() {
        return new TimeProviderImpl();
    }

    public static final void setServerTime(TimeProvider timeProvider, long j) {
        Intrinsics.checkNotNullParameter(timeProvider, "<this>");
        if (timeProvider instanceof TimeProviderImpl) {
            ((TimeProviderImpl) timeProvider).setServerTime(j);
        }
    }
}
