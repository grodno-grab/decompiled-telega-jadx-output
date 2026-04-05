package ru.dahl.messenger.data.entity;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ReferrerData.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class ReferrerData {

    @SerializedName("referrer_uuid")
    private final String uuid;

    public static /* synthetic */ ReferrerData copy$default(ReferrerData referrerData, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = referrerData.uuid;
        }
        return referrerData.copy(str);
    }

    public final String component1() {
        return this.uuid;
    }

    public final ReferrerData copy(String uuid) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        return new ReferrerData(uuid);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ReferrerData) && Intrinsics.areEqual(this.uuid, ((ReferrerData) obj).uuid);
    }

    public int hashCode() {
        return this.uuid.hashCode();
    }

    public String toString() {
        return "ReferrerData(uuid=" + this.uuid + ")";
    }

    public ReferrerData(String uuid) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        this.uuid = uuid;
    }

    public final String getUuid() {
        return this.uuid;
    }
}
