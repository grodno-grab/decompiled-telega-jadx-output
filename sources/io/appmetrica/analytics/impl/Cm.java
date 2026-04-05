package io.appmetrica.analytics.impl;

/* JADX INFO: loaded from: classes4.dex */
public final class Cm {
    public final int a;

    public Cm(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof Cm) && this.a == ((Cm) obj).a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return "StartupUpdateConfig(intervalSeconds=" + this.a + ')';
    }
}
