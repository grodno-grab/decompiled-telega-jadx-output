package ru.ok.tracer.base.datetime;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DateTimeUtils.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class DateTimeUtils {
    public static final String formatISO8601(Date date) {
        Intrinsics.checkNotNullParameter(date, "date");
        String str = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssXXX", Locale.US).format(date);
        Intrinsics.checkNotNullExpressionValue(str, "{\n        SimpleDateForm…      .format(date)\n    }");
        return str;
    }
}
