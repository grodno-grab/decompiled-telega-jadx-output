package ru.ok.android.webrtc.stat.cpu;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.stat.cpu.processor.ProcessorStatistics;

/* JADX INFO: loaded from: classes5.dex */
public final class CpuUsagePercentProvider {
    public final CpuUsagePercentCalculator a;
    public final CpuStore b;
    public volatile Float c;

    public final Float getUsageFraction() {
        return this.c;
    }

    public final void update() {
        CpuState state;
        CpuState cpuStateUpdateState = this.b.updateState();
        if (cpuStateUpdateState == null || (state = this.b.getState()) == null) {
            return;
        }
        this.c = this.a.invoke$webrtc_android_sdk_release(cpuStateUpdateState, state);
    }

    public CpuUsagePercentProvider(ProcessorStatistics processorStatistics, CpuUsagePercentCalculator cpuUsagePercentCalculator, CpuStore cpuStore) {
        Intrinsics.checkNotNullParameter(processorStatistics, "processorStatistics");
        Intrinsics.checkNotNullParameter(cpuUsagePercentCalculator, "cpuUsagePercentCalculator");
        Intrinsics.checkNotNullParameter(cpuStore, "cpuStore");
        this.a = cpuUsagePercentCalculator;
        this.b = cpuStore;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ CpuUsagePercentProvider(ProcessorStatistics processorStatistics, CpuUsagePercentCalculator cpuUsagePercentCalculator, CpuStore cpuStore, int i, DefaultConstructorMarker defaultConstructorMarker) {
        processorStatistics = (i & 1) != 0 ? new ProcessorStatistics() : processorStatistics;
        this(processorStatistics, (i & 2) != 0 ? new CpuUsagePercentCalculator(processorStatistics) : cpuUsagePercentCalculator, (i & 4) != 0 ? new CpuStore(processorStatistics) : cpuStore);
    }
}
