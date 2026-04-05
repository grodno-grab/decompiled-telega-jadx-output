package ru.dahl.messenger.remoteconfig;

import com.google.firebase.remoteconfig.ConfigUpdate;
import com.google.firebase.remoteconfig.ConfigUpdateListener;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigException;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigSettings;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.dahl.messenger.R;

/* JADX INFO: compiled from: RemoteConfig.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class FirebaseRemoteConfigImpl implements RemoteConfig {
    private final FirebaseRemoteConfig firebaseRemoteConfig;

    /* JADX WARN: Multi-variable type inference failed */
    public FirebaseRemoteConfigImpl() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public FirebaseRemoteConfigImpl(FirebaseRemoteConfig firebaseRemoteConfig) {
        Intrinsics.checkNotNullParameter(firebaseRemoteConfig, "firebaseRemoteConfig");
        this.firebaseRemoteConfig = firebaseRemoteConfig;
        FirebaseRemoteConfigSettings firebaseRemoteConfigSettingsBuild = new FirebaseRemoteConfigSettings.Builder().setMinimumFetchIntervalInSeconds(3600L).build();
        Intrinsics.checkNotNullExpressionValue(firebaseRemoteConfigSettingsBuild, "build(...)");
        firebaseRemoteConfig.setConfigSettingsAsync(firebaseRemoteConfigSettingsBuild);
        firebaseRemoteConfig.setDefaultsAsync(R.xml.remote_config_defaults);
        firebaseRemoteConfig.fetchAndActivate();
        firebaseRemoteConfig.addOnConfigUpdateListener(new ConfigUpdateListener() { // from class: ru.dahl.messenger.remoteconfig.FirebaseRemoteConfigImpl.1
            @Override // com.google.firebase.remoteconfig.ConfigUpdateListener
            public void onUpdate(ConfigUpdate configUpdate) {
                Intrinsics.checkNotNullParameter(configUpdate, "configUpdate");
                FirebaseRemoteConfigImpl.this.firebaseRemoteConfig.activate();
            }

            @Override // com.google.firebase.remoteconfig.ConfigUpdateListener
            public void onError(FirebaseRemoteConfigException error) {
                Intrinsics.checkNotNullParameter(error, "error");
                FirebaseRemoteConfigImpl.this.firebaseRemoteConfig.fetchAndActivate();
            }
        });
    }

    public /* synthetic */ FirebaseRemoteConfigImpl(FirebaseRemoteConfig firebaseRemoteConfig, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? FirebaseRemoteConfig.getInstance() : firebaseRemoteConfig);
    }

    @Override // ru.dahl.messenger.remoteconfig.RemoteConfig
    public void fetchAndActivate(long j) {
        FirebaseRemoteConfigSettings firebaseRemoteConfigSettingsBuild = new FirebaseRemoteConfigSettings.Builder().setMinimumFetchIntervalInSeconds(j).build();
        Intrinsics.checkNotNullExpressionValue(firebaseRemoteConfigSettingsBuild, "build(...)");
        this.firebaseRemoteConfig.setConfigSettingsAsync(firebaseRemoteConfigSettingsBuild);
        this.firebaseRemoteConfig.fetchAndActivate();
    }

    @Override // ru.dahl.messenger.remoteconfig.RemoteConfig
    public boolean getBoolean(String key, boolean z) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.firebaseRemoteConfig.getBoolean(key);
    }

    @Override // ru.dahl.messenger.remoteconfig.RemoteConfig
    public String getString(String key, String defaultValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        String string = this.firebaseRemoteConfig.getString(key);
        Intrinsics.checkNotNull(string);
        if (string.length() == 0) {
            string = null;
        }
        return string == null ? defaultValue : string;
    }

    @Override // ru.dahl.messenger.remoteconfig.RemoteConfig
    public long getLong(String key, long j) {
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            return this.firebaseRemoteConfig.getLong(key);
        } catch (NumberFormatException unused) {
            return j;
        }
    }

    @Override // ru.dahl.messenger.remoteconfig.RemoteConfig
    public double getDouble(String key, double d) {
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            return this.firebaseRemoteConfig.getDouble(key);
        } catch (NumberFormatException unused) {
            return d;
        }
    }
}
