package ru.ok.android.externcalls.sdk.p2prelay;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import ru.ok.android.externcalls.sdk.api.RemoteSettings;
import ru.ok.android.externcalls.sdk.config.BaseConfigProvider;
import ru.ok.android.externcalls.sdk.ext.JsonExtKt;
import ru.ok.android.webrtc.RTCLog;

/* JADX INFO: compiled from: P2PRelaySwitchConfigProviderImpl.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class P2PRelaySwitchConfigProviderImpl extends BaseConfigProvider implements P2PRelaySwitchConfigProvider {
    public static final Companion Companion = new Companion(null);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public P2PRelaySwitchConfigProviderImpl(RemoteSettings settings, RTCLog log) {
        super(settings, log, "android.p2prelay.config", new P2PRelaySwitchConfig(null, 0, 3, null), "P2PRelaySwitchConfigProviderImpl");
        Intrinsics.checkNotNullParameter(settings, "settings");
        Intrinsics.checkNotNullParameter(log, "log");
    }

    @Override // ru.ok.android.externcalls.sdk.config.BaseConfigProvider
    public P2PRelaySwitchConfig parseConfig(String config) {
        Intrinsics.checkNotNullParameter(config, "config");
        JSONObject jSONObject = new JSONObject(config);
        Long longOrNull = JsonExtKt.getLongOrNull(jSONObject, "rtt");
        Integer intOrNull = JsonExtKt.getIntOrNull(jSONObject, "rtt_violation_count");
        return new P2PRelaySwitchConfig(longOrNull, intOrNull != null ? intOrNull.intValue() : 1);
    }

    /* JADX INFO: compiled from: P2PRelaySwitchConfigProviderImpl.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
