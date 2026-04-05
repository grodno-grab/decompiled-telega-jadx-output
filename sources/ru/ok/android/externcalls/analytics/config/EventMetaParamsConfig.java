package ru.ok.android.externcalls.analytics.config;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EventMetaParamsConfig.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class EventMetaParamsConfig {
    private final Function0 appName;

    public EventMetaParamsConfig(Function0 appName) {
        Intrinsics.checkNotNullParameter(appName, "appName");
        this.appName = appName;
    }

    public final Function0 getAppName() {
        return this.appName;
    }
}
