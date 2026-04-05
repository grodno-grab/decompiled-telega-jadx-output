package ru.ok.tracer.base.commands;

import android.util.Log;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONObject;
import ru.ok.tracer.base.limits.TracerFeatureLimits;

/* JADX INFO: compiled from: CommandsHandler.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class CommandsHandler {
    private final String featureName;
    private final TracerFeatureLimits limits;
    private final String tag;

    public /* synthetic */ CommandsHandler(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }

    private CommandsHandler(Builder builder) {
        this.featureName = builder.getFeatureName$tracer_base_release();
        this.tag = builder.getTag$tracer_base_release();
        this.limits = builder.getLimits$tracer_base_release();
    }

    public final void handleResponse(String str, String str2) {
        if (str2 == null || StringsKt.isBlank(str2)) {
            return;
        }
        try {
            handleResponse(new JSONObject(str2));
        } catch (Exception unused) {
            Log.w("Tracer", "Cannot parse content with Content-Type: " + str);
        }
    }

    public final void handleResponse(JSONObject responseObject) {
        Intrinsics.checkNotNullParameter(responseObject, "responseObject");
        JSONObject jSONObjectOptJSONObject = responseObject.optJSONObject("commands");
        if (jSONObjectOptJSONObject == null || this.limits == null) {
            return;
        }
        this.limits.setShutdownMs(Long.valueOf(jSONObjectOptJSONObject.optLong("globalShutdownMs")), this.featureName, this.featureName != null ? Long.valueOf(jSONObjectOptJSONObject.optLong("featureShutdownMs")) : null, this.tag, (this.featureName == null || this.tag == null) ? null : Long.valueOf(jSONObjectOptJSONObject.optLong("tagShutdownMs")));
    }

    /* JADX INFO: compiled from: CommandsHandler.kt */
    public static final class Builder {
        private String featureName;
        private TracerFeatureLimits limits;
        private String tag;

        public final String getFeatureName$tracer_base_release() {
            return this.featureName;
        }

        public final String getTag$tracer_base_release() {
            return this.tag;
        }

        public final TracerFeatureLimits getLimits$tracer_base_release() {
            return this.limits;
        }

        public final Builder setFeatureName(String featureName) {
            Intrinsics.checkNotNullParameter(featureName, "featureName");
            this.featureName = featureName;
            return this;
        }

        public final Builder setLimitsHandler(TracerFeatureLimits limits) {
            Intrinsics.checkNotNullParameter(limits, "limits");
            this.limits = limits;
            return this;
        }

        public final CommandsHandler build() {
            return new CommandsHandler(this, null);
        }
    }
}
