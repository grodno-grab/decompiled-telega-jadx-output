package ru.dahl.messenger.data.entity;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BannerModel.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class PromoData {

    @SerializedName("appearance")
    private final Appearance appearance;

    @SerializedName("body_action")
    private final BodyAction bodyAction;

    @SerializedName("description")
    private final String description;

    @SerializedName("image")
    private final Image image;

    @SerializedName("position")
    private final Position position;

    @SerializedName("buttons")
    private final List<PromoButton> promoButtons;

    @SerializedName("title")
    private final String title;

    @SerializedName("user_controls")
    private final UserControls userControls;

    public final Position component1() {
        return this.position;
    }

    public final String component2() {
        return this.title;
    }

    public final String component3() {
        return this.description;
    }

    public final Image component4() {
        return this.image;
    }

    public final BodyAction component5() {
        return this.bodyAction;
    }

    public final List<PromoButton> component6() {
        return this.promoButtons;
    }

    public final UserControls component7() {
        return this.userControls;
    }

    public final Appearance component8() {
        return this.appearance;
    }

    public final PromoData copy(Position position, String title, String str, Image image, BodyAction bodyAction, List<PromoButton> list, UserControls userControls, Appearance appearance) {
        Intrinsics.checkNotNullParameter(position, "position");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(userControls, "userControls");
        Intrinsics.checkNotNullParameter(appearance, "appearance");
        return new PromoData(position, title, str, image, bodyAction, list, userControls, appearance);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PromoData)) {
            return false;
        }
        PromoData promoData = (PromoData) obj;
        return Intrinsics.areEqual(this.position, promoData.position) && Intrinsics.areEqual(this.title, promoData.title) && Intrinsics.areEqual(this.description, promoData.description) && Intrinsics.areEqual(this.image, promoData.image) && Intrinsics.areEqual(this.bodyAction, promoData.bodyAction) && Intrinsics.areEqual(this.promoButtons, promoData.promoButtons) && Intrinsics.areEqual(this.userControls, promoData.userControls) && Intrinsics.areEqual(this.appearance, promoData.appearance);
    }

    public int hashCode() {
        int iHashCode = ((this.position.hashCode() * 31) + this.title.hashCode()) * 31;
        String str = this.description;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Image image = this.image;
        int iHashCode3 = (iHashCode2 + (image == null ? 0 : image.hashCode())) * 31;
        BodyAction bodyAction = this.bodyAction;
        int iHashCode4 = (iHashCode3 + (bodyAction == null ? 0 : bodyAction.hashCode())) * 31;
        List<PromoButton> list = this.promoButtons;
        return ((((iHashCode4 + (list != null ? list.hashCode() : 0)) * 31) + this.userControls.hashCode()) * 31) + this.appearance.hashCode();
    }

    public String toString() {
        return "PromoData(position=" + this.position + ", title=" + this.title + ", description=" + this.description + ", image=" + this.image + ", bodyAction=" + this.bodyAction + ", promoButtons=" + this.promoButtons + ", userControls=" + this.userControls + ", appearance=" + this.appearance + ")";
    }

    public PromoData(Position position, String title, String str, Image image, BodyAction bodyAction, List<PromoButton> list, UserControls userControls, Appearance appearance) {
        Intrinsics.checkNotNullParameter(position, "position");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(userControls, "userControls");
        Intrinsics.checkNotNullParameter(appearance, "appearance");
        this.position = position;
        this.title = title;
        this.description = str;
        this.image = image;
        this.bodyAction = bodyAction;
        this.promoButtons = list;
        this.userControls = userControls;
        this.appearance = appearance;
    }

    public /* synthetic */ PromoData(Position position, String str, String str2, Image image, BodyAction bodyAction, List list, UserControls userControls, Appearance appearance, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(position, str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : image, (i & 16) != 0 ? null : bodyAction, (i & 32) != 0 ? null : list, userControls, appearance);
    }

    public final Position getPosition() {
        return this.position;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getDescription() {
        return this.description;
    }

    public final Image getImage() {
        return this.image;
    }

    public final BodyAction getBodyAction() {
        return this.bodyAction;
    }

    public final List<PromoButton> getPromoButtons() {
        return this.promoButtons;
    }

    public final UserControls getUserControls() {
        return this.userControls;
    }

    public final Appearance getAppearance() {
        return this.appearance;
    }
}
