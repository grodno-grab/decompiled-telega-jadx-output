package ru.ok.tracer.lite.crash.report;

import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;

/* JADX INFO: compiled from: ObfuscationUtils.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class ObfuscationUtils {
    public static final boolean isObfuscated() {
        try {
            String str = "ru.ok.tracer.lite.crash.report" + ((char) ((Random.Default.nextInt() * Integer.parseInt(CommonUrlParts.Values.FALSE_INTEGER)) + 46)) + "SeemsUnused";
            return true ^ Intrinsics.areEqual(Class.forName(str).getName(), str);
        } catch (Throwable unused) {
            return true;
        }
    }

    public static final boolean hasTracer() {
        try {
            Class.forName("ru.ok.tracer.Tracer");
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }
}
