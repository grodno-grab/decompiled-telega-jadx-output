package ru.ok.tracer.base.http;

import java.io.OutputStream;
import java.nio.charset.Charset;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: HttpRequest.kt */
/* JADX INFO: loaded from: classes5.dex */
public interface HttpRequestBody {
    public static final Companion Companion = Companion.$$INSTANCE;

    long getContentLength();

    String getContentType();

    void writeTo(OutputStream outputStream);

    /* JADX INFO: compiled from: HttpRequest.kt */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        public final HttpRequestBody fromBytes(String contentType, byte[] content) {
            Intrinsics.checkNotNullParameter(contentType, "contentType");
            Intrinsics.checkNotNullParameter(content, "content");
            return new HttpByteArrayBody(contentType, content);
        }

        public static /* synthetic */ HttpRequestBody fromString$default(Companion companion, String str, String str2, Charset charset, int i, Object obj) {
            if ((i & 4) != 0) {
                charset = Charsets.UTF_8;
            }
            return companion.fromString(str, str2, charset);
        }

        public final HttpRequestBody fromString(String contentType, String content, Charset charset) {
            Intrinsics.checkNotNullParameter(contentType, "contentType");
            Intrinsics.checkNotNullParameter(content, "content");
            Intrinsics.checkNotNullParameter(charset, "charset");
            byte[] bytes = content.getBytes(charset);
            Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
            return new HttpByteArrayBody(contentType, bytes);
        }
    }
}
