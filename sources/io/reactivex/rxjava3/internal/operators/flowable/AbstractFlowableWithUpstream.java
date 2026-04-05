package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.core.Flowable;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
abstract class AbstractFlowableWithUpstream extends Flowable {
    protected final Flowable source;

    AbstractFlowableWithUpstream(Flowable flowable) {
        Objects.requireNonNull(flowable, "source is null");
        this.source = flowable;
    }
}
