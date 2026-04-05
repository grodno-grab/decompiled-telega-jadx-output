package io.appmetrica.analytics.networkokhttp.impl;

import io.appmetrica.analytics.networkapi.Request;

/* JADX INFO: loaded from: classes4.dex */
public abstract /* synthetic */ class a {
    public static final /* synthetic */ int[] a;

    static {
        int[] iArr = new int[Request.Method.values().length];
        iArr[Request.Method.GET.ordinal()] = 1;
        iArr[Request.Method.POST.ordinal()] = 2;
        a = iArr;
    }
}
