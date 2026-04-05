package ru.ok.tracer.base.inject;

import javax.inject.Provider;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProviderUtils.kt */
/* JADX INFO: loaded from: classes5.dex */
final class SimpleProvider implements Provider {
    private final Object value;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof SimpleProvider) && Intrinsics.areEqual(this.value, ((SimpleProvider) obj).value);
    }

    public int hashCode() {
        Object obj = this.value;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public String toString() {
        return "SimpleProvider(value=" + this.value + ')';
    }

    public SimpleProvider(Object obj) {
        this.value = obj;
    }

    @Override // javax.inject.Provider
    public Object get() {
        return this.value;
    }
}
