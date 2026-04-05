package ru.dahl.messenger.data.entity;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ExtraInfo.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class ExtraInfo {

    @SerializedName("last_online_at")
    private final String lastOnline;

    @SerializedName("subscriber_count")
    private final Long subscriberCount;

    /* JADX WARN: Multi-variable type inference failed */
    public ExtraInfo() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ ExtraInfo copy$default(ExtraInfo extraInfo, Long l, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            l = extraInfo.subscriberCount;
        }
        if ((i & 2) != 0) {
            str = extraInfo.lastOnline;
        }
        return extraInfo.copy(l, str);
    }

    public final Long component1() {
        return this.subscriberCount;
    }

    public final String component2() {
        return this.lastOnline;
    }

    public final ExtraInfo copy(Long l, String str) {
        return new ExtraInfo(l, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ExtraInfo)) {
            return false;
        }
        ExtraInfo extraInfo = (ExtraInfo) obj;
        return Intrinsics.areEqual(this.subscriberCount, extraInfo.subscriberCount) && Intrinsics.areEqual(this.lastOnline, extraInfo.lastOnline);
    }

    public int hashCode() {
        Long l = this.subscriberCount;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.lastOnline;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "ExtraInfo(subscriberCount=" + this.subscriberCount + ", lastOnline=" + this.lastOnline + ")";
    }

    public ExtraInfo(Long l, String str) {
        this.subscriberCount = l;
        this.lastOnline = str;
    }

    public /* synthetic */ ExtraInfo(Long l, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : l, (i & 2) != 0 ? null : str);
    }

    public final Long getSubscriberCount() {
        return this.subscriberCount;
    }

    public final String getLastOnline() {
        return this.lastOnline;
    }
}
