package ru.ok.android.webrtc.stat.cpu.ram;

import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.stat.cpu.CpuState;
import ru.ok.android.webrtc.stat.cpu.CpuStore;
import ru.ok.android.webrtc.stat.cpu.processor.ProcessorStatistics;

/* JADX INFO: loaded from: classes5.dex */
public final class MemoryUsageProvider {
    public final ProcessorStatistics a;
    public final CpuStore b;
    public long c;
    public long d;
    public int e;
    public final Object f;

    public final void a(long j) {
        synchronized (this.f) {
            this.d += j;
            this.e++;
            Unit unit = Unit.INSTANCE;
        }
    }

    public final Long resetMemoryUsageKbAvg() {
        Long lValueOf;
        synchronized (this.f) {
            try {
                long j = this.d;
                int i = this.e;
                lValueOf = (j == 0 || i == 0) ? null : Long.valueOf(j / ((long) i));
                this.e = 0;
                this.d = 0L;
            } catch (Throwable th) {
                throw th;
            }
        }
        return lValueOf;
    }

    public final Long resetMemoryUsageKbMax() {
        Long lValueOf;
        synchronized (this.f) {
            long j = this.c;
            lValueOf = j == 0 ? null : Long.valueOf(j);
            this.c = 0L;
        }
        return lValueOf;
    }

    public final void update() {
        this.b.updateState();
        CpuState state = this.b.getState();
        if (state == null) {
            return;
        }
        long pageSizeKb = this.a.getPageSizeKb() * state.getProcessorInfo().getResidentSetSize();
        synchronized (this.f) {
            this.c = Math.max(pageSizeKb, this.c);
            Unit unit = Unit.INSTANCE;
        }
        a(pageSizeKb);
    }

    public MemoryUsageProvider(ProcessorStatistics processorStatistics, CpuStore cpuStore) {
        Intrinsics.checkNotNullParameter(processorStatistics, "processorStatistics");
        Intrinsics.checkNotNullParameter(cpuStore, "cpuStore");
        this.a = processorStatistics;
        this.b = cpuStore;
        this.f = new Object();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ MemoryUsageProvider(ProcessorStatistics processorStatistics, CpuStore cpuStore, int i, DefaultConstructorMarker defaultConstructorMarker) {
        processorStatistics = (i & 1) != 0 ? new ProcessorStatistics() : processorStatistics;
        this(processorStatistics, (i & 2) != 0 ? new CpuStore(processorStatistics) : cpuStore);
    }
}
