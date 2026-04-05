package ru.ok.android.externcalls.sdk.analytics;

import androidx.appcompat.app.WindowDecorActionBar$$ExternalSyntheticThrowCCEIfNotNull0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.analytics.CallAnalyticsSender;
import ru.ok.android.externcalls.analytics.config.CallAnalyticsConfig;
import ru.ok.android.externcalls.analytics.config.EventMetaParamsConfig;
import ru.ok.android.externcalls.analytics.config.UploadConfig;
import ru.ok.android.sdk.api.OkApi;

/* JADX INFO: compiled from: CallAnalyticsInitializer.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class CallAnalyticsInitializer {
    public final void init(CallAnalyticsSender callAnalyticsSender, final ConversationAnalyticsConfigurationImpl analyticsConfiguration, OkApi api, Function0 logger) {
        Intrinsics.checkNotNullParameter(callAnalyticsSender, "callAnalyticsSender");
        Intrinsics.checkNotNullParameter(analyticsConfiguration, "analyticsConfiguration");
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(logger, "logger");
        final Function0 function0 = new Function0() { // from class: ru.ok.android.externcalls.sdk.analytics.CallAnalyticsInitializer$init$uploadConfig$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                invoke();
                return null;
            }

            @Override // kotlin.jvm.functions.Function0
            public final ConversationAnalyticsUploadConfig invoke() {
                analyticsConfiguration.getUploadConfigProvider();
                return null;
            }
        };
        callAnalyticsSender.initialize(new CallAnalyticsConfig(api, new EventMetaParamsConfig(new Function0() { // from class: ru.ok.android.externcalls.sdk.analytics.CallAnalyticsInitializer.init.1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                analyticsConfiguration.getApplicationNameProvider();
                return null;
            }
        }), new CallAnalyticsLoggerImpl(logger), new UploadConfig(0, null, 0L, 0L, new Function0() { // from class: ru.ok.android.externcalls.sdk.analytics.CallAnalyticsInitializer.init.2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Integer invoke() {
                WindowDecorActionBar$$ExternalSyntheticThrowCCEIfNotNull0.m(function0.invoke());
                return null;
            }
        }, new Function0() { // from class: ru.ok.android.externcalls.sdk.analytics.CallAnalyticsInitializer.init.3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Integer invoke() {
                WindowDecorActionBar$$ExternalSyntheticThrowCCEIfNotNull0.m(function0.invoke());
                return null;
            }
        }, new Function0() { // from class: ru.ok.android.externcalls.sdk.analytics.CallAnalyticsInitializer.init.4
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Integer invoke() {
                WindowDecorActionBar$$ExternalSyntheticThrowCCEIfNotNull0.m(function0.invoke());
                return null;
            }
        }, new Function0() { // from class: ru.ok.android.externcalls.sdk.analytics.CallAnalyticsInitializer.init.5
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Long invoke() {
                WindowDecorActionBar$$ExternalSyntheticThrowCCEIfNotNull0.m(function0.invoke());
                return null;
            }
        }, new Function0() { // from class: ru.ok.android.externcalls.sdk.analytics.CallAnalyticsInitializer.init.6
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                WindowDecorActionBar$$ExternalSyntheticThrowCCEIfNotNull0.m(function0.invoke());
                return null;
            }
        }, new Function0() { // from class: ru.ok.android.externcalls.sdk.analytics.CallAnalyticsInitializer.init.7
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                WindowDecorActionBar$$ExternalSyntheticThrowCCEIfNotNull0.m(function0.invoke());
                return null;
            }
        }, new Function0() { // from class: ru.ok.android.externcalls.sdk.analytics.CallAnalyticsInitializer.init.8
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Boolean invoke() {
                WindowDecorActionBar$$ExternalSyntheticThrowCCEIfNotNull0.m(function0.invoke());
                return null;
            }
        }, 15, null)));
    }
}
