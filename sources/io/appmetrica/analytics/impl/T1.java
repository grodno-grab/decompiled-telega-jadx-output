package io.appmetrica.analytics.impl;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class T1 {
    public final List a;
    public final C0682x2 b;
    public final List c;

    public T1(List list, C0682x2 c0682x2, List list2) {
        this.a = list;
        this.b = c0682x2;
        this.c = list2;
    }

    public final String toString() {
        return "AppPermissionsState{mPermissionStateList=" + this.a + ", mBackgroundRestrictionsState=" + this.b + ", mAvailableProviders=" + this.c + '}';
    }
}
