package ru.dahl.messenger.data.entity;

import com.google.gson.annotations.SerializedName;
import j$.time.Instant;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BannerModel.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class PromoDataWithExpiration {

    @SerializedName("end_at")
    private final Instant expiresAt;

    @SerializedName("promo_data")
    private final PromoData promoData;

    @SerializedName("start_at")
    private final Instant startsAt;

    public static /* synthetic */ PromoDataWithExpiration copy$default(PromoDataWithExpiration promoDataWithExpiration, Instant instant, Instant instant2, PromoData promoData, int i, Object obj) {
        if ((i & 1) != 0) {
            instant = promoDataWithExpiration.startsAt;
        }
        if ((i & 2) != 0) {
            instant2 = promoDataWithExpiration.expiresAt;
        }
        if ((i & 4) != 0) {
            promoData = promoDataWithExpiration.promoData;
        }
        return promoDataWithExpiration.copy(instant, instant2, promoData);
    }

    public final Instant component1() {
        return this.startsAt;
    }

    public final Instant component2() {
        return this.expiresAt;
    }

    public final PromoData component3() {
        return this.promoData;
    }

    public final PromoDataWithExpiration copy(Instant startsAt, Instant expiresAt, PromoData promoData) {
        Intrinsics.checkNotNullParameter(startsAt, "startsAt");
        Intrinsics.checkNotNullParameter(expiresAt, "expiresAt");
        Intrinsics.checkNotNullParameter(promoData, "promoData");
        return new PromoDataWithExpiration(startsAt, expiresAt, promoData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PromoDataWithExpiration)) {
            return false;
        }
        PromoDataWithExpiration promoDataWithExpiration = (PromoDataWithExpiration) obj;
        return Intrinsics.areEqual(this.startsAt, promoDataWithExpiration.startsAt) && Intrinsics.areEqual(this.expiresAt, promoDataWithExpiration.expiresAt) && Intrinsics.areEqual(this.promoData, promoDataWithExpiration.promoData);
    }

    public int hashCode() {
        return (((this.startsAt.hashCode() * 31) + this.expiresAt.hashCode()) * 31) + this.promoData.hashCode();
    }

    public String toString() {
        return "PromoDataWithExpiration(startsAt=" + this.startsAt + ", expiresAt=" + this.expiresAt + ", promoData=" + this.promoData + ")";
    }

    public PromoDataWithExpiration(Instant startsAt, Instant expiresAt, PromoData promoData) {
        Intrinsics.checkNotNullParameter(startsAt, "startsAt");
        Intrinsics.checkNotNullParameter(expiresAt, "expiresAt");
        Intrinsics.checkNotNullParameter(promoData, "promoData");
        this.startsAt = startsAt;
        this.expiresAt = expiresAt;
        this.promoData = promoData;
    }

    public final Instant getStartsAt() {
        return this.startsAt;
    }

    public final Instant getExpiresAt() {
        return this.expiresAt;
    }

    public final PromoData getPromoData() {
        return this.promoData;
    }
}
