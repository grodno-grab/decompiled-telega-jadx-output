package io.appmetrica.analytics.idsync.impl;

import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import io.appmetrica.analytics.idsync.internal.model.RequestConfig;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.text.Charsets;

/* JADX INFO: loaded from: classes4.dex */
public final class C implements ProtobufConverter {
    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final k fromModel(RequestConfig requestConfig) {
        k kVar = new k();
        String type = requestConfig.getType();
        Charset charset = Charsets.UTF_8;
        kVar.a = type.getBytes(charset);
        j jVar = new j();
        jVar.a = B.a[requestConfig.getPreconditions().getNetworkType().ordinal()] != 1 ? 0 : 1;
        kVar.b = jVar;
        kVar.c = requestConfig.getUrl().getBytes(charset);
        Map<String, List<String>> headers = requestConfig.getHeaders();
        ArrayList arrayList = new ArrayList(headers.size());
        for (Map.Entry<String, List<String>> entry : headers.entrySet()) {
            String key = entry.getKey();
            List<String> value = entry.getValue();
            i iVar = new i();
            iVar.a = key.getBytes(Charsets.UTF_8);
            int size = value.size();
            byte[][] bArr = new byte[size][];
            for (int i = 0; i < size; i++) {
                bArr[i] = value.get(i).getBytes(Charsets.UTF_8);
            }
            iVar.b = bArr;
            arrayList.add(iVar);
        }
        Object[] array = arrayList.toArray(new i[0]);
        if (array == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        }
        kVar.d = (i[]) array;
        kVar.e = requestConfig.getResendIntervalForValidResponse();
        kVar.f = requestConfig.getResendIntervalForInvalidResponse();
        kVar.g = CollectionsKt.toIntArray(requestConfig.getValidResponseCodes());
        kVar.h = requestConfig.getReportEventEnabled();
        String reportUrl = requestConfig.getReportUrl();
        if (reportUrl == null) {
            reportUrl = "";
        }
        kVar.i = reportUrl;
        return kVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001d  */
    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final io.appmetrica.analytics.idsync.internal.model.RequestConfig toModel(io.appmetrica.analytics.idsync.impl.k r17) {
        /*
            r16 = this;
            r0 = r17
            java.lang.String r1 = new java.lang.String
            byte[] r2 = r0.a
            java.nio.charset.Charset r3 = kotlin.text.Charsets.UTF_8
            r1.<init>(r2, r3)
            io.appmetrica.analytics.idsync.internal.model.Preconditions r4 = new io.appmetrica.analytics.idsync.internal.model.Preconditions
            io.appmetrica.analytics.idsync.impl.j r2 = r0.b
            if (r2 == 0) goto L1d
            int r2 = r2.a
            r5 = 1
            if (r2 != r5) goto L19
            io.appmetrica.analytics.idsync.internal.model.NetworkType r2 = io.appmetrica.analytics.idsync.internal.model.NetworkType.CELL
            goto L1b
        L19:
            io.appmetrica.analytics.idsync.internal.model.NetworkType r2 = io.appmetrica.analytics.idsync.internal.model.NetworkType.ANY
        L1b:
            if (r2 != 0) goto L1f
        L1d:
            io.appmetrica.analytics.idsync.internal.model.NetworkType r2 = io.appmetrica.analytics.idsync.internal.model.NetworkType.ANY
        L1f:
            r4.<init>(r2)
            java.lang.String r2 = new java.lang.String
            byte[] r5 = r0.c
            r2.<init>(r5, r3)
            io.appmetrica.analytics.idsync.impl.i[] r3 = r0.d
            int r5 = r3.length
            int r5 = kotlin.collections.MapsKt.mapCapacity(r5)
            r6 = 16
            int r5 = kotlin.ranges.RangesKt.coerceAtLeast(r5, r6)
            java.util.LinkedHashMap r6 = new java.util.LinkedHashMap
            r6.<init>(r5)
            int r5 = r3.length
            r8 = 0
        L3d:
            if (r8 >= r5) goto L77
            r9 = r3[r8]
            java.lang.String r10 = new java.lang.String
            byte[] r11 = r9.a
            java.nio.charset.Charset r12 = kotlin.text.Charsets.UTF_8
            r10.<init>(r11, r12)
            byte[][] r9 = r9.b
            java.util.ArrayList r11 = new java.util.ArrayList
            int r12 = r9.length
            r11.<init>(r12)
            int r12 = r9.length
            r13 = 0
        L54:
            if (r13 >= r12) goto L65
            r14 = r9[r13]
            java.lang.String r15 = new java.lang.String
            java.nio.charset.Charset r7 = kotlin.text.Charsets.UTF_8
            r15.<init>(r14, r7)
            r11.add(r15)
            int r13 = r13 + 1
            goto L54
        L65:
            kotlin.Pair r7 = kotlin.TuplesKt.to(r10, r11)
            java.lang.Object r9 = r7.getFirst()
            java.lang.Object r7 = r7.getSecond()
            r6.put(r9, r7)
            int r8 = r8 + 1
            goto L3d
        L77:
            long r7 = r0.e
            long r9 = r0.f
            int[] r3 = r0.g
            java.util.List r11 = kotlin.collections.ArraysKt.toList(r3)
            boolean r12 = r0.h
            java.lang.String r0 = r0.i
            int r3 = r0.length()
            if (r3 <= 0) goto L8d
        L8b:
            r13 = r0
            goto L8f
        L8d:
            r0 = 0
            goto L8b
        L8f:
            io.appmetrica.analytics.idsync.internal.model.RequestConfig r14 = new io.appmetrica.analytics.idsync.internal.model.RequestConfig
            r0 = r14
            r3 = r4
            r4 = r6
            r5 = r7
            r7 = r9
            r9 = r11
            r10 = r12
            r11 = r13
            r0.<init>(r1, r2, r3, r4, r5, r7, r9, r10, r11)
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: io.appmetrica.analytics.idsync.impl.C.toModel(io.appmetrica.analytics.idsync.impl.k):io.appmetrica.analytics.idsync.internal.model.RequestConfig");
    }
}
