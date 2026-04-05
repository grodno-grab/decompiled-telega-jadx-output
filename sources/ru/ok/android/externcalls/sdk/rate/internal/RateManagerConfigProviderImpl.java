package ru.ok.android.externcalls.sdk.rate.internal;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import ru.ok.android.externcalls.sdk.api.RemoteSettings;
import ru.ok.android.externcalls.sdk.config.BaseConfigProvider;
import ru.ok.android.externcalls.sdk.ext.JsonExtKt;
import ru.ok.android.externcalls.sdk.rate.RateManagerConfig;
import ru.ok.android.externcalls.sdk.rate.RateManagerConfigProvider;
import ru.ok.android.externcalls.sdk.rate.connection.CandidateTypeHintConfig;
import ru.ok.android.externcalls.sdk.rate.loss.LossHintConfig;
import ru.ok.android.externcalls.sdk.rate.rtt.RttRateHintConfig;
import ru.ok.android.webrtc.RTCLog;

/* JADX INFO: compiled from: RateManagerConfigProviderImpl.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class RateManagerConfigProviderImpl extends BaseConfigProvider implements RateManagerConfigProvider {
    private static final Companion Companion = new Companion(null);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RateManagerConfigProviderImpl(RemoteSettings settings, RTCLog log) {
        super(settings, log, "android.rating.limits", new RateManagerConfig(null, null, null, null, 15, null), "RateManager");
        Intrinsics.checkNotNullParameter(settings, "settings");
        Intrinsics.checkNotNullParameter(log, "log");
    }

    @Override // ru.ok.android.externcalls.sdk.config.BaseConfigProvider
    public RateManagerConfig parseConfig(String config) {
        Intrinsics.checkNotNullParameter(config, "config");
        JSONObject jSONObject = new JSONObject(config);
        return new RateManagerConfig(new RttRateHintConfig(JsonExtKt.getLongOrNull(jSONObject, "rtt"), 0, 2, null), new LossHintConfig(JsonExtKt.getLongOrNull(jSONObject, "audio_loss"), JsonExtKt.getLongOrNull(jSONObject, "video_loss"), 0, 0, 12, null), getCandidateTypeConfig(jSONObject, "candidate_type"), getCandidateTypeConfig(jSONObject, "candidate_type_s"));
    }

    private final CandidateTypeHintConfig getCandidateTypeConfig(JSONObject jSONObject, String str) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(str);
        if (jSONObjectOptJSONObject != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator it = CollectionsKt.listOf((Object[]) new String[]{"host", "relay", "srflx", "prflx"}).iterator();
            while (it.hasNext()) {
                getAndPut(linkedHashMap, jSONObjectOptJSONObject, (String) it.next());
            }
            return new CandidateTypeHintConfig(linkedHashMap);
        }
        return new CandidateTypeHintConfig(null, 1, null);
    }

    private final void getAndPut(Map map, JSONObject jSONObject, String str) {
        Long longOrNull = JsonExtKt.getLongOrNull(jSONObject, str);
        if (longOrNull != null) {
            map.put(str, Long.valueOf(longOrNull.longValue()));
        }
    }

    /* JADX INFO: compiled from: RateManagerConfigProviderImpl.kt */
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
