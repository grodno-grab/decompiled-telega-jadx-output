package io.appmetrica.analytics.ndkcrashesapi.internal;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public abstract class NativeCrashClientModule {
    public abstract void initHandling(Context context, NativeCrashClientConfig nativeCrashClientConfig);

    public abstract void updateAppMetricaMetadata(String str);
}
