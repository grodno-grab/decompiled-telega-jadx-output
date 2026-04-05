package ru.ok.android.externcalls.sdk.ml.stage;

import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DownloadStage.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class DownloadStage {
    private final long downloadDurationMs;
    private final File file;

    public DownloadStage(File file, long j) {
        Intrinsics.checkNotNullParameter(file, "file");
        this.file = file;
        this.downloadDurationMs = j;
    }

    public final File getFile() {
        return this.file;
    }

    public final long getDownloadDurationMs() {
        return this.downloadDurationMs;
    }
}
