package ru.ok.android.webrtc.stat.cpu;

import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.stat.cpu.processor.ProcessorStatistics;

/* JADX INFO: loaded from: classes5.dex */
public final class CpuScoreProvider {
    public final ProcessorStatistics a;
    public final CpuUsagePercentCalculator b;
    public final CpuStore c;
    public long d;
    public long e;
    public int f;
    public final Object g;

    public final void a(long j) {
        synchronized (this.g) {
            this.e += j;
            this.f++;
            Unit unit = Unit.INSTANCE;
        }
    }

    public final Long resetCpuScoreAvg() {
        Long lValueOf;
        int i;
        synchronized (this.g) {
            try {
                long j = this.e;
                lValueOf = (j == 0 || (i = this.f) == 0) ? null : Long.valueOf(j / ((long) i));
                this.f = 0;
                this.e = 0L;
            } catch (Throwable th) {
                throw th;
            }
        }
        return lValueOf;
    }

    public final Long resetCpuScoreMax() {
        Long lValueOf;
        synchronized (this.g) {
            long j = this.d;
            lValueOf = j == 0 ? null : Long.valueOf(j);
            this.d = 0L;
        }
        return lValueOf;
    }

    public final void update() {
        CpuState state;
        Float fInvoke$webrtc_android_sdk_release;
        CpuState cpuStateUpdateState = this.c.updateState();
        if (cpuStateUpdateState == null || (state = this.c.getState()) == null || (fInvoke$webrtc_android_sdk_release = this.b.invoke$webrtc_android_sdk_release(cpuStateUpdateState, state)) == null) {
            return;
        }
        long jFloatValue = (long) (fInvoke$webrtc_android_sdk_release.floatValue() * 100 * this.a.getClockTickHz() * this.a.getProcessorNumber());
        synchronized (this.g) {
            this.d = Math.max(this.d, jFloatValue);
            Unit unit = Unit.INSTANCE;
        }
        a(jFloatValue);
    }

    public CpuScoreProvider(ProcessorStatistics processorStatistics, CpuUsagePercentCalculator cpuUsagePercentCalculator, CpuStore cpuStore) {
        Intrinsics.checkNotNullParameter(processorStatistics, "processorStatistics");
        Intrinsics.checkNotNullParameter(cpuUsagePercentCalculator, "cpuUsagePercentCalculator");
        Intrinsics.checkNotNullParameter(cpuStore, "cpuStore");
        this.a = processorStatistics;
        this.b = cpuUsagePercentCalculator;
        this.c = cpuStore;
        this.g = new Object();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ CpuScoreProvider(ProcessorStatistics processorStatistics, CpuUsagePercentCalculator cpuUsagePercentCalculator, CpuStore cpuStore, int i, DefaultConstructorMarker defaultConstructorMarker) {
        processorStatistics = (i & 1) != 0 ? new ProcessorStatistics() : processorStatistics;
        this(processorStatistics, (i & 2) != 0 ? new CpuUsagePercentCalculator(processorStatistics) : cpuUsagePercentCalculator, (i & 4) != 0 ? new CpuStore(processorStatistics) : cpuStore);
    }
}
