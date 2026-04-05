package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.core.Observable;
import io.reactivex.rxjava3.core.ObservableSource;

/* JADX INFO: loaded from: classes4.dex */
abstract class AbstractObservableWithUpstream extends Observable {
    protected final ObservableSource source;

    AbstractObservableWithUpstream(ObservableSource observableSource) {
        this.source = observableSource;
    }
}
