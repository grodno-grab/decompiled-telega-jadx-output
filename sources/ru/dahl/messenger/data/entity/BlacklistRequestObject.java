package ru.dahl.messenger.data.entity;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BlacklistObject.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class BlacklistRequestObject {

    @SerializedName("targets")
    private final List<Target> targets;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BlacklistRequestObject copy$default(BlacklistRequestObject blacklistRequestObject, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = blacklistRequestObject.targets;
        }
        return blacklistRequestObject.copy(list);
    }

    public final List<Target> component1() {
        return this.targets;
    }

    public final BlacklistRequestObject copy(List<Target> targets) {
        Intrinsics.checkNotNullParameter(targets, "targets");
        return new BlacklistRequestObject(targets);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof BlacklistRequestObject) && Intrinsics.areEqual(this.targets, ((BlacklistRequestObject) obj).targets);
    }

    public int hashCode() {
        return this.targets.hashCode();
    }

    public String toString() {
        return "BlacklistRequestObject(targets=" + this.targets + ")";
    }

    public BlacklistRequestObject(List<Target> targets) {
        Intrinsics.checkNotNullParameter(targets, "targets");
        this.targets = targets;
    }

    public final List<Target> getTargets() {
        return this.targets;
    }
}
