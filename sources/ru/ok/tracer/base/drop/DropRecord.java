package ru.ok.tracer.base.drop;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DropRecord.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class DropRecord {
    private final int count;
    private final String event;
    private final String reason;

    public DropRecord(String event, String reason, int i) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.event = event;
        this.reason = reason;
        this.count = i;
    }

    public final String getEvent$tracer_base_release() {
        return this.event;
    }

    public final String getReason$tracer_base_release() {
        return this.reason;
    }

    public final int getCount$tracer_base_release() {
        return this.count;
    }

    public final DropRecord copyIncrementCount$tracer_base_release(int i) {
        return new DropRecord(this.event, this.reason, this.count + i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof DropRecord) {
            DropRecord dropRecord = (DropRecord) obj;
            if (Intrinsics.areEqual(this.event, dropRecord.event) && Intrinsics.areEqual(this.reason, dropRecord.reason) && this.count == dropRecord.count) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (((this.event.hashCode() * 31) + this.reason.hashCode()) * 31) + this.count;
    }

    public String toString() {
        return "DropRecord(event='" + this.event + "', reason='" + this.reason + "', count=" + this.count + ')';
    }
}
