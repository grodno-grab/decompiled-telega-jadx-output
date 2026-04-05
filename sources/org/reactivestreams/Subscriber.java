package org.reactivestreams;

/* JADX INFO: loaded from: classes4.dex */
public interface Subscriber {
    void onComplete();

    void onError(Throwable th);

    void onNext(Object obj);

    void onSubscribe(Subscription subscription);
}
