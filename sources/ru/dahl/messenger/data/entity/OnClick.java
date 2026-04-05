package ru.dahl.messenger.data.entity;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: BannerModel.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class OnClick {

    @SerializedName("action_type")
    private final String actionType;

    @SerializedName("value")
    private final String value;

    public static /* synthetic */ OnClick copy$default(OnClick onClick, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = onClick.actionType;
        }
        if ((i & 2) != 0) {
            str2 = onClick.value;
        }
        return onClick.copy(str, str2);
    }

    public final String component1() {
        return this.actionType;
    }

    public final String component2() {
        return this.value;
    }

    public final OnClick copy(String actionType, String str) {
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        return new OnClick(actionType, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OnClick)) {
            return false;
        }
        OnClick onClick = (OnClick) obj;
        return Intrinsics.areEqual(this.actionType, onClick.actionType) && Intrinsics.areEqual(this.value, onClick.value);
    }

    public int hashCode() {
        int iHashCode = this.actionType.hashCode() * 31;
        String str = this.value;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "OnClick(actionType=" + this.actionType + ", value=" + this.value + ")";
    }

    public OnClick(String actionType, String str) {
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        this.actionType = actionType;
        this.value = str;
    }

    public /* synthetic */ OnClick(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : str2);
    }

    public final String getActionType() {
        return this.actionType;
    }

    public final String getValue() {
        return this.value;
    }
}
