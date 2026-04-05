package io.appmetrica.analytics.impl;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.r3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0533r3 implements T7 {
    public final Map a;
    public final S7 b;

    public C0533r3(Map<String, String> map, S7 s7) {
        this.a = map;
        this.b = s7;
    }

    public final C0533r3 a(Map<String, String> map, S7 s7) {
        return new C0533r3(map, s7);
    }

    public final Map<String, String> b() {
        return this.a;
    }

    public final S7 c() {
        return this.b;
    }

    public final Map<String, String> d() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0533r3)) {
            return false;
        }
        C0533r3 c0533r3 = (C0533r3) obj;
        return Intrinsics.areEqual(this.a, c0533r3.a) && this.b == c0533r3.b;
    }

    public final int hashCode() {
        Map map = this.a;
        return this.b.hashCode() + ((map == null ? 0 : map.hashCode()) * 31);
    }

    public final String toString() {
        return "Candidate(clids=" + this.a + ", source=" + this.b + ')';
    }

    public static C0533r3 a(C0533r3 c0533r3, Map map, S7 s7, int i, Object obj) {
        if ((i & 1) != 0) {
            map = c0533r3.a;
        }
        if ((i & 2) != 0) {
            s7 = c0533r3.b;
        }
        c0533r3.getClass();
        return new C0533r3(map, s7);
    }

    @Override // io.appmetrica.analytics.impl.T7
    public final S7 a() {
        return this.b;
    }
}
