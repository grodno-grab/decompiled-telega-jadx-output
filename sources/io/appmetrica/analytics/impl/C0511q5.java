package io.appmetrica.analytics.impl;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.q5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C0511q5 implements Rc {
    public final String a;

    public C0511q5(String str) {
        this.a = str;
    }

    public final C0511q5 a(String str) {
        return new C0511q5(str);
    }

    public final String b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0511q5) && Intrinsics.areEqual(this.a, ((C0511q5) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ConstantModuleEntryPointProvider(className=" + this.a + ')';
    }

    public static C0511q5 a(C0511q5 c0511q5, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = c0511q5.a;
        }
        c0511q5.getClass();
        return new C0511q5(str);
    }

    @Override // io.appmetrica.analytics.impl.Rc
    public final String a() {
        return this.a;
    }
}
