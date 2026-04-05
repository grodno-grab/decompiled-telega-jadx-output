package ru.ok.android.externcalls.sdk.ml.stage;

import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: UnzipStage.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class UnzipStage {
    private final long downloadDurationMs;
    private final File modelDir;

    public UnzipStage(File modelDir, long j) {
        Intrinsics.checkNotNullParameter(modelDir, "modelDir");
        this.modelDir = modelDir;
        this.downloadDurationMs = j;
    }

    public final File getModelDir() {
        return this.modelDir;
    }

    public final long getDownloadDurationMs() {
        return this.downloadDurationMs;
    }
}
