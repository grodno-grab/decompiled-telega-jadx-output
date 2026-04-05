package ru.dahl.messenger.data.entity;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Service.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class Config {

    @SerializedName("whitelist")
    private final ParentalControlList parentalControlList;

    public static /* synthetic */ Config copy$default(Config config, ParentalControlList parentalControlList, int i, Object obj) {
        if ((i & 1) != 0) {
            parentalControlList = config.parentalControlList;
        }
        return config.copy(parentalControlList);
    }

    public final ParentalControlList component1() {
        return this.parentalControlList;
    }

    public final Config copy(ParentalControlList parentalControlList) {
        return new Config(parentalControlList);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof Config) && Intrinsics.areEqual(this.parentalControlList, ((Config) obj).parentalControlList);
    }

    public int hashCode() {
        ParentalControlList parentalControlList = this.parentalControlList;
        if (parentalControlList == null) {
            return 0;
        }
        return parentalControlList.hashCode();
    }

    public String toString() {
        return "Config(parentalControlList=" + this.parentalControlList + ")";
    }

    public Config(ParentalControlList parentalControlList) {
        this.parentalControlList = parentalControlList;
    }

    public final ParentalControlList getParentalControlList() {
        return this.parentalControlList;
    }
}
