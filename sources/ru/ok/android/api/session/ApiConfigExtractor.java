package ru.ok.android.api.session;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.api.core.ApiConfig;

/* JADX INFO: compiled from: ApiConfigExtractor.kt */
/* JADX INFO: loaded from: classes5.dex */
public interface ApiConfigExtractor {
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final ApiConfigExtractor NO_OP = new ApiConfigExtractor() { // from class: ru.ok.android.api.session.ApiConfigExtractor$Companion$NO_OP$1
        @Override // ru.ok.android.api.session.ApiConfigExtractor
        public ApiConfig extractApiConfig(ApiConfig prevApiConfig, Object obj) {
            Intrinsics.checkNotNullParameter(prevApiConfig, "prevApiConfig");
            return prevApiConfig;
        }
    };

    ApiConfig extractApiConfig(ApiConfig apiConfig, Object obj);

    /* JADX INFO: compiled from: ApiConfigExtractor.kt */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }
    }
}
