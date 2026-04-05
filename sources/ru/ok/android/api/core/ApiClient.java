package ru.ok.android.api.core;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.api.session.ApiConfigStore;
import ru.ok.android.api.session.ApiSessionCallback;

/* JADX INFO: compiled from: ApiClient.kt */
/* JADX INFO: loaded from: classes5.dex */
public interface ApiClient {
    public static final Companion Companion = Companion.$$INSTANCE;

    static ApiClient create(ApiClientEngine apiClientEngine, ApiConfigStore apiConfigStore, ApiSessionCallback apiSessionCallback) {
        return Companion.create(apiClientEngine, apiConfigStore, apiSessionCallback);
    }

    Object execute(ApiExecutableRequest apiExecutableRequest);

    /* JADX INFO: compiled from: ApiClient.kt */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }

        public final ApiClient create(ApiClientEngine engine, ApiConfigStore configStore, ApiSessionCallback callback) {
            Intrinsics.checkNotNullParameter(engine, "engine");
            Intrinsics.checkNotNullParameter(configStore, "configStore");
            Intrinsics.checkNotNullParameter(callback, "callback");
            return new ApiClientAdapter(engine, configStore, callback);
        }
    }
}
