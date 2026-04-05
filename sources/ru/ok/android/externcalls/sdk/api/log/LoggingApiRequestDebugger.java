package ru.ok.android.externcalls.sdk.api.log;

import android.net.Uri;
import java.io.IOException;
import java.io.StringWriter;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import ru.ok.android.api.core.ApiClientEngine;
import ru.ok.android.api.core.ApiConfig;
import ru.ok.android.api.core.ApiException;
import ru.ok.android.api.core.ApiRequest;
import ru.ok.android.api.debug.ApiRequestDebugger;
import ru.ok.android.api.json.JsonReader;
import ru.ok.android.api.json.JsonReaderJackson;
import ru.ok.android.api.json.PlainJsonWriter;
import ru.ok.android.sdk.api.ApiRequestLoggable;
import ru.ok.android.sdk.api.session.ApiSessionStore;
import ru.ok.android.webrtc.RTCLog;

/* JADX INFO: compiled from: LoggingApiRequestDebugger.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class LoggingApiRequestDebugger implements ApiRequestDebugger {
    private static final Companion Companion = new Companion(null);
    private final RTCLog log;
    private final RequestSecretEraser secretEraser;
    private final ApiSessionStore sessionStore;

    public LoggingApiRequestDebugger(RTCLog log, ApiSessionStore apiSessionStore) {
        Intrinsics.checkNotNullParameter(log, "log");
        this.log = log;
        this.sessionStore = apiSessionStore;
        this.secretEraser = new RequestSecretEraser(SetsKt.setOf((Object[]) new String[]{"token", "auth_data", "credential", "auth_token", "session_data"}), "<ERASED_SECRET>");
    }

    @Override // ru.ok.android.api.debug.ApiRequestDebugger
    public void debugApiRequest(ApiClientEngine engine, ApiRequest request, ApiConfig config) {
        String str;
        Intrinsics.checkNotNullParameter(engine, "engine");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(config, "config");
        if (request instanceof ApiRequestLoggable) {
            str = "start with params " + getParams(request);
        } else {
            str = "";
        }
        this.log.log("CallsApiDebug", "API request " + transformUriForLog(request.getUri()) + " " + str);
    }

    @Override // ru.ok.android.api.debug.ApiRequestDebugger
    public JsonReader debugApiResponseOk(ApiClientEngine engine, ApiRequest request, JsonReader reader) {
        String str;
        Intrinsics.checkNotNullParameter(engine, "engine");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(reader, "reader");
        String strJsonValue = reader.jsonValue();
        Intrinsics.checkNotNullExpressionValue(strJsonValue, "jsonValue(...)");
        if (request instanceof ApiRequestLoggable) {
            str = "with response " + eraseSecrets(strJsonValue);
        } else {
            str = "";
        }
        this.log.log("CallsApiDebug", "API request " + transformUriForLog(request.getUri()) + " success " + str);
        JsonReader jsonReaderCreate = JsonReaderJackson.create(strJsonValue);
        Intrinsics.checkNotNullExpressionValue(jsonReaderCreate, "create(...)");
        return jsonReaderCreate;
    }

    @Override // ru.ok.android.api.debug.ApiRequestDebugger
    public JsonReader debugApiResponseFail(ApiClientEngine engine, ApiRequest request, JsonReader reader) {
        Intrinsics.checkNotNullParameter(engine, "engine");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(reader, "reader");
        String strJsonValue = reader.jsonValue();
        Intrinsics.checkNotNullExpressionValue(strJsonValue, "jsonValue(...)");
        String strEraseSecrets = eraseSecrets(strJsonValue);
        this.log.log("CallsApiDebug", "API request " + transformUriForLog(request.getUri()) + " failed with response " + strEraseSecrets);
        JsonReader jsonReaderCreate = JsonReaderJackson.create(strJsonValue);
        Intrinsics.checkNotNullExpressionValue(jsonReaderCreate, "create(...)");
        return jsonReaderCreate;
    }

    @Override // ru.ok.android.api.debug.ApiRequestDebugger
    public void debugApiException(ApiClientEngine engine, ApiRequest request, ApiException exception) {
        Intrinsics.checkNotNullParameter(engine, "engine");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(exception, "exception");
        this.log.logException("CallsApiDebug", "API request " + transformUriForLog(request.getUri()) + " failed with API Exception", exception);
    }

    @Override // ru.ok.android.api.debug.ApiRequestDebugger
    public void debugIoException(ApiClientEngine engine, ApiRequest request, IOException exception) {
        Intrinsics.checkNotNullParameter(engine, "engine");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(exception, "exception");
        this.log.logException("CallsApiDebug", "API request " + transformUriForLog(request.getUri()) + " failed with IO Exception", exception);
    }

    private final String transformUriForLog(Uri uri) {
        ApiSessionStore.SessionInfo sessionInfo;
        ApiSessionStore apiSessionStore = this.sessionStore;
        String apiEndpoint = (apiSessionStore == null || (sessionInfo = apiSessionStore.getSessionInfo()) == null) ? null : sessionInfo.getApiEndpoint();
        if (apiEndpoint == null) {
            String string = uri.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
        Pair pairExtractHostAndScheme = extractHostAndScheme(apiEndpoint);
        String str = (String) pairExtractHostAndScheme.component1();
        String str2 = (String) pairExtractHostAndScheme.component2();
        if (str != null && str2 != null) {
            String string2 = uri.buildUpon().scheme(str).authority(str2).build().toString();
            Intrinsics.checkNotNull(string2);
            return string2;
        }
        String string3 = uri.toString();
        Intrinsics.checkNotNull(string3);
        return string3;
    }

    private final Pair extractHostAndScheme(String str) {
        Uri uri = Uri.parse(str);
        return TuplesKt.to(uri.getScheme(), uri.getHost());
    }

    private final String getParams(ApiRequest apiRequest) {
        return eraseSecrets(getRawParams(apiRequest));
    }

    private final String eraseSecrets(String str) {
        try {
            return this.secretEraser.eraseSecrets(str);
        } catch (JSONException e) {
            this.log.logException("CallsApiDebug", "can't erase secrets from json", e);
            return "<ERASED_SECRET>";
        }
    }

    private final String getRawParams(ApiRequest apiRequest) {
        StringWriter stringWriter = new StringWriter();
        PlainJsonWriter plainJsonWriter = new PlainJsonWriter(stringWriter);
        try {
            plainJsonWriter.beginObject();
            apiRequest.writeParams(plainJsonWriter);
            plainJsonWriter.endObject();
            plainJsonWriter.flush();
        } catch (Exception unused) {
            this.log.log("CallsApiDebug", "failed to log request params");
        }
        String string = stringWriter.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX INFO: compiled from: LoggingApiRequestDebugger.kt */
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
