package ru.ok.android.api.http;

import android.net.Uri;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.api.core.ApiUris;

/* JADX INFO: compiled from: HttpApiEndpointProvider.kt */
/* JADX INFO: loaded from: classes5.dex */
public interface HttpApiEndpointProvider {
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final HttpApiEndpointProvider DEFAULT = new HttpApiEndpointProvider() { // from class: ru.ok.android.api.http.HttpApiEndpointProvider$Companion$DEFAULT$1
        @Override // ru.ok.android.api.http.HttpApiEndpointProvider
        public Uri getApiEndpoint(String authority) {
            Intrinsics.checkNotNullParameter(authority, "authority");
            if (Intrinsics.areEqual(authority, "api")) {
                return ApiUris.INSTANCE.getHTTP_URI_API_DEFAULT();
            }
            throw new NoHttpApiEndpointException(authority);
        }
    };

    Uri getApiEndpoint(String str);

    /* JADX INFO: compiled from: HttpApiEndpointProvider.kt */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        private Companion() {
        }
    }
}
