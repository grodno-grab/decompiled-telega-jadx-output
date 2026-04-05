package ru.ok.android.externcalls.sdk.ml.config;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import ru.ok.android.externcalls.sdk.api.RemoteSettings;
import ru.ok.android.externcalls.sdk.config.BaseConfigProvider;
import ru.ok.android.externcalls.sdk.ext.JsonExtKt;
import ru.ok.android.webrtc.RTCLog;

/* JADX INFO: compiled from: KwsFeaturesConfigProviderImpl.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class KwsFeaturesConfigProviderImpl extends BaseConfigProvider implements MLFeaturesConfigProvider {
    private static final Companion Companion = new Companion(null);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KwsFeaturesConfigProviderImpl(RemoteSettings settings, RTCLog log, String configKey) {
        super(settings, log, configKey, new MLFeatureConfig(null, null, false, 7, null), "MLFeaturesConfigProviderImpl");
        Intrinsics.checkNotNullParameter(settings, "settings");
        Intrinsics.checkNotNullParameter(log, "log");
        Intrinsics.checkNotNullParameter(configKey, "configKey");
    }

    @Override // ru.ok.android.externcalls.sdk.config.BaseConfigProvider
    public MLFeatureConfig parseConfig(String config) {
        Intrinsics.checkNotNullParameter(config, "config");
        JSONObject jSONObject = new JSONObject(config);
        return new MLFeatureConfig(JsonExtKt.getStringOrDefault(jSONObject, "url", ""), JsonExtKt.getStringOrDefault(jSONObject, "cs", ""), JsonExtKt.getBooleanOrDefault(jSONObject, "use", true));
    }

    /* JADX INFO: compiled from: KwsFeaturesConfigProviderImpl.kt */
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
