package ru.ok.android.commons.util;

import java.util.NoSuchElementException;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public final class Optional {
    private static final Optional EMPTY = new Optional(null);
    private final Object value;

    public Optional(Object obj) {
        this.value = obj;
    }

    public static Optional of(Object obj) {
        Objects.requireNonNull(obj);
        return new Optional(obj);
    }

    public static Optional empty() {
        return EMPTY;
    }

    public boolean isPresent() {
        return this.value != null;
    }

    public Object get() {
        Object obj = this.value;
        if (obj != null) {
            return obj;
        }
        throw new NoSuchElementException();
    }

    public boolean equals(Object obj) {
        return (obj instanceof Optional) && equals((Optional) obj);
    }

    public boolean equals(Optional optional) {
        return optional == this || (optional != null && Objects.equals(this.value, optional.value));
    }

    public int hashCode() {
        return Objects.hashCode(this.value);
    }

    public String toString() {
        Object obj = this.value;
        return obj != null ? String.format("Optional[%s]", obj) : "Optional.empty";
    }
}
