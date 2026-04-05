package ru.dahl.messenger.data.entity;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BlacklistObject.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class BlacklistResponseObject {

    @SerializedName("blacklisted")
    private final List<Target> blacklisted;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BlacklistResponseObject copy$default(BlacklistResponseObject blacklistResponseObject, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = blacklistResponseObject.blacklisted;
        }
        return blacklistResponseObject.copy(list);
    }

    public final List<Target> component1() {
        return this.blacklisted;
    }

    public final BlacklistResponseObject copy(List<Target> blacklisted) {
        Intrinsics.checkNotNullParameter(blacklisted, "blacklisted");
        return new BlacklistResponseObject(blacklisted);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof BlacklistResponseObject) && Intrinsics.areEqual(this.blacklisted, ((BlacklistResponseObject) obj).blacklisted);
    }

    public int hashCode() {
        return this.blacklisted.hashCode();
    }

    public String toString() {
        return "BlacklistResponseObject(blacklisted=" + this.blacklisted + ")";
    }

    public BlacklistResponseObject(List<Target> blacklisted) {
        Intrinsics.checkNotNullParameter(blacklisted, "blacklisted");
        this.blacklisted = blacklisted;
    }

    public final List<Target> getBlacklisted() {
        return this.blacklisted;
    }
}
