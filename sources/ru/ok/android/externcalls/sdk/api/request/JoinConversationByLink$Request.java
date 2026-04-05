package ru.ok.android.externcalls.sdk.api.request;

import android.net.Uri;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.api.common.BasicApiRequest;
import ru.ok.android.api.common.PostApiValue;
import ru.ok.android.api.core.ApiExecutableRequest;
import ru.ok.android.api.core.ApiScope;
import ru.ok.android.api.core.ApiScopeAfter;
import ru.ok.android.api.json.JsonParser;
import ru.ok.android.api.json.JsonWriter;
import ru.ok.android.api.session.ApiConfigExtractor;
import ru.ok.android.externcalls.sdk.api.JoinByLinkResponse;
import ru.ok.android.externcalls.sdk.conversation.StartCallApiParams;
import ru.ok.android.sdk.api.ApiRequestLoggable;
import ru.ok.android.sdk.api.OkApiInterruptedIOHandler;

/* JADX INFO: compiled from: JoinConversationByLink.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class JoinConversationByLink$Request implements ApiRequestLoggable, OkApiInterruptedIOHandler, ApiExecutableRequest {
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

    public JoinConversationByLink$Request(String str, String str2, long j, StartCallApiParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        BasicApiRequest.Builder builderParam = BasicApiRequest.Companion.methodBuilder("vchat.joinConversationByLink").scope(ApiScope.OPT_SESSION).param("joinLink", str).param("isVideo", params.isVideo()).param("peerId", j).param("anonymToken", str2).param("capabilities", params.getHexCapability());
        if (params.getPayload() != null) {
            builderParam.param("payload", new PostApiValue(params.getPayload()));
        }
        if (params.isMultipleDevicesEnabled()) {
            builderParam.param("protocolVersion", 6);
        }
        JsonParser PARSER = JoinByLinkResponse.PARSER;
        Intrinsics.checkNotNullExpressionValue(PARSER, "PARSER");
        this.$$delegate_0 = builderParam.build(PARSER);
    }

    @Override // ru.ok.android.sdk.api.OkApiInterruptedIOHandler
    public Object handleInterruptedIO() {
        return new JoinByLinkResponse("", CollectionsKt.emptyList(), CollectionsKt.emptyList(), "", "", "", "", false, 0);
    }
}
