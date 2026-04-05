package ru.ok.android.api.methods.authV2.anonymLogin;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.api.core.ApiConfig;
import ru.ok.android.api.session.ApiConfigExtractor;

/* JADX INFO: compiled from: AnonymLoginApiExtractor.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class AnonymLoginApiExtractor implements ApiConfigExtractor {
    public static final AnonymLoginApiExtractor INSTANCE = new AnonymLoginApiExtractor();

    private AnonymLoginApiExtractor() {
    }

    @Override // ru.ok.android.api.session.ApiConfigExtractor
    public ApiConfig extractApiConfig(ApiConfig prevApiConfig, AnonymLoginApiResult data) {
        Intrinsics.checkNotNullParameter(prevApiConfig, "prevApiConfig");
        Intrinsics.checkNotNullParameter(data, "data");
        return prevApiConfig.withoutUser().withSession(data.getSessionKey(), data.getSessionSecret());
    }
}
