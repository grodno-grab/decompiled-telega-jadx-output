package io.appmetrica.analytics.impl;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.yd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC0718yd extends Xe implements InterfaceC0626ul {
    public AbstractC0718yd(Ha ha, String str) {
        super(ha, str);
    }

    public final String c(String str, String str2) {
        return this.a.getString(f(str), str2);
    }

    public final InterfaceC0626ul d(String str, String str2) {
        return (InterfaceC0626ul) b(f(str), str2);
    }

    public final boolean e(String str) {
        return this.a.a(f(str));
    }

    public abstract String f(String str);

    public InterfaceC0626ul g(String str) {
        return (InterfaceC0626ul) d(f(str));
    }

    public AbstractC0718yd(Ha ha) {
        this(ha, null);
    }

    public final InterfaceC0626ul d(String str, int i) {
        return (InterfaceC0626ul) b(f(str), i);
    }

    public final int c(String str, int i) {
        return this.a.getInt(f(str), i);
    }

    public final InterfaceC0626ul d(String str, long j) {
        return (InterfaceC0626ul) b(f(str), j);
    }

    public final InterfaceC0626ul d(String str, boolean z) {
        return (InterfaceC0626ul) b(f(str), z);
    }

    public final long c(String str, long j) {
        return this.a.getLong(f(str), j);
    }

    public final boolean c(String str, boolean z) {
        return this.a.getBoolean(f(str), z);
    }
}
