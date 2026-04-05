package ru.dahl.messenger.data.entity;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: compiled from: BannerModel.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class UserControls {

    @SerializedName("can_dismiss")
    private final boolean canDismiss;

    public static /* synthetic */ UserControls copy$default(UserControls userControls, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = userControls.canDismiss;
        }
        return userControls.copy(z);
    }

    public final boolean component1() {
        return this.canDismiss;
    }

    public final UserControls copy(boolean z) {
        return new UserControls(z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof UserControls) && this.canDismiss == ((UserControls) obj).canDismiss;
    }

    public int hashCode() {
        return Boolean.hashCode(this.canDismiss);
    }

    public String toString() {
        return "UserControls(canDismiss=" + this.canDismiss + ")";
    }

    public UserControls(boolean z) {
        this.canDismiss = z;
    }

    public final boolean getCanDismiss() {
        return this.canDismiss;
    }
}
