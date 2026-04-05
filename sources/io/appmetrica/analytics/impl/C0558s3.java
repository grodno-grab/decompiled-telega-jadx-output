package io.appmetrica.analytics.impl;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.s3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0558s3 implements Q7 {
    public final C0533r3 a;
    public final List b;

    public C0558s3(C0533r3 c0533r3, List<C0533r3> list) {
        this.a = c0533r3;
        this.b = list;
    }

    public final C0558s3 a(C0533r3 c0533r3, List<C0533r3> list) {
        return new C0558s3(c0533r3, list);
    }

    @Override // io.appmetrica.analytics.impl.Q7
    public final Object b() {
        return this.a;
    }

    public final C0533r3 c() {
        return this.a;
    }

    public final List<C0533r3> d() {
        return this.b;
    }

    public final C0533r3 e() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0558s3)) {
            return false;
        }
        C0558s3 c0558s3 = (C0558s3) obj;
        return Intrinsics.areEqual(this.a, c0558s3.a) && Intrinsics.areEqual(this.b, c0558s3.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "ClidsInfo(chosen=" + this.a + ", candidates=" + this.b + ')';
    }

    public static C0558s3 a(C0558s3 c0558s3, C0533r3 c0533r3, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            c0533r3 = c0558s3.a;
        }
        if ((i & 2) != 0) {
            list = c0558s3.b;
        }
        c0558s3.getClass();
        return new C0558s3(c0533r3, list);
    }

    @Override // io.appmetrica.analytics.impl.Q7
    public final List<C0533r3> a() {
        return this.b;
    }
}
