package ru.ok.tracer.base.apptoken;

import android.content.Context;
import android.content.res.Resources;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.tracer.base.manifest.TracerManifestUtils;

/* JADX INFO: compiled from: AppTokenUtils.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AppTokenUtils {
    public static final String getHostAppToken(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Class<?> cls = Class.forName("ru.ok.tracer.Tracer");
            return (String) cls.getMethod("getAppToken", null).invoke(cls.getField("INSTANCE").get(null), null);
        } catch (Exception unused) {
            String packageName = context.getPackageName();
            Intrinsics.checkNotNullExpressionValue(packageName, "context.packageName");
            TracerManifestUtils.findTracerManifest(packageName);
            String stringOrNull$default = getStringOrNull$default(context, "tracer_app_token", null, 2, null);
            if (stringOrNull$default == null || Intrinsics.areEqual(stringOrNull$default, "0000000000000000000000000000000000000000000")) {
                return null;
            }
            return stringOrNull$default;
        }
    }

    public static /* synthetic */ String getStringOrNull$default(Context context, String str, String packageName, int i, Object obj) {
        if ((i & 2) != 0) {
            packageName = context.getPackageName();
            Intrinsics.checkNotNullExpressionValue(packageName, "packageName");
        }
        return getStringOrNull(context, str, packageName);
    }

    public static final String getStringOrNull(Context context, String name, String defPackage) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(defPackage, "defPackage");
        Resources resources = context.getResources();
        int identifier = resources.getIdentifier(name, "string", defPackage);
        if (identifier == 0) {
            return null;
        }
        return resources.getString(identifier);
    }
}
