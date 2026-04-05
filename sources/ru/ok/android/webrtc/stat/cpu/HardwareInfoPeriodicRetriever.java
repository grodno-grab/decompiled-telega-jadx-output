package ru.ok.android.webrtc.stat.cpu;

import io.reactivex.rxjava3.core.Observable;
import io.reactivex.rxjava3.disposables.CompositeDisposable;
import io.reactivex.rxjava3.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import okcalls.p1;
import okcalls.q1;
import ru.ok.android.webrtc.stat.cpu.processor.ProcessorStatistics;
import ru.ok.android.webrtc.stat.cpu.ram.MemoryInfo;
import ru.ok.android.webrtc.stat.cpu.ram.MemoryUsageProvider;

/* JADX INFO: loaded from: classes5.dex */
public final class HardwareInfoPeriodicRetriever {
    public final ProcessorStatistics a;
    public final CpuScoreProvider b;
    public final CpuUsagePercentProvider c;
    public final MemoryUsageProvider d;
    public CompositeDisposable e;

    public HardwareInfoPeriodicRetriever() {
        ProcessorStatistics processorStatistics = new ProcessorStatistics();
        this.a = processorStatistics;
        this.b = new CpuScoreProvider(processorStatistics, null, null, 6, null);
        this.c = new CpuUsagePercentProvider(processorStatistics, null, null, 6, null);
        this.d = new MemoryUsageProvider(processorStatistics, null, 2, null);
        this.e = new CompositeDisposable();
    }

    public final CpuInfo getCpuInfo() {
        return new CpuInfo(this.c.getUsageFraction(), this.b.resetCpuScoreMax(), this.b.resetCpuScoreAvg(), this.a.getCountLogicalCpuCores());
    }

    public final MemoryInfo getMemoryInfo() {
        return new MemoryInfo(this.d.resetMemoryUsageKbMax(), this.d.resetMemoryUsageKbAvg());
    }

    public final void start(long j, long j2) {
        stop();
        CompositeDisposable compositeDisposable = this.e;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        compositeDisposable.add(Observable.interval(j, timeUnit, Schedulers.io()).forEach(new p1(this)));
        this.e.add(Observable.interval(j2, timeUnit, Schedulers.io()).forEach(new q1(this)));
    }

    public final void stop() {
        this.e.dispose();
        this.e = new CompositeDisposable();
    }
}
