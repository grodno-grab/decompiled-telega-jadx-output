package ru.ok.android.webrtc.stat.cpu;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import okcalls.i1;
import ru.ok.android.webrtc.stat.cpu.processor.ProcessorStatistics;

/* JADX INFO: loaded from: classes5.dex */
public final class CpuUsagePercentCalculator {
    public final ProcessorStatistics a;
    public final Lazy b;

    public final Float invoke$webrtc_android_sdk_release(CpuState previousState, CpuState state) {
        Intrinsics.checkNotNullParameter(previousState, "previousState");
        Intrinsics.checkNotNullParameter(state, "state");
        float cpuTimeSec = state.getCpuTimeSec(((Number) this.b.getValue()).floatValue()) - previousState.getCpuTimeSec(((Number) this.b.getValue()).floatValue());
        float processTimeSec = state.getProcessTimeSec(((Number) this.b.getValue()).floatValue()) - previousState.getProcessTimeSec(((Number) this.b.getValue()).floatValue());
        if (!Float.isInfinite(processTimeSec) && !Float.isNaN(processTimeSec) && processTimeSec != 0.0f) {
            float processorNumber = (cpuTimeSec / processTimeSec) / this.a.getProcessorNumber();
            if (0.0f <= processorNumber && processorNumber <= 1.0f) {
                return Float.valueOf(processorNumber);
            }
        }
        return null;
    }

    public CpuUsagePercentCalculator(ProcessorStatistics processorStatistics) {
        Intrinsics.checkNotNullParameter(processorStatistics, "processorStatistics");
        this.a = processorStatistics;
        this.b = LazyKt.lazy(new i1(this));
    }
}
