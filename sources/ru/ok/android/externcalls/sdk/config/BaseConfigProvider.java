package ru.ok.android.externcalls.sdk.config;

import io.reactivex.rxjava3.core.Single;
import io.reactivex.rxjava3.functions.Function;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import ru.ok.android.externcalls.sdk.api.RemoteSettings;
import ru.ok.android.webrtc.RTCLog;

/* JADX INFO: compiled from: BaseConfigProvider.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class BaseConfigProvider implements ConfigProvider {
    private final String configKey;
    private final Object defaultConfig;
    private final RTCLog log;
    private final String logTag;
    private final RemoteSettings settings;

    public abstract Object parseConfig(String str);

    public BaseConfigProvider(RemoteSettings settings, RTCLog log, String configKey, Object defaultConfig, String logTag) {
        Intrinsics.checkNotNullParameter(settings, "settings");
        Intrinsics.checkNotNullParameter(log, "log");
        Intrinsics.checkNotNullParameter(configKey, "configKey");
        Intrinsics.checkNotNullParameter(defaultConfig, "defaultConfig");
        Intrinsics.checkNotNullParameter(logTag, "logTag");
        this.settings = settings;
        this.log = log;
        this.configKey = configKey;
        this.defaultConfig = defaultConfig;
        this.logTag = logTag;
    }

    @Override // ru.ok.android.externcalls.sdk.config.ConfigProvider
    public Single getConfig() {
        Single map = this.settings.get(this.configKey).map(new Function() { // from class: ru.ok.android.externcalls.sdk.config.BaseConfigProvider.getConfig.1
            @Override // io.reactivex.rxjava3.functions.Function
            public final Object apply(String configString) {
                Intrinsics.checkNotNullParameter(configString, "configString");
                if (configString.length() == 0) {
                    return BaseConfigProvider.this.defaultConfig;
                }
                try {
                    return BaseConfigProvider.this.parseConfig(configString);
                } catch (JSONException e) {
                    BaseConfigProvider.this.log.reportException(BaseConfigProvider.this.logTag, "Can't parse JSON configuration from " + configString, e);
                    return BaseConfigProvider.this.defaultConfig;
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }
}
