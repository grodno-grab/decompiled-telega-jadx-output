package ru.dahl.messenger.data.entity;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BannerModel.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class Appearance {

    @SerializedName("custom_colors")
    private final CustomColors customColors;

    @SerializedName("theme_type")
    private final String themeType;

    public static /* synthetic */ Appearance copy$default(Appearance appearance, String str, CustomColors customColors, int i, Object obj) {
        if ((i & 1) != 0) {
            str = appearance.themeType;
        }
        if ((i & 2) != 0) {
            customColors = appearance.customColors;
        }
        return appearance.copy(str, customColors);
    }

    public final String component1() {
        return this.themeType;
    }

    public final CustomColors component2() {
        return this.customColors;
    }

    public final Appearance copy(String themeType, CustomColors customColors) {
        Intrinsics.checkNotNullParameter(themeType, "themeType");
        return new Appearance(themeType, customColors);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Appearance)) {
            return false;
        }
        Appearance appearance = (Appearance) obj;
        return Intrinsics.areEqual(this.themeType, appearance.themeType) && Intrinsics.areEqual(this.customColors, appearance.customColors);
    }

    public int hashCode() {
        int iHashCode = this.themeType.hashCode() * 31;
        CustomColors customColors = this.customColors;
        return iHashCode + (customColors == null ? 0 : customColors.hashCode());
    }

    public String toString() {
        return "Appearance(themeType=" + this.themeType + ", customColors=" + this.customColors + ")";
    }

    public Appearance(String themeType, CustomColors customColors) {
        Intrinsics.checkNotNullParameter(themeType, "themeType");
        this.themeType = themeType;
        this.customColors = customColors;
    }

    public /* synthetic */ Appearance(String str, CustomColors customColors, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : customColors);
    }

    public final String getThemeType() {
        return this.themeType;
    }

    public final CustomColors getCustomColors() {
        return this.customColors;
    }
}
