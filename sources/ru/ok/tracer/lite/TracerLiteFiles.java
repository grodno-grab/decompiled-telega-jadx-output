package ru.ok.tracer.lite;

import android.content.Context;
import java.io.File;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TracerLiteFiles.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class TracerLiteFiles {
    public static final TracerLiteFiles INSTANCE = new TracerLiteFiles();

    private TracerLiteFiles() {
    }

    public final File getTracerLiteDir$tracer_lite_commons_release(Context context, String libraryPackageName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(libraryPackageName, "libraryPackageName");
        File cacheDir = context.getCacheDir();
        Intrinsics.checkNotNullExpressionValue(cacheDir, "context.cacheDir");
        return FilesKt.resolve(cacheDir, "tracer-lite-" + libraryPackageName);
    }
}
