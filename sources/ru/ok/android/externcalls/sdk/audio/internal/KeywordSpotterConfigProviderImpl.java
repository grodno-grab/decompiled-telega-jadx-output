package ru.ok.android.externcalls.sdk.audio.internal;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import ru.ok.android.externcalls.sdk.api.RemoteSettings;
import ru.ok.android.externcalls.sdk.audio.KeywordSpotterManager;
import ru.ok.android.externcalls.sdk.config.BaseConfigProvider;
import ru.ok.android.externcalls.sdk.ext.JsonExtKt;
import ru.ok.android.webrtc.RTCLog;

/* JADX INFO: compiled from: KeywordSpotterConfigProviderImpl.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class KeywordSpotterConfigProviderImpl extends BaseConfigProvider implements KeywordSpotterConfigProvider {
    private static final Companion Companion = new Companion(null);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeywordSpotterConfigProviderImpl(RemoteSettings settings, RTCLog log) {
        super(settings, log, "android.wordspotter.config", new KeywordSpotterManager.KeywordSpotterConfig(null, 1, null), "KeywordSpotterManagerImpl");
        Intrinsics.checkNotNullParameter(settings, "settings");
        Intrinsics.checkNotNullParameter(log, "log");
    }

    @Override // ru.ok.android.externcalls.sdk.config.BaseConfigProvider
    public KeywordSpotterManager.KeywordSpotterConfig parseConfig(String config) {
        Intrinsics.checkNotNullParameter(config, "config");
        return new KeywordSpotterManager.KeywordSpotterConfig(JsonExtKt.getLongOrNull(new JSONObject(config), "turn_off_in_ms"));
    }

    /* JADX INFO: compiled from: KeywordSpotterConfigProviderImpl.kt */
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
