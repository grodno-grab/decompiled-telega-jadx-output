package ru.dahl.messenger.data.entity;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TelegaConfigResponse.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class TelegaConfigResponse {

    @SerializedName("session_config")
    private final TelegaSessionConfig settingsConfig;

    @SerializedName("user_config")
    private final TelegaUserConfig userConfig;

    /* JADX WARN: Multi-variable type inference failed */
    public TelegaConfigResponse() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ TelegaConfigResponse copy$default(TelegaConfigResponse telegaConfigResponse, TelegaSessionConfig telegaSessionConfig, TelegaUserConfig telegaUserConfig, int i, Object obj) {
        if ((i & 1) != 0) {
            telegaSessionConfig = telegaConfigResponse.settingsConfig;
        }
        if ((i & 2) != 0) {
            telegaUserConfig = telegaConfigResponse.userConfig;
        }
        return telegaConfigResponse.copy(telegaSessionConfig, telegaUserConfig);
    }

    public final TelegaSessionConfig component1() {
        return this.settingsConfig;
    }

    public final TelegaUserConfig component2() {
        return this.userConfig;
    }

    public final TelegaConfigResponse copy(TelegaSessionConfig settingsConfig, TelegaUserConfig userConfig) {
        Intrinsics.checkNotNullParameter(settingsConfig, "settingsConfig");
        Intrinsics.checkNotNullParameter(userConfig, "userConfig");
        return new TelegaConfigResponse(settingsConfig, userConfig);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TelegaConfigResponse)) {
            return false;
        }
        TelegaConfigResponse telegaConfigResponse = (TelegaConfigResponse) obj;
        return Intrinsics.areEqual(this.settingsConfig, telegaConfigResponse.settingsConfig) && Intrinsics.areEqual(this.userConfig, telegaConfigResponse.userConfig);
    }

    public int hashCode() {
        return (this.settingsConfig.hashCode() * 31) + this.userConfig.hashCode();
    }

    public String toString() {
        return "TelegaConfigResponse(settingsConfig=" + this.settingsConfig + ", userConfig=" + this.userConfig + ")";
    }

    public TelegaConfigResponse(TelegaSessionConfig settingsConfig, TelegaUserConfig userConfig) {
        Intrinsics.checkNotNullParameter(settingsConfig, "settingsConfig");
        Intrinsics.checkNotNullParameter(userConfig, "userConfig");
        this.settingsConfig = settingsConfig;
        this.userConfig = userConfig;
    }

    public /* synthetic */ TelegaConfigResponse(TelegaSessionConfig telegaSessionConfig, TelegaUserConfig telegaUserConfig, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new TelegaSessionConfig(null, false, 3, null) : telegaSessionConfig, (i & 2) != 0 ? new TelegaUserConfig(null, false, false, 7, null) : telegaUserConfig);
    }

    public final TelegaSessionConfig getSettingsConfig() {
        return this.settingsConfig;
    }

    public final TelegaUserConfig getUserConfig() {
        return this.userConfig;
    }
}
