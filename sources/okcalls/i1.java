package okcalls;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import ru.ok.android.webrtc.stat.cpu.CpuUsagePercentCalculator;

/* JADX INFO: loaded from: classes4.dex */
public final class i1 extends Lambda implements Function0 {
    public final /* synthetic */ CpuUsagePercentCalculator a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i1(CpuUsagePercentCalculator cpuUsagePercentCalculator) {
        super(0);
        this.a = cpuUsagePercentCalculator;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return Float.valueOf(this.a.a.getClockTickHz());
    }
}
