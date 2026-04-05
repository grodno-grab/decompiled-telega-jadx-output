package ru.ok.android.externcalls.sdk.api.request;

import android.net.Uri;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.api.common.BasicApiRequest;
import ru.ok.android.api.core.ApiExecutableRequest;
import ru.ok.android.api.core.ApiScope;
import ru.ok.android.api.core.ApiScopeAfter;
import ru.ok.android.api.json.JsonParser;
import ru.ok.android.api.json.JsonWriter;
import ru.ok.android.api.session.ApiConfigExtractor;
import ru.ok.android.sdk.api.ApiRequestLoggable;
import ru.ok.android.sdk.api.OkApiInterruptedIOHandler;
import ru.ok.android.webrtc.HangupReason;

/* JADX INFO: compiled from: HangupConversation.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class HangupConversation$Request implements ApiRequestLoggable, OkApiInterruptedIOHandler, ApiExecutableRequest {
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

    public HangupConversation$Request(String cId, HangupReason reason, String str) {
        Intrinsics.checkNotNullParameter(cId, "cId");
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.$$delegate_0 = BasicApiRequest.Companion.methodBuilder("vchat.hangupConversation").scope(ApiScope.OPT_SESSION).param("conversationId", cId).param("reason", reason.toString()).param("anonymToken", str).build(HangupConversation$Response.Companion.getPARSER());
    }

    @Override // ru.ok.android.sdk.api.OkApiInterruptedIOHandler
    public Object handleInterruptedIO() {
        return new HangupConversation$Response();
    }
}
