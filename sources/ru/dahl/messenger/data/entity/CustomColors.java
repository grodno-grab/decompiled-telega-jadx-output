package ru.dahl.messenger.data.entity;

import com.google.gson.annotations.SerializedName;
import io.appmetrica.analytics.impl.C0732z2;
import kotlin.KotlinVersion;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BannerModel.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class CustomColors {

    @SerializedName(C0732z2.g)
    private final String background;

    @SerializedName("description_text")
    private final String descriptionText;

    @SerializedName("icon_tint_color")
    private final String iconTintColor;

    @SerializedName("primary_button_background")
    private final String primaryButtonBackground;

    @SerializedName("primary_button_text")
    private final String primaryButtonText;

    @SerializedName("secondary_button_background")
    private final String secondaryButtonBackground;

    @SerializedName("secondary_button_text")
    private final String secondaryButtonText;

    @SerializedName("title_text")
    private final String titleText;

    public CustomColors() {
        this(null, null, null, null, null, null, null, null, KotlinVersion.MAX_COMPONENT_VALUE, null);
    }

    public final String component1() {
        return this.background;
    }

    public final String component2() {
        return this.titleText;
    }

    public final String component3() {
        return this.descriptionText;
    }

    public final String component4() {
        return this.primaryButtonBackground;
    }

    public final String component5() {
        return this.secondaryButtonBackground;
    }

    public final String component6() {
        return this.primaryButtonText;
    }

    public final String component7() {
        return this.secondaryButtonText;
    }

    public final String component8() {
        return this.iconTintColor;
    }

    public final CustomColors copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        return new CustomColors(str, str2, str3, str4, str5, str6, str7, str8);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CustomColors)) {
            return false;
        }
        CustomColors customColors = (CustomColors) obj;
        return Intrinsics.areEqual(this.background, customColors.background) && Intrinsics.areEqual(this.titleText, customColors.titleText) && Intrinsics.areEqual(this.descriptionText, customColors.descriptionText) && Intrinsics.areEqual(this.primaryButtonBackground, customColors.primaryButtonBackground) && Intrinsics.areEqual(this.secondaryButtonBackground, customColors.secondaryButtonBackground) && Intrinsics.areEqual(this.primaryButtonText, customColors.primaryButtonText) && Intrinsics.areEqual(this.secondaryButtonText, customColors.secondaryButtonText) && Intrinsics.areEqual(this.iconTintColor, customColors.iconTintColor);
    }

    public int hashCode() {
        String str = this.background;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.titleText;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.descriptionText;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.primaryButtonBackground;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.secondaryButtonBackground;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.primaryButtonText;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.secondaryButtonText;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.iconTintColor;
        return iHashCode7 + (str8 != null ? str8.hashCode() : 0);
    }

    public String toString() {
        return "CustomColors(background=" + this.background + ", titleText=" + this.titleText + ", descriptionText=" + this.descriptionText + ", primaryButtonBackground=" + this.primaryButtonBackground + ", secondaryButtonBackground=" + this.secondaryButtonBackground + ", primaryButtonText=" + this.primaryButtonText + ", secondaryButtonText=" + this.secondaryButtonText + ", iconTintColor=" + this.iconTintColor + ")";
    }

    public CustomColors(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        this.background = str;
        this.titleText = str2;
        this.descriptionText = str3;
        this.primaryButtonBackground = str4;
        this.secondaryButtonBackground = str5;
        this.primaryButtonText = str6;
        this.secondaryButtonText = str7;
        this.iconTintColor = str8;
    }

    public /* synthetic */ CustomColors(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : str6, (i & 64) != 0 ? null : str7, (i & 128) == 0 ? str8 : null);
    }

    public final String getBackground() {
        return this.background;
    }

    public final String getTitleText() {
        return this.titleText;
    }

    public final String getDescriptionText() {
        return this.descriptionText;
    }

    public final String getPrimaryButtonBackground() {
        return this.primaryButtonBackground;
    }

    public final String getSecondaryButtonBackground() {
        return this.secondaryButtonBackground;
    }

    public final String getPrimaryButtonText() {
        return this.primaryButtonText;
    }

    public final String getSecondaryButtonText() {
        return this.secondaryButtonText;
    }

    public final String getIconTintColor() {
        return this.iconTintColor;
    }
}
