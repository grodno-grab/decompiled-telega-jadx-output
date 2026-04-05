package ru.ok.tracer.base.http;

import java.io.IOException;
import java.io.OutputStream;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HttpMultipartBody.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class HttpMultipartBody implements HttpRequestBody {
    private final String boundary;
    private final long contentLength;
    private final String contentType;
    private final List parts;

    /* JADX WARN: Removed duplicated region for block: B:16:0x0078 A[LOOP:0: B:14:0x0072->B:16:0x0078, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public HttpMultipartBody(java.lang.String r5, java.util.List r6) {
        /*
            r4 = this;
            java.lang.String r0 = "boundary"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "parts"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            r4.<init>()
            r4.boundary = r5
            r4.parts = r6
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "multipart/form-data; boundary="
            r0.append(r1)
            r0.append(r5)
            java.lang.String r5 = r0.toString()
            r4.contentType = r5
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            boolean r5 = r6 instanceof java.util.Collection
            if (r5 == 0) goto L34
            r5 = r6
            java.util.Collection r5 = (java.util.Collection) r5
            boolean r5 = r5.isEmpty()
            if (r5 == 0) goto L34
            goto L55
        L34:
            java.util.Iterator r5 = r6.iterator()
        L38:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L55
            java.lang.Object r6 = r5.next()
            ru.ok.tracer.base.http.HttpPart r6 = (ru.ok.tracer.base.http.HttpPart) r6
            ru.ok.tracer.base.http.HttpRequestBody r6 = r6.getBody()
            long r0 = r6.getContentLength()
            r2 = 0
            int r6 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r6 >= 0) goto L38
            r5 = -1
            goto L9b
        L55:
            java.util.List r5 = r4.parts
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            byte[] r6 = ru.ok.tracer.base.http.HttpMultipartBodyKt.access$getDASHDASH$p()
            int r6 = r6.length
            long r0 = (long) r6
            java.lang.String r6 = r4.boundary
            int r6 = ru.ok.tracer.base.http.HttpMultipartBodyKt.access$getUtf8Length(r6)
            long r2 = (long) r6
            long r0 = r0 + r2
            byte[] r6 = ru.ok.tracer.base.http.HttpMultipartBodyKt.access$getCRLF$p()
            int r6 = r6.length
            long r2 = (long) r6
            long r0 = r0 + r2
            java.util.Iterator r5 = r5.iterator()
        L72:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L9a
            java.lang.Object r6 = r5.next()
            ru.ok.tracer.base.http.HttpPart r6 = (ru.ok.tracer.base.http.HttpPart) r6
            byte[] r2 = ru.ok.tracer.base.http.HttpMultipartBodyKt.access$getDASHDASH$p()
            int r2 = r2.length
            long r2 = (long) r2
            long r0 = r0 + r2
            java.lang.String r2 = r4.boundary
            int r2 = ru.ok.tracer.base.http.HttpMultipartBodyKt.access$getUtf8Length(r2)
            long r2 = (long) r2
            long r0 = r0 + r2
            byte[] r2 = ru.ok.tracer.base.http.HttpMultipartBodyKt.access$getCRLF$p()
            int r2 = r2.length
            long r2 = (long) r2
            long r0 = r0 + r2
            long r2 = r6.getLength$tracer_base_release()
            long r0 = r0 + r2
            goto L72
        L9a:
            r5 = r0
        L9b:
            r4.contentLength = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.ok.tracer.base.http.HttpMultipartBody.<init>(java.lang.String, java.util.List):void");
    }

    @Override // ru.ok.tracer.base.http.HttpRequestBody, ru.ok.tracer.base.http.HttpResponseBody
    public String getContentType() {
        return this.contentType;
    }

    @Override // ru.ok.tracer.base.http.HttpRequestBody
    public long getContentLength() {
        return this.contentLength;
    }

    @Override // ru.ok.tracer.base.http.HttpRequestBody
    public void writeTo(OutputStream stream) throws IOException {
        Intrinsics.checkNotNullParameter(stream, "stream");
        for (HttpPart httpPart : this.parts) {
            stream.write(HttpMultipartBodyKt.DASHDASH);
            HttpMultipartBodyKt.writeUtf8(stream, this.boundary);
            stream.write(HttpMultipartBodyKt.CRLF);
            httpPart.writeTo(stream);
        }
        stream.write(HttpMultipartBodyKt.DASHDASH);
        HttpMultipartBodyKt.writeUtf8(stream, this.boundary);
        stream.write(HttpMultipartBodyKt.DASHDASH);
    }
}
