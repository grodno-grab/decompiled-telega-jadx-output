package ru.ok.android.api.http;

import java.io.IOException;
import java.io.OutputStream;
import java.util.zip.GZIPOutputStream;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.api.core.ApiClientEngine;
import ru.ok.android.api.core.ApiConfig;
import ru.ok.android.api.core.ApiException;
import ru.ok.android.api.core.ApiExecutableRequest;
import ru.ok.android.api.core.ApiRequest;
import ru.ok.android.api.core.ApiRequestException;
import ru.ok.android.api.core.ApiRequests;
import ru.ok.android.api.core.ApiResponseException;
import ru.ok.android.api.core.CookieHelper;
import ru.ok.android.api.debug.ApiRequestDebugger;
import ru.ok.android.api.http.HttpApiUriEngine;
import ru.ok.android.api.json.JsonParseException;
import ru.ok.android.api.json.JsonReader;
import ru.ok.android.api.json.JsonReaderJackson;
import ru.ok.android.api.json.JsonSyntaxException;
import ru.ok.android.commons.http.HttpClient;
import ru.ok.android.commons.http.HttpRequest;
import ru.ok.android.commons.http.HttpRequestBody;
import ru.ok.android.commons.http.HttpResponse;
import ru.ok.android.commons.http.HttpResponseBody;

/* JADX INFO: compiled from: HttpApiClient.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class HttpApiClient implements ApiClientEngine {
    private CookieHelper cookieHelper;
    private ApiRequestDebugger debugger;
    private HttpGeoPosition geoPosition;
    private final HttpClient httpClient;
    private final HttpApiUriEngine uriEngine;
    private volatile String userAgent;

    public HttpApiClient(HttpClient httpClient) {
        Intrinsics.checkNotNullParameter(httpClient, "httpClient");
        this.httpClient = httpClient;
        this.uriEngine = new HttpApiUriEngine();
        this.geoPosition = HttpGeoPosition.NONE;
        this.cookieHelper = CookieHelper.Companion.getNONE();
        this.debugger = ApiRequestDebugger.NO_OP;
    }

    public final HttpApiUriEngine getUriEngine() {
        return this.uriEngine;
    }

    public final void setEndpointProvider(HttpApiEndpointProvider endpointResolver) {
        Intrinsics.checkNotNullParameter(endpointResolver, "endpointResolver");
        this.uriEngine.setEndpointProvider(endpointResolver);
    }

    public final void setRequestDebugger(ApiRequestDebugger debugger) {
        Intrinsics.checkNotNullParameter(debugger, "debugger");
        this.debugger = debugger;
    }

    @Override // ru.ok.android.api.core.ApiClientEngine
    public Object execute(ApiExecutableRequest request, ApiConfig config) throws IOException, ApiException {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(config, "config");
        try {
            this.debugger.debugApiRequest(this, request, config);
            HttpRequest httpRequest = toHttpRequest(request, config);
            HttpResponse httpResponseExecute = this.httpClient.execute(httpRequest);
            try {
                if (httpResponseExecute.getStatusCode() != 200) {
                    throw new HttpStatusApiException(httpResponseExecute.getStatusCode());
                }
                try {
                    HttpResponseBody body = httpResponseExecute.getBody();
                    Intrinsics.checkNotNull(body);
                    JsonReader reader = JsonReaderJackson.create(body.getStream());
                    if (httpResponseExecute.getHeaders().contains("Set-Cookie")) {
                        CookieHelper cookieHelper = this.cookieHelper;
                        cookieHelper.setCookieString(CookieHelper.Companion.parse(cookieHelper, httpResponseExecute.getHeaders()));
                    }
                    if (!httpResponseExecute.getHeaders().contains("Invocation-Error")) {
                        try {
                            if (!httpResponseExecute.getHeaders().contains("WMF-Invocation-Error")) {
                                try {
                                    try {
                                        ApiRequestDebugger apiRequestDebugger = this.debugger;
                                        Intrinsics.checkNotNullExpressionValue(reader, "reader");
                                        Object obj = request.getOkParser().parse(apiRequestDebugger.debugApiResponseOk(this, request, reader));
                                        CloseableKt.closeFinally(httpResponseExecute, null);
                                        return obj;
                                    } catch (JsonParseException e) {
                                        throw new ApiResponseException(e);
                                    }
                                } catch (JsonSyntaxException e2) {
                                    throw new ApiResponseException(e2);
                                }
                            }
                        } finally {
                            String str = httpRequest.getHeaders().get("Geo-Position");
                            if (str != null) {
                                this.geoPosition.sentGeoPosition(str);
                            }
                        }
                    }
                    try {
                        ApiRequestDebugger apiRequestDebugger2 = this.debugger;
                        Intrinsics.checkNotNullExpressionValue(reader, "reader");
                        Object obj2 = request.getFailParser().parse(apiRequestDebugger2.debugApiResponseFail(this, request, reader));
                        Intrinsics.checkNotNullExpressionValue(obj2, "request.failParser.parse(debugReader)");
                        throw ((Throwable) obj2);
                    } catch (JsonParseException e3) {
                        throw new ApiResponseException(e3);
                    }
                } catch (JsonSyntaxException e4) {
                    throw new ApiResponseException(e4);
                }
            } finally {
            }
        } catch (IOException e5) {
            this.debugger.debugIoException(this, request, e5);
            throw e5;
        } catch (ApiException e6) {
            this.debugger.debugApiException(this, request, e6);
            throw e6;
        }
        this.debugger.debugIoException(this, request, e5);
        throw e5;
    }

    private final HttpRequest toHttpRequest(ApiRequest apiRequest, ApiConfig apiConfig) {
        HttpRequest.Builder builder = HttpRequest.Companion.builder();
        builder.priority(apiRequest.getPriority());
        if (apiRequest.shouldPost()) {
            builder.method("POST");
            String strCreateRequestUrlNoParams = this.uriEngine.createRequestUrlNoParams(apiRequest);
            builder.url(strCreateRequestUrlNoParams);
            builder.header("Content-Type", "application/x-www-form-urlencoded");
            if (apiRequest.shouldGzip()) {
                builder.header("Content-Encoding", "gzip");
            }
            builder.body(new HttpRequestBodyAdapter(this, apiRequest, apiConfig, HttpApiUriEngine.SignMode.Companion.valueOfScheme(strCreateRequestUrlNoParams)));
        } else {
            builder.url(HttpApiUriEngine.createRequestUrl$default(this.uriEngine, apiRequest, apiConfig, null, 4, null));
        }
        builder.logContext(ApiRequests.extractLogTag(apiRequest));
        String str = this.userAgent;
        if (str != null) {
            builder.header("User-Agent", str);
        }
        if (Intrinsics.areEqual(apiRequest.getUri().getAuthority(), "api")) {
            String geoPosition = this.geoPosition.getGeoPosition();
            if (geoPosition != null) {
                builder.header("Geo-Position", geoPosition);
            }
            String cookieString = this.cookieHelper.getCookieString();
            if (cookieString != null) {
                builder.header("Cookie", cookieString);
            }
        }
        builder.header("Accept", "application/json");
        return builder.build();
    }

    /* JADX INFO: compiled from: HttpApiClient.kt */
    private final class HttpRequestBodyAdapter implements HttpRequestBody {
        private final ApiConfig config;
        private final ApiRequest request;
        private final HttpApiUriEngine.SignMode signMode;
        final /* synthetic */ HttpApiClient this$0;

        public HttpRequestBodyAdapter(HttpApiClient httpApiClient, ApiRequest request, ApiConfig config, HttpApiUriEngine.SignMode signMode) {
            Intrinsics.checkNotNullParameter(request, "request");
            Intrinsics.checkNotNullParameter(config, "config");
            Intrinsics.checkNotNullParameter(signMode, "signMode");
            this.this$0 = httpApiClient;
            this.request = request;
            this.config = config;
            this.signMode = signMode;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v5, types: [java.io.OutputStream, java.util.zip.DeflaterOutputStream, ru.ok.android.api.http.HttpApiClient$HttpRequestBodyAdapter$writeTo$gzipStream$1] */
        @Override // ru.ok.android.commons.http.HttpRequestBody
        public void writeTo(final OutputStream stream) throws IOException, ApiRequestException {
            Intrinsics.checkNotNullParameter(stream, "stream");
            if (this.request.shouldGzip()) {
                ?? r0 = new GZIPOutputStream(stream) { // from class: ru.ok.android.api.http.HttpApiClient$HttpRequestBodyAdapter$writeTo$gzipStream$1
                    public final void end() {
                        ((GZIPOutputStream) this).def.end();
                    }
                };
                this.this$0.getUriEngine().writeRequestParams(r0, this.request, this.config, this.signMode);
                r0.finish();
                r0.end();
                return;
            }
            this.this$0.getUriEngine().writeRequestParams(stream, this.request, this.config, this.signMode);
        }
    }
}
