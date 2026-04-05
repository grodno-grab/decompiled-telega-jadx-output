package ru.ok.android.api.http;

import android.net.Uri;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import ru.ok.android.api.common.StringAutoApiParam;
import ru.ok.android.api.core.ApiConfig;
import ru.ok.android.api.core.ApiRequest;
import ru.ok.android.api.core.ApiRequestException;
import ru.ok.android.api.core.ApiScope;

/* JADX INFO: compiled from: HttpApiUriEngine.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class HttpApiUriEngine {
    public static final Companion Companion = new Companion(null);
    private static StringAutoApiParam applicationKeyParam;
    private static StringAutoApiParam sessionKeyParam;
    private volatile HttpApiEndpointProvider endpointProvider = HttpApiEndpointProvider.DEFAULT;
    private final List autoParams = new ArrayList();

    /* JADX INFO: compiled from: HttpApiUriEngine.kt */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[SignMode.values().length];
            try {
                iArr[SignMode.AUTO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SignMode.ALWAYS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SignMode.NEVER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[ApiScope.values().length];
            try {
                iArr2[ApiScope.SESSION.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[ApiScope.OPT_SESSION.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[ApiScope.APPLICATION.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public final void setEndpointProvider(HttpApiEndpointProvider endpointProvider) {
        Intrinsics.checkNotNullParameter(endpointProvider, "endpointProvider");
        this.endpointProvider = endpointProvider;
    }

    public final Uri createRequestUriNoParams(ApiRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        Uri uri = request.getUri();
        if (!Intrinsics.areEqual(uri.getScheme(), "ok")) {
            return uri;
        }
        String authority = uri.getAuthority();
        Intrinsics.checkNotNull(authority);
        Uri apiEndpoint = this.endpointProvider.getApiEndpoint(authority);
        Uri.Builder builderEncodedAuthority = uri.buildUpon().scheme(apiEndpoint.getScheme()).encodedAuthority(apiEndpoint.getEncodedAuthority());
        Companion companion = Companion;
        Uri uriBuild = builderEncodedAuthority.encodedPath(companion.combinedPath(apiEndpoint.getEncodedPath(), uri.getEncodedPath())).encodedQuery(companion.combinedQuery(apiEndpoint.getEncodedQuery(), uri.getEncodedQuery())).build();
        Intrinsics.checkNotNullExpressionValue(uriBuild, "requestUri.buildUpon()\n …\n                .build()");
        return uriBuild;
    }

    public final String createRequestUrlNoParams(ApiRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        String string = createRequestUriNoParams(request).toString();
        Intrinsics.checkNotNullExpressionValue(string, "createRequestUriNoParams(request).toString()");
        return string;
    }

    public static /* synthetic */ String createRequestUrl$default(HttpApiUriEngine httpApiUriEngine, ApiRequest apiRequest, ApiConfig apiConfig, SignMode signMode, int i, Object obj) {
        if ((i & 4) != 0) {
            signMode = SignMode.AUTO;
        }
        return httpApiUriEngine.createRequestUrl(apiRequest, apiConfig, signMode);
    }

    public final String createRequestUrl(ApiRequest request, ApiConfig config, SignMode signMode) throws IOException, ApiRequestException {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(signMode, "signMode");
        String string = createRequestUriNoParams(request).toString();
        Intrinsics.checkNotNullExpressionValue(string, "baseUri.toString()");
        if (WhenMappings.$EnumSwitchMapping$0[signMode.ordinal()] == 1) {
            signMode = SignMode.Companion.valueOfScheme(string);
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        writeRequestParams(byteArrayOutputStream, request, config, signMode);
        if (byteArrayOutputStream.size() == 0) {
            return string;
        }
        return string + (StringsKt.indexOf$default((CharSequence) string, '?', 0, false, 6, (Object) null) < 0 ? "?" : "&") + byteArrayOutputStream.toString("UTF-8");
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00db  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void writeRequestParams(java.io.OutputStream r11, ru.ok.android.api.core.ApiRequest r12, ru.ok.android.api.core.ApiConfig r13, ru.ok.android.api.http.HttpApiUriEngine.SignMode r14) throws java.io.IOException, ru.ok.android.api.core.ApiRequestException {
        /*
            Method dump skipped, instruction units count: 274
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.ok.android.api.http.HttpApiUriEngine.writeRequestParams(java.io.OutputStream, ru.ok.android.api.core.ApiRequest, ru.ok.android.api.core.ApiConfig, ru.ok.android.api.http.HttpApiUriEngine$SignMode):void");
    }

    /* JADX INFO: compiled from: HttpApiUriEngine.kt */
    public enum SignMode {
        ALWAYS,
        NEVER,
        AUTO;

        public static final Companion Companion = new Companion(null);

        /* JADX INFO: compiled from: HttpApiUriEngine.kt */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final SignMode valueOfScheme(String url) {
                Intrinsics.checkNotNullParameter(url, "url");
                if (Intrinsics.areEqual(url, "https") || StringsKt.startsWith$default(url, "https:", false, 2, (Object) null)) {
                    return SignMode.NEVER;
                }
                return SignMode.ALWAYS;
            }
        }
    }

    /* JADX INFO: compiled from: HttpApiUriEngine.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final StringAutoApiParam applicationKeyParam(String str) {
            StringAutoApiParam stringAutoApiParam = HttpApiUriEngine.applicationKeyParam;
            if (stringAutoApiParam != null && Intrinsics.areEqual(stringAutoApiParam.getValue(), str)) {
                return stringAutoApiParam;
            }
            StringAutoApiParam stringAutoApiParam2 = new StringAutoApiParam("application_key", str);
            HttpApiUriEngine.applicationKeyParam = stringAutoApiParam2;
            return stringAutoApiParam2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final StringAutoApiParam sessionKeyParam(String str) {
            StringAutoApiParam stringAutoApiParam = HttpApiUriEngine.sessionKeyParam;
            if (stringAutoApiParam != null && Intrinsics.areEqual(stringAutoApiParam.getValue(), str)) {
                return stringAutoApiParam;
            }
            StringAutoApiParam stringAutoApiParam2 = new StringAutoApiParam("session_key", str);
            HttpApiUriEngine.sessionKeyParam = stringAutoApiParam2;
            return stringAutoApiParam2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String combinedPath(String str, String str2) {
            if (str == null || str.length() == 0 || Intrinsics.areEqual(str, "/")) {
                return str2;
            }
            if (str2 == null || str2.length() == 0 || Intrinsics.areEqual(str2, "/")) {
                return str;
            }
            if (str.charAt(str.length() - 1) == '/') {
                str = str.substring(0, str.length() - 1);
                Intrinsics.checkNotNullExpressionValue(str, "this as java.lang.String…ing(startIndex, endIndex)");
            }
            return str + str2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String combinedQuery(String str, String str2) {
            if (str == null || str.length() == 0) {
                return str2;
            }
            if (str2 == null || str.length() == 0) {
                return str;
            }
            return str + '&' + str2;
        }
    }
}
