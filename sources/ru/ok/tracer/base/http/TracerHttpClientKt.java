package ru.ok.tracer.base.http;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.tracer.base.useragent.UserAgentUtils;

/* JADX INFO: compiled from: TracerHttpClient.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class TracerHttpClientKt {
    public static final HttpClient createTracerLiteHttpClient(Context context, String libraryPackageName, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(libraryPackageName, "libraryPackageName");
        String packageName = context.getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "context.packageName");
        return new HttpUrlConnectionHttpClient(context, UserAgentUtils.createTracerLiteUserAgentString(packageName, libraryPackageName, "1.1.2"), i, 0, 0, 24, null);
    }
}
