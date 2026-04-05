package io.reactivex.rxjava3.core;

import io.reactivex.rxjava3.functions.Cancellable;

/* JADX INFO: loaded from: classes4.dex */
public interface SingleEmitter {
    boolean isDisposed();

    void onError(Throwable th);

    void onSuccess(Object obj);

    void setCancellable(Cancellable cancellable);

    boolean tryOnError(Throwable th);
}
