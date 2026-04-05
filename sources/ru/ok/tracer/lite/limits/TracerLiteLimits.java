package ru.ok.tracer.lite.limits;

import android.content.Context;
import android.content.SharedPreferences;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.tracer.base.limits.TracerFeatureLimits;
import ru.ok.tracer.lite.TracerLite;

/* JADX INFO: compiled from: TracerLiteLimits.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class TracerLiteLimits implements TracerFeatureLimits {
    public static final Companion Companion = new Companion(null);
    private final Context context;
    private final String libraryPackageName;

    public TracerLiteLimits(Context context, String libraryPackageName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(libraryPackageName, "libraryPackageName");
        this.context = context;
        this.libraryPackageName = libraryPackageName;
    }

    private final SharedPreferences getPrefs() {
        SharedPreferences sharedPreferences = this.context.getSharedPreferences("tracer-" + this.libraryPackageName, 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "context.getSharedPrefere…e\", Context.MODE_PRIVATE)");
        return sharedPreferences;
    }

    @Override // ru.ok.tracer.base.limits.TracerFeatureLimits
    public void setShutdownMs(Long l, String str, Long l2, String str2, Long l3) {
        boolean z;
        SharedPreferences.Editor editorEdit = getPrefs().edit();
        boolean z2 = true;
        if (l == null || l.longValue() <= 0) {
            z = false;
        } else {
            editorEdit.putLong("system.shutdown.until.ts", System.currentTimeMillis() + l.longValue());
            z = true;
        }
        if (str == null || l2 == null || l2.longValue() <= 0) {
            z2 = z;
        } else {
            editorEdit.putLong("system." + str + ".shutdown.until.ts", System.currentTimeMillis() + l2.longValue());
        }
        if (z2) {
            editorEdit.apply();
        }
    }

    public boolean isLimited(String str, String str2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis < getPrefs().getLong("system.shutdown.until.ts", Long.MIN_VALUE)) {
            return true;
        }
        if (str == null) {
            return false;
        }
        SharedPreferences prefs = getPrefs();
        StringBuilder sb = new StringBuilder();
        sb.append("system.");
        sb.append(str);
        sb.append(".shutdown.until.ts");
        return jCurrentTimeMillis < prefs.getLong(sb.toString(), Long.MIN_VALUE);
    }

    /* JADX INFO: compiled from: TracerLiteLimits.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final TracerLiteLimits get(TracerLite tracer) {
            Intrinsics.checkNotNullParameter(tracer, "tracer");
            return tracer.getLimits$tracer_lite_commons_release();
        }
    }
}
