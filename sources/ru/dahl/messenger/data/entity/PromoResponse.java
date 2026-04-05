package ru.dahl.messenger.data.entity;

import com.google.gson.annotations.SerializedName;
import j$.time.Instant;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BannerModel.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class PromoResponse {

    @SerializedName("data")
    private final PromoData data;

    @SerializedName("end_at")
    private final Instant expiresAt;

    @SerializedName("promo_id")
    private final String promoId;

    @SerializedName("start_at")
    private final Instant startsAt;

    public static /* synthetic */ PromoResponse copy$default(PromoResponse promoResponse, String str, Instant instant, Instant instant2, PromoData promoData, int i, Object obj) {
        if ((i & 1) != 0) {
            str = promoResponse.promoId;
        }
        if ((i & 2) != 0) {
            instant = promoResponse.startsAt;
        }
        if ((i & 4) != 0) {
            instant2 = promoResponse.expiresAt;
        }
        if ((i & 8) != 0) {
            promoData = promoResponse.data;
        }
        return promoResponse.copy(str, instant, instant2, promoData);
    }

    public final String component1() {
        return this.promoId;
    }

    public final Instant component2() {
        return this.startsAt;
    }

    public final Instant component3() {
        return this.expiresAt;
    }

    public final PromoData component4() {
        return this.data;
    }

    public final PromoResponse copy(String promoId, Instant startsAt, Instant expiresAt, PromoData data) {
        Intrinsics.checkNotNullParameter(promoId, "promoId");
        Intrinsics.checkNotNullParameter(startsAt, "startsAt");
        Intrinsics.checkNotNullParameter(expiresAt, "expiresAt");
        Intrinsics.checkNotNullParameter(data, "data");
        return new PromoResponse(promoId, startsAt, expiresAt, data);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PromoResponse)) {
            return false;
        }
        PromoResponse promoResponse = (PromoResponse) obj;
        return Intrinsics.areEqual(this.promoId, promoResponse.promoId) && Intrinsics.areEqual(this.startsAt, promoResponse.startsAt) && Intrinsics.areEqual(this.expiresAt, promoResponse.expiresAt) && Intrinsics.areEqual(this.data, promoResponse.data);
    }

    public int hashCode() {
        return (((((this.promoId.hashCode() * 31) + this.startsAt.hashCode()) * 31) + this.expiresAt.hashCode()) * 31) + this.data.hashCode();
    }

    public String toString() {
        return "PromoResponse(promoId=" + this.promoId + ", startsAt=" + this.startsAt + ", expiresAt=" + this.expiresAt + ", data=" + this.data + ")";
    }

    public PromoResponse(String promoId, Instant startsAt, Instant expiresAt, PromoData data) {
        Intrinsics.checkNotNullParameter(promoId, "promoId");
        Intrinsics.checkNotNullParameter(startsAt, "startsAt");
        Intrinsics.checkNotNullParameter(expiresAt, "expiresAt");
        Intrinsics.checkNotNullParameter(data, "data");
        this.promoId = promoId;
        this.startsAt = startsAt;
        this.expiresAt = expiresAt;
        this.data = data;
    }

    public final String getPromoId() {
        return this.promoId;
    }

    public final Instant getStartsAt() {
        return this.startsAt;
    }

    public final Instant getExpiresAt() {
        return this.expiresAt;
    }

    public final PromoData getData() {
        return this.data;
    }
}
