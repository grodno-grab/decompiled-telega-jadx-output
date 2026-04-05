package ru.ok.android.webrtc.stat.cpu.ram;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class MemoryInfo {
    public final Long a;
    public final Long b;

    public MemoryInfo(Long l, Long l2) {
        this.a = l;
        this.b = l2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MemoryInfo)) {
            return false;
        }
        MemoryInfo memoryInfo = (MemoryInfo) obj;
        return Intrinsics.areEqual(this.a, memoryInfo.a) && Intrinsics.areEqual(this.b, memoryInfo.b);
    }

    public final Long getMemoryUsageKbAvg() {
        return this.b;
    }

    public final Long getMemoryUsageKbMax() {
        return this.a;
    }

    public int hashCode() {
        Long l = this.a;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.b;
        return iHashCode + (l2 != null ? l2.hashCode() : 0);
    }

    public String toString() {
        return "MemoryInfo(memoryUsageKbMax=" + this.a + ", memoryUsageKbAvg=" + this.b + ")";
    }
}
