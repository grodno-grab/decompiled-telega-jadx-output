package ru.ok.android.externcalls.analytics.config;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.analytics.log.CallAnalyticsLogger;
import ru.ok.android.sdk.api.OkApi;

/* JADX INFO: compiled from: CallAnalyticsConfig.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class CallAnalyticsConfig {
    private final EventMetaParamsConfig eventMetaParams;
    private final CallAnalyticsLogger logger;
    private final OkApi okApi;
    private final UploadConfig upload;

    public CallAnalyticsConfig(OkApi okApi, EventMetaParamsConfig eventMetaParams, CallAnalyticsLogger logger, UploadConfig upload) {
        Intrinsics.checkNotNullParameter(okApi, "okApi");
        Intrinsics.checkNotNullParameter(eventMetaParams, "eventMetaParams");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(upload, "upload");
        this.okApi = okApi;
        this.eventMetaParams = eventMetaParams;
        this.logger = logger;
        this.upload = upload;
    }

    public final OkApi getOkApi() {
        return this.okApi;
    }

    public final EventMetaParamsConfig getEventMetaParams() {
        return this.eventMetaParams;
    }

    public final CallAnalyticsLogger getLogger() {
        return this.logger;
    }

    public final UploadConfig getUpload() {
        return this.upload;
    }
}
