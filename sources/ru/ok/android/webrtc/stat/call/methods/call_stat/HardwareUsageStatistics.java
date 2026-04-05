package ru.ok.android.webrtc.stat.call.methods.call_stat;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.analytics.events.EventItemsMap;
import ru.ok.android.webrtc.stat.cpu.CpuInfo;
import ru.ok.android.webrtc.stat.cpu.ram.MemoryInfo;
import ru.ok.android.webrtc.stat.scheme.CallStatMetric;
import ru.ok.android.webrtc.utils.MemoryUnitConverterKt;

/* JADX INFO: loaded from: classes5.dex */
public final class HardwareUsageStatistics {
    public final void addStats(CpuInfo cpuInfo, MemoryInfo memoryInfo, EventItemsMap map) {
        Intrinsics.checkNotNullParameter(cpuInfo, "cpuInfo");
        Intrinsics.checkNotNullParameter(memoryInfo, "memoryInfo");
        Intrinsics.checkNotNullParameter(map, "map");
        Float usageFraction = cpuInfo.getUsageFraction();
        if (usageFraction != null) {
            map.set(CallStatMetric.CpuUsagePercentTotal.getKey(), Long.valueOf((long) (usageFraction.floatValue() * 100)));
        }
        map.set(CallStatMetric.CpuScoreMax.getKey(), cpuInfo.getCpuMaxScore());
        map.set(CallStatMetric.CpuScoreAvg.getKey(), cpuInfo.getCpuAvgScore());
        map.set(CallStatMetric.CpuHardwareConcurrency.getKey(), Integer.valueOf(cpuInfo.getCountLogicalCpuCores()));
        map.set(CallStatMetric.MemoryUsageMbMax.getKey(), MemoryUnitConverterKt.kbToMb(memoryInfo.getMemoryUsageKbMax()));
        map.set(CallStatMetric.MemoryUsageMbAvg.getKey(), MemoryUnitConverterKt.kbToMb(memoryInfo.getMemoryUsageKbAvg()));
    }
}
