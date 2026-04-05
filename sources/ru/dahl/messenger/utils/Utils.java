package ru.dahl.messenger.utils;

import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.util.Locale;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Utils.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class Utils {
    public static final Utils INSTANCE = new Utils();
    private static final Lazy mainThreadHandler$delegate = LazyKt.lazy(new Function0() { // from class: ru.dahl.messenger.utils.Utils$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Utils.mainThreadHandler_delegate$lambda$0();
        }
    });

    private Utils() {
    }

    private final Handler getMainThreadHandler() {
        return (Handler) mainThreadHandler$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Handler mainThreadHandler_delegate$lambda$0() {
        return new Handler(Looper.getMainLooper());
    }

    public final void runOnUiThread(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        getMainThreadHandler().post(runnable);
    }

    public final void runOnUiThreadDelayed(Runnable runnable, long j) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        getMainThreadHandler().postDelayed(runnable, j);
    }

    public final void cancelRunOnUiThread(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        getMainThreadHandler().removeCallbacks(runnable);
    }

    public final String getDeviceName() {
        String str = Build.MANUFACTURER;
        String str2 = Build.MODEL;
        Intrinsics.checkNotNull(str2);
        Locale locale = Locale.ROOT;
        String lowerCase = str2.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        Intrinsics.checkNotNull(str);
        String lowerCase2 = str.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        if (StringsKt.startsWith$default(lowerCase, lowerCase2, false, 2, (Object) null)) {
            return str2;
        }
        return str + " " + str2;
    }

    public static final String buildUrl(String baseUrl, String str, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        Uri.Builder builderBuildUpon = Uri.parse(baseUrl).buildUpon();
        if (str != null && !StringsKt.isBlank(str)) {
            builderBuildUpon.appendEncodedPath(StringsKt.removePrefix(StringsKt.trim(str).toString(), "/"));
        }
        if (map != null) {
            for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (value != null) {
                    builderBuildUpon.appendQueryParameter(key, value instanceof Enum ? ((Enum) value).name() : value.toString());
                }
            }
        }
        String string = builderBuildUpon.build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static /* synthetic */ String buildUrl$default(String str, String str2, Map map, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            map = null;
        }
        return buildUrl(str, str2, map);
    }
}
