package io.reactivex.rxjava3.operators;

/* JADX INFO: loaded from: classes4.dex */
public interface SimpleQueue {
    void clear();

    boolean isEmpty();

    boolean offer(Object obj);

    Object poll();
}
