package ru.ok.android.webrtc.stat.cpu;

import android.os.SystemClock;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.stat.cpu.processor.ProcessorInfo;
import ru.ok.android.webrtc.stat.cpu.processor.ProcessorStatistics;

/* JADX INFO: loaded from: classes5.dex */
public final class CpuStore {
    public final ProcessorStatistics a;
    public volatile CpuState b;

    public final CpuState getState() {
        return this.b;
    }

    public final CpuState updateState() {
        if (!this.a.sanityCheck()) {
            return null;
        }
        CpuState cpuState = this.b;
        ProcessorInfo processorInfo = this.a.getProcessorInfo();
        this.b = processorInfo != null ? new CpuState(TimeUnit.MILLISECONDS.toSeconds(SystemClock.elapsedRealtime()), processorInfo) : null;
        return cpuState;
    }

    public CpuStore(ProcessorStatistics processorStatistics) {
        Intrinsics.checkNotNullParameter(processorStatistics, "processorStatistics");
        this.a = processorStatistics;
    }
}
