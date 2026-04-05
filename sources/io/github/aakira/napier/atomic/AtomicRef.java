package io.github.aakira.napier.atomic;

/* JADX INFO: compiled from: AtomicRef.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class AtomicRef {
    private Object value;

    public AtomicRef(Object obj) {
        this.value = obj;
    }

    public final Object getValue() {
        return this.value;
    }

    public final void setValue(Object obj) {
        this.value = obj;
    }
}
