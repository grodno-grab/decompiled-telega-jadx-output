package ru.ok.tracer.base.builduuid;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.tracer.base.apptoken.AppTokenUtils;
import ru.ok.tracer.base.manifest.TracerManifestUtils;

/* JADX INFO: compiled from: BuildUuidUtils.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class BuildUuidUtils {
    public static final String getHostBuildUuid(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String packageName = context.getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "context.packageName");
        TracerManifestUtils.findTracerManifest(packageName);
        String stringOrNull$default = AppTokenUtils.getStringOrNull$default(context, "tracer_mapping_uuid", null, 2, null);
        if (stringOrNull$default == null || Intrinsics.areEqual(stringOrNull$default, "00000000-0000-0000-0000-000000000000")) {
            return null;
        }
        return stringOrNull$default;
    }
}
