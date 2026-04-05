package ru.ok.android.api.core;

import android.net.Uri;
import com.fasterxml.jackson.core.JsonPointer;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: ApiUris.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class ApiUris {
    private static final Uri HTTP_URI_API_DEFAULT;
    public static final ApiUris INSTANCE = new ApiUris();

    private ApiUris() {
    }

    static {
        Uri uri = Uri.parse("https://api.ok.ru");
        Intrinsics.checkNotNullExpressionValue(uri, "parse(\"https://api.ok.ru\")");
        HTTP_URI_API_DEFAULT = uri;
    }

    public final Uri getHTTP_URI_API_DEFAULT() {
        return HTTP_URI_API_DEFAULT;
    }

    public static final Uri methodUri(String method) {
        Intrinsics.checkNotNullParameter(method, "method");
        Uri uri = Uri.parse("ok://api/api/" + StringsKt.replace$default(method, '.', JsonPointer.SEPARATOR, false, 4, (Object) null));
        Intrinsics.checkNotNullExpressionValue(uri, "parse(METHOD_URI_BASE + method.replace('.', '/'))");
        return uri;
    }

    public static final String parseMethod(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        String string = uri.toString();
        Intrinsics.checkNotNullExpressionValue(string, "uri.toString()");
        if (StringsKt.startsWith$default(string, "ok://api/api/", false, 2, (Object) null)) {
            String strSubstring = string.substring(13);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String).substring(startIndex)");
            return StringsKt.replace$default(strSubstring, JsonPointer.SEPARATOR, '.', false, 4, (Object) null);
        }
        throw new IllegalArgumentException("Unknown uri " + uri);
    }
}
