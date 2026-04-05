package ru.ok.tracer.base.http;

import java.io.IOException;
import java.io.OutputStream;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HttpMultipartBody.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class HttpPart {
    private final HttpRequestBody body;
    private final String headers;

    public HttpPart(String name, String str, String str2, HttpRequestBody body) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(body, "body");
        this.body = body;
        StringBuilder sb = new StringBuilder();
        sb.append("Content-Disposition: form-data; name=");
        HttpMultipartBodyKt.appendQuoted(sb, name);
        if (str != null) {
            sb.append("; filename=");
            HttpMultipartBodyKt.appendQuoted(sb, str);
        }
        sb.append("\r\n");
        if (str2 != null) {
            sb.append("Content-Type: ");
            sb.append(str2);
            sb.append("\r\n");
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        this.headers = string;
    }

    public /* synthetic */ HttpPart(String str, String str2, String str3, HttpRequestBody httpRequestBody, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, httpRequestBody);
    }

    public final HttpRequestBody getBody() {
        return this.body;
    }

    public final long getLength$tracer_base_release() {
        if (this.body.getContentLength() < 0) {
            return -1L;
        }
        return ((long) (HttpMultipartBodyKt.getUtf8Length(this.headers) + HttpMultipartBodyKt.CRLF.length)) + this.body.getContentLength() + ((long) HttpMultipartBodyKt.CRLF.length);
    }

    public final void writeTo(OutputStream stream) throws IOException {
        Intrinsics.checkNotNullParameter(stream, "stream");
        HttpMultipartBodyKt.writeUtf8(stream, this.headers);
        stream.write(HttpMultipartBodyKt.CRLF);
        this.body.writeTo(stream);
        stream.write(HttpMultipartBodyKt.CRLF);
    }
}
