package ru.ok.android.externcalls.sdk.net.internal;

import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DownloadResult.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class DownloadResult {
    private final long downloadDurationMs;
    private final File file;

    public DownloadResult(File file, long j) {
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
