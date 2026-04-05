package io.appmetrica.analytics.coreapi.internal.cache;

/* JADX INFO: loaded from: classes4.dex */
public interface CacheUpdateScheduler {
    void onStateUpdated();

    void scheduleUpdateIfNeededNow();
}
