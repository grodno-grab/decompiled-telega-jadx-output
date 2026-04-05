package ru.ok.android.externcalls.sdk.util;

import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers;
import io.reactivex.rxjava3.core.Single;
import io.reactivex.rxjava3.core.SingleEmitter;
import io.reactivex.rxjava3.core.SingleOnSubscribe;
import io.reactivex.rxjava3.disposables.Disposable;
import io.reactivex.rxjava3.schedulers.Schedulers;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.utils.Consumer;

/* JADX INFO: compiled from: CallsThreadUtils.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class CallsThreadUtilsKt {
    public static final Disposable executeOnIoThread(final Function0 function0, final Consumer onSuccess, final Runnable runnable) {
        Intrinsics.checkNotNullParameter(function0, "<this>");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Disposable disposableSubscribe = Single.create(new SingleOnSubscribe() { // from class: ru.ok.android.externcalls.sdk.util.CallsThreadUtilsKt$$ExternalSyntheticLambda0
            @Override // io.reactivex.rxjava3.core.SingleOnSubscribe
            public final void subscribe(SingleEmitter singleEmitter) {
                CallsThreadUtilsKt.executeOnIoThread$lambda$0(function0, singleEmitter);
            }
        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new io.reactivex.rxjava3.functions.Consumer() { // from class: ru.ok.android.externcalls.sdk.util.CallsThreadUtilsKt.executeOnIoThread.2
            @Override // io.reactivex.rxjava3.functions.Consumer
            public final void accept(Object obj) {
                onSuccess.accept(obj);
            }
        }, new io.reactivex.rxjava3.functions.Consumer() { // from class: ru.ok.android.externcalls.sdk.util.CallsThreadUtilsKt.executeOnIoThread.3
            @Override // io.reactivex.rxjava3.functions.Consumer
            public final void accept(Throwable it) {
                Intrinsics.checkNotNullParameter(it, "it");
                Runnable runnable2 = runnable;
                if (runnable2 != null) {
                    runnable2.run();
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        return disposableSubscribe;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void executeOnIoThread$lambda$0(Function0 this_executeOnIoThread, SingleEmitter e) {
        Intrinsics.checkNotNullParameter(this_executeOnIoThread, "$this_executeOnIoThread");
        Intrinsics.checkNotNullParameter(e, "e");
        try {
            e.onSuccess(this_executeOnIoThread.invoke());
        } catch (Throwable th) {
            e.onError(th);
        }
    }
}
