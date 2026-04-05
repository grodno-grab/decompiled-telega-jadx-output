package ru.ok.android.api.common;

/* JADX INFO: compiled from: RefApiValue.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class RefApiValue extends BoxedApiValue {
    private final Object value;

    public RefApiValue(Object obj) {
        this.value = obj;
    }

    protected final Object getValue() {
        return this.value;
    }

    public String toString() {
        return String.valueOf(this.value);
    }
}
