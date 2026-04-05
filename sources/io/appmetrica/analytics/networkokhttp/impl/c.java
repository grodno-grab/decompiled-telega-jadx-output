package io.appmetrica.analytics.networkokhttp.impl;

import io.appmetrica.analytics.coreutils.internal.io.InputStreamUtils;
import io.appmetrica.analytics.networkapi.Call;
import io.appmetrica.analytics.networkapi.NetworkClientSettings;
import io.appmetrica.analytics.networkapi.Request;
import io.appmetrica.analytics.networkapi.Response;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.IntIterator;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import okhttp3.Headers;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;

/* JADX INFO: loaded from: classes4.dex */
public final class c extends Call {
    public final OkHttpClient a;
    public final Request b;
    public final NetworkClientSettings c;

    public c(OkHttpClient okHttpClient, Request request, NetworkClientSettings networkClientSettings) {
        this.a = okHttpClient;
        this.b = request;
        this.c = networkClientSettings;
    }

    public static LinkedHashMap a(Headers headers) {
        IntRange intRangeUntil = RangesKt.until(0, headers.size());
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = intRangeUntil.iterator();
        while (it.hasNext()) {
            int iNextInt = ((IntIterator) it).nextInt();
            String strName = headers.name(iNextInt);
            Object arrayList = linkedHashMap.get(strName);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(strName, arrayList);
            }
            ((List) arrayList).add(headers.value(iNextInt));
        }
        return linkedHashMap;
    }

    @Override // io.appmetrica.analytics.networkapi.Call
    public final Response execute() {
        try {
            okhttp3.Response responseExecute = this.a.newCall(a(this.b)).execute();
            return new Response.Builder(true, responseExecute.code(), InputStreamUtils.INSTANCE.readSafelyApprox(this.c.getMaxResponseSize(), new b(responseExecute))).withHeaders(a(responseExecute.headers())).withUrl(responseExecute.request().url().toString()).build();
        } catch (Throwable th) {
            return new Response.Builder(th).build();
        }
    }

    public static okhttp3.Request a(Request request) {
        Request.Builder builderUrl = new Request.Builder().url(request.getUrl());
        int i = a.a[request.getMethod().ordinal()];
        if (i == 1) {
            builderUrl.get();
        } else if (i == 2) {
            builderUrl.method(request.getMethod().getMethodName(), RequestBody.Companion.create$default(RequestBody.Companion, request.getBody(), (MediaType) null, 0, 0, 7, (Object) null));
        }
        for (Map.Entry<String, String> entry : request.getHeaders().entrySet()) {
            builderUrl.addHeader(entry.getKey(), entry.getValue());
        }
        return builderUrl.build();
    }
}
