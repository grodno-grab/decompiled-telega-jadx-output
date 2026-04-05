package ru.ok.tracer.lite.crash.report;

import android.os.Process;
import java.util.List;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: LogStorageLite.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class LogStorageLite {
    private final long startElapsedRealtime = Process.getStartElapsedRealtime();
    private final ArrayDeque logsDeque = new ArrayDeque();

    public final List getLogs$tracer_lite_crash_report_release() {
        List list;
        synchronized (this.logsDeque) {
            list = CollectionsKt.toList(this.logsDeque);
        }
        return list;
    }
}
