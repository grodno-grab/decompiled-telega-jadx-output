package kotlin.jvm.internal;

import kotlin.collections.FloatIterator;

/* JADX INFO: compiled from: ArrayIterators.kt */
/* JADX INFO: loaded from: classes4.dex */
public abstract class ArrayIteratorsKt {
    public static final FloatIterator iterator(float[] array) {
        Intrinsics.checkNotNullParameter(array, "array");
        return new ArrayFloatIterator(array);
    }
}
