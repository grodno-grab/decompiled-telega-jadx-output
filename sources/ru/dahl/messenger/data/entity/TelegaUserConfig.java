package ru.dahl.messenger.data.entity;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.dahl.messenger.settings.DahlSettingsKeys;

/* JADX INFO: compiled from: TelegaUserConfig.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class TelegaUserConfig {

    @SerializedName(DahlSettingsKeys.FILTER_ENABLED_KEY)
    private final boolean blacklistFilterEnabled;

    @SerializedName("invite_friend_enabled")
    private final boolean inviteFriendEnabled;

    @SerializedName("view_mode")
    private final String viewMode;

    public TelegaUserConfig() {
        this(null, false, false, 7, null);
    }

    public static /* synthetic */ TelegaUserConfig copy$default(TelegaUserConfig telegaUserConfig, String str, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = telegaUserConfig.viewMode;
        }
        if ((i & 2) != 0) {
            z = telegaUserConfig.blacklistFilterEnabled;
        }
        if ((i & 4) != 0) {
            z2 = telegaUserConfig.inviteFriendEnabled;
        }
        return telegaUserConfig.copy(str, z, z2);
    }

    public final String component1() {
        return this.viewMode;
    }

    public final boolean component2() {
        return this.blacklistFilterEnabled;
    }

    public final boolean component3() {
        return this.inviteFriendEnabled;
    }

    public final TelegaUserConfig copy(String viewMode, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(viewMode, "viewMode");
        return new TelegaUserConfig(viewMode, z, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TelegaUserConfig)) {
            return false;
        }
        TelegaUserConfig telegaUserConfig = (TelegaUserConfig) obj;
        return Intrinsics.areEqual(this.viewMode, telegaUserConfig.viewMode) && this.blacklistFilterEnabled == telegaUserConfig.blacklistFilterEnabled && this.inviteFriendEnabled == telegaUserConfig.inviteFriendEnabled;
    }

    public int hashCode() {
        return (((this.viewMode.hashCode() * 31) + Boolean.hashCode(this.blacklistFilterEnabled)) * 31) + Boolean.hashCode(this.inviteFriendEnabled);
    }

    public String toString() {
        return "TelegaUserConfig(viewMode=" + this.viewMode + ", blacklistFilterEnabled=" + this.blacklistFilterEnabled + ", inviteFriendEnabled=" + this.inviteFriendEnabled + ")";
    }

    public TelegaUserConfig(String viewMode, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(viewMode, "viewMode");
        this.viewMode = viewMode;
        this.blacklistFilterEnabled = z;
        this.inviteFriendEnabled = z2;
    }

    public /* synthetic */ TelegaUserConfig(String str, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "default" : str, (i & 2) != 0 ? false : z, (i & 4) != 0 ? true : z2);
    }

    public final String getViewMode() {
        return this.viewMode;
    }

    public final boolean getBlacklistFilterEnabled() {
        return this.blacklistFilterEnabled;
    }

    public final boolean getInviteFriendEnabled() {
        return this.inviteFriendEnabled;
    }
}
