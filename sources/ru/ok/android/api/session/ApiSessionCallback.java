package ru.ok.android.api.session;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.api.core.ApiConfig;
import ru.ok.android.api.core.ApiInvocationException;

/* JADX INFO: compiled from: ApiSessionCallback.kt */
/* JADX INFO: loaded from: classes5.dex */
public interface ApiSessionCallback {
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final ApiSessionCallback NOP = new ApiSessionCallback() { // from class: ru.ok.android.api.session.ApiSessionCallback$Companion$NOP$1
    };

    default ApiConfig provideAnonymousSession(ApiConfig prevConfig, ApiInvocationException apiInvocationException) {
        Intrinsics.checkNotNullParameter(prevConfig, "prevConfig");
        return prevConfig;
    }

    default ApiConfig provideSession(ApiConfig prevConfig, ApiInvocationException apiInvocationException) {
        Intrinsics.checkNotNullParameter(prevConfig, "prevConfig");
        return prevConfig.withoutUser();
    }

    /* JADX INFO: compiled from: ApiSessionCallback.kt */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }
    }
}
