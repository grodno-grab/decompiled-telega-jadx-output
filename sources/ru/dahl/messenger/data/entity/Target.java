package ru.dahl.messenger.data.entity;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import ru.dahl.messenger.utils.Tracker;

/* JADX INFO: compiled from: BlacklistObject.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class Target {

    @SerializedName("id")
    private final long id;

    @SerializedName(Tracker.InviteAnalyticsConstants.PARAM_TYPE)
    private final TargetType type;

    public static /* synthetic */ Target copy$default(Target target, TargetType targetType, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            targetType = target.type;
        }
        if ((i & 2) != 0) {
            j = target.id;
        }
        return target.copy(targetType, j);
    }

    public final TargetType component1() {
        return this.type;
    }

    public final long component2() {
        return this.id;
    }

    public final Target copy(TargetType type, long j) {
        Intrinsics.checkNotNullParameter(type, "type");
        return new Target(type, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Target)) {
            return false;
        }
        Target target = (Target) obj;
        return this.type == target.type && this.id == target.id;
    }

    public int hashCode() {
        return (this.type.hashCode() * 31) + Long.hashCode(this.id);
    }

    public String toString() {
        return "Target(type=" + this.type + ", id=" + this.id + ")";
    }

    public Target(TargetType type, long j) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.type = type;
        this.id = j;
    }

    public final TargetType getType() {
        return this.type;
    }

    public final long getId() {
        return this.id;
    }
}
