package ru.ok.android.externcalls.sdk.api.request;

import android.net.Uri;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import ru.ok.android.api.common.BasicApiRequest;
import ru.ok.android.api.common.StringApiParam;
import ru.ok.android.api.core.ApiExecutableRequest;
import ru.ok.android.api.core.ApiScope;
import ru.ok.android.api.core.ApiScopeAfter;
import ru.ok.android.api.json.JsonParser;
import ru.ok.android.api.json.JsonWriter;
import ru.ok.android.api.session.ApiConfigExtractor;
import ru.ok.android.externcalls.sdk.api.BatchInternalIdResponse;
import ru.ok.android.externcalls.sdk.id.ParticipantId;
import ru.ok.android.sdk.api.ApiRequestLoggable;
import ru.ok.android.sdk.api.OkApiInterruptedIOHandler;

/* JADX INFO: compiled from: GetOkIdsByExternalIds.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class GetOkIdsByExternalIds {
    public static final Companion Companion = new Companion(null);

    /* JADX INFO: compiled from: GetOkIdsByExternalIds.kt */
    public static final class Request implements ApiRequestLoggable, OkApiInterruptedIOHandler, ApiExecutableRequest {
        private final /* synthetic */ BasicApiRequest $$delegate_0;

        @Override // ru.ok.android.api.core.ApiExecutableRequest
        public ApiConfigExtractor getConfigExtractor() {
            return this.$$delegate_0.getConfigExtractor();
        }

        @Override // ru.ok.android.api.core.ApiExecutableRequest
        public JsonParser getFailParser() {
            return this.$$delegate_0.getFailParser();
        }

        @Override // ru.ok.android.api.core.ApiExecutableRequest
        public JsonParser getOkParser() {
            return this.$$delegate_0.getOkParser();
        }

        @Override // ru.ok.android.api.core.ApiRequest
        public int getPriority() {
            return this.$$delegate_0.getPriority();
        }

        @Override // ru.ok.android.api.core.ApiRequest
        public ApiScope getScope() {
            return this.$$delegate_0.getScope();
        }

        @Override // ru.ok.android.api.core.ApiExecutableRequest
        public ApiScopeAfter getScopeAfter() {
            return this.$$delegate_0.getScopeAfter();
        }

        @Override // ru.ok.android.api.core.ApiRequest
        public Uri getUri() {
            return this.$$delegate_0.getUri();
        }

        @Override // ru.ok.android.api.core.ApiRequest
        public boolean shouldGzip() {
            return this.$$delegate_0.shouldGzip();
        }

        @Override // ru.ok.android.api.core.ApiRequest
        public boolean shouldPost() {
            return this.$$delegate_0.shouldPost();
        }

        @Override // ru.ok.android.api.core.ApiRequest
        public boolean willWriteParams() {
            return this.$$delegate_0.willWriteParams();
        }

        @Override // ru.ok.android.api.core.ApiRequest
        public boolean willWriteSupplyParams() {
            return this.$$delegate_0.willWriteSupplyParams();
        }

        @Override // ru.ok.android.api.core.ApiRequest
        public void writeParams(JsonWriter writer) {
            Intrinsics.checkNotNullParameter(writer, "writer");
            this.$$delegate_0.writeParams(writer);
        }

        @Override // ru.ok.android.api.core.ApiRequest
        public void writeSupplyParams(JsonWriter writer) {
            Intrinsics.checkNotNullParameter(writer, "writer");
            this.$$delegate_0.writeSupplyParams(writer);
        }

        public Request(List candidates) {
            Intrinsics.checkNotNullParameter(candidates, "candidates");
            BasicApiRequest.Builder builderParam = BasicApiRequest.Companion.methodBuilder("vchat.getOkIdsByExternalIds").scope(ApiScope.OPT_SESSION).param(new StringApiParam("externalIds", GetOkIdsByExternalIds.Companion.constructRequestIdsParameter(candidates)));
            JsonParser PARSER = BatchInternalIdResponse.PARSER;
            Intrinsics.checkNotNullExpressionValue(PARSER, "PARSER");
            this.$$delegate_0 = builderParam.build(PARSER);
        }

        @Override // ru.ok.android.sdk.api.OkApiInterruptedIOHandler
        public Object handleInterruptedIO() {
            return new BatchInternalIdResponse(new LinkedHashMap());
        }
    }

    /* JADX INFO: compiled from: GetOkIdsByExternalIds.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String constructRequestIdsParameter(List list) throws JSONException {
            JSONArray jSONArray = new JSONArray();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ParticipantId participantId = (ParticipantId) it.next();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("id", participantId.id);
                jSONObject.put("ok_anonym", participantId.isAnon);
                jSONArray.put(jSONObject);
            }
            String string = jSONArray.toString();
            Intrinsics.checkNotNullExpressionValue(string, "let(...)");
            return string;
        }
    }
}
