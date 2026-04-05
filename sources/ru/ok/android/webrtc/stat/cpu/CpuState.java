package ru.ok.android.webrtc.stat.cpu;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.stat.cpu.processor.ProcessorInfo;

/* JADX INFO: loaded from: classes5.dex */
public final class CpuState {
    public final long a;
    public final ProcessorInfo b;

    public CpuState(long j, ProcessorInfo processorInfo) {
        Intrinsics.checkNotNullParameter(processorInfo, "processorInfo");
        this.a = j;
        this.b = processorInfo;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CpuState)) {
            return false;
        }
        CpuState cpuState = (CpuState) obj;
        return this.a == cpuState.a && Intrinsics.areEqual(this.b, cpuState.b);
    }

    public final float getCpuTimeSec(float f) {
        return (this.b.getUTime() + (this.b.getSTime() + (this.b.getCuTime() + this.b.getCsTime()))) / f;
    }

    public final float getProcessTimeSec(float f) {
        return this.a - (this.b.getStartTime() / f);
    }

    public final ProcessorInfo getProcessorInfo() {
        return this.b;
    }

    public int hashCode() {
        return this.b.hashCode() + (Long.hashCode(this.a) * 31);
    }

    public String toString() {
        return "CpuState(uptime=" + this.a + ", processorInfo=" + this.b + ")";
    }
}
