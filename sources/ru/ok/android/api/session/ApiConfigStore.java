package ru.ok.android.api.session;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.api.core.ApiConfig;

/* JADX INFO: compiled from: ApiConfigStore.kt */
/* JADX INFO: loaded from: classes5.dex */
public interface ApiConfigStore {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: ApiConfigStore.kt */
    public interface Updater {
        ApiConfig invoke(ApiConfig apiConfig);
    }

    static AtomicApiConfigStore create(ApiConfig apiConfig) {
        return Companion.create(apiConfig);
    }

    ApiConfig getApiConfig();

    void setApiConfig(ApiConfig apiConfig);

    default ApiConfig updateApiConfig(Updater updater) {
        Intrinsics.checkNotNullParameter(updater, "updater");
        ApiConfig apiConfigInvoke = updater.invoke(getApiConfig());
        setApiConfig(apiConfigInvoke);
        return apiConfigInvoke;
    }

    /* JADX INFO: compiled from: ApiConfigStore.kt */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        public final AtomicApiConfigStore create(ApiConfig initialApiConfig) {
            Intrinsics.checkNotNullParameter(initialApiConfig, "initialApiConfig");
            return AtomicApiConfigStore.Companion.create(initialApiConfig);
        }
    }
}
