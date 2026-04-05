package ru.dahl.messenger.data.rest;

import kotlin.jvm.internal.DefaultConstructorMarker;
import okhttp3.Interceptor;

/* JADX INFO: compiled from: RetryInterceptor.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class RetryInterceptor implements Interceptor {
    private final int maxRetries;

    public RetryInterceptor() {
        this(0, 1, null);
    }

    public RetryInterceptor(int i) {
        this.maxRetries = i;
    }

    public /* synthetic */ RetryInterceptor(int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 3 : i);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0062 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0063  */
    @Override // okhttp3.Interceptor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public okhttp3.Response intercept(okhttp3.Interceptor.Chain r9) throws java.lang.InterruptedException, java.io.IOException {
        /*
            r8 = this;
            java.lang.String r0 = "chain"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            okhttp3.Request r0 = r9.request()
            r1 = 0
            r2 = 0
            r3 = r1
            r4 = r2
        Ld:
            int r5 = r8.maxRetries
            if (r4 >= r5) goto L60
            okhttp3.Response r1 = r9.proceed(r0)     // Catch: java.io.IOException -> L2d
            okhttp3.HttpUrl r5 = r0.url()     // Catch: java.io.IOException -> L2d
            java.lang.String r5 = r5.encodedPath()     // Catch: java.io.IOException -> L2d
            java.lang.String r6 = "/auth"
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r6)     // Catch: java.io.IOException -> L2d
            if (r5 == 0) goto L2f
            boolean r5 = r1.isSuccessful()     // Catch: java.io.IOException -> L2d
            if (r5 != 0) goto L2f
            r5 = 1
            goto L30
        L2d:
            r3 = move-exception
            goto L51
        L2f:
            r5 = r2
        L30:
            int r6 = r1.code()     // Catch: java.io.IOException -> L2d
            r7 = 500(0x1f4, float:7.0E-43)
            if (r7 > r6) goto L3d
            r7 = 600(0x258, float:8.41E-43)
            if (r6 >= r7) goto L3d
            goto L3f
        L3d:
            if (r5 == 0) goto L50
        L3f:
            r1.close()     // Catch: java.io.IOException -> L2d
            int r5 = r4 + 1
            long r6 = r8.calculateBackoffDelay(r4)     // Catch: java.io.IOException -> L4d
            java.lang.Thread.sleep(r6)     // Catch: java.io.IOException -> L4d
        L4b:
            r4 = r5
            goto Ld
        L4d:
            r3 = move-exception
            r4 = r5
            goto L51
        L50:
            return r1
        L51:
            int r5 = r8.maxRetries
            if (r4 < r5) goto L56
            goto L60
        L56:
            int r5 = r4 + 1
            long r6 = r8.calculateBackoffDelay(r4)
            java.lang.Thread.sleep(r6)
            goto L4b
        L60:
            if (r1 == 0) goto L63
            return r1
        L63:
            if (r3 == 0) goto L66
            goto L83
        L66:
            java.io.IOException r3 = new java.io.IOException
            int r9 = r8.maxRetries
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Request failed after "
            r0.append(r1)
            r0.append(r9)
            java.lang.String r9 = " attempts"
            r0.append(r9)
            java.lang.String r9 = r0.toString()
            r3.<init>(r9)
        L83:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.dahl.messenger.data.rest.RetryInterceptor.intercept(okhttp3.Interceptor$Chain):okhttp3.Response");
    }

    private final long calculateBackoffDelay(int i) {
        return (long) (Math.pow(2.0d, i) * ((double) 2000));
    }
}
