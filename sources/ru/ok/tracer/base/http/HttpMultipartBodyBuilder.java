package ru.ok.tracer.base.http;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import ru.ok.tracer.base.http.HttpRequestBody;

/* JADX INFO: compiled from: HttpMultipartBody.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class HttpMultipartBodyBuilder {
    public static final Companion Companion = new Companion(null);
    private final List parts = new ArrayList();

    public final HttpMultipartBodyBuilder addString(String name, String content) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(content, "content");
        this.parts.add(new HttpPart(name, null, null, HttpRequestBody.Companion.fromString$default(HttpRequestBody.Companion, "text/plain", content, null, 4, null), 6, null));
        return this;
    }

    public static /* synthetic */ HttpMultipartBodyBuilder add$default(HttpMultipartBodyBuilder httpMultipartBodyBuilder, String str, String str2, HttpRequestBody httpRequestBody, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        return httpMultipartBodyBuilder.add(str, str2, httpRequestBody);
    }

    public final HttpMultipartBodyBuilder add(String name, String str, HttpRequestBody body) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(body, "body");
        this.parts.add(new HttpPart(name, str, body.getContentType(), body));
        return this;
    }

    public final HttpRequestBody build() {
        String str = String.format("------------%016x", Arrays.copyOf(new Object[]{Long.valueOf(Random.Default.nextLong())}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(this, *args)");
        return new HttpMultipartBody(str, CollectionsKt.toList(this.parts));
    }

    /* JADX INFO: compiled from: HttpMultipartBody.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
