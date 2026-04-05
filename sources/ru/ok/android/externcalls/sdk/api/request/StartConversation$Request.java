package ru.ok.android.externcalls.sdk.api.request;

import android.net.Uri;
import java.util.List;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.api.common.BasicApiRequest;
import ru.ok.android.api.core.ApiExecutableRequest;
import ru.ok.android.api.core.ApiScope;
import ru.ok.android.api.core.ApiScopeAfter;
import ru.ok.android.api.json.JsonParser;
import ru.ok.android.api.json.JsonWriter;
import ru.ok.android.api.session.ApiConfigExtractor;
import ru.ok.android.externcalls.sdk.ConversationParticipant;
import ru.ok.android.externcalls.sdk.api.CallInfo;
import ru.ok.android.externcalls.sdk.conversation.StartCallApiParams;
import ru.ok.android.externcalls.sdk.log.GlobalRTCLogger;
import ru.ok.android.sdk.api.ApiRequestLoggable;
import ru.ok.android.sdk.api.OkApiInterruptedIOHandler;

/* JADX INFO: compiled from: StartConversation.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class StartConversation$Request implements ApiRequestLoggable, OkApiInterruptedIOHandler, ApiExecutableRequest {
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

    public StartConversation$Request(String servers, String cid, boolean z, ConversationParticipant conversationParticipant, List list, List list2, StartCallApiParams params, Function4 addParamsCallback, Function4 addParamsByExternalOpponentIdsCallback) {
        Intrinsics.checkNotNullParameter(servers, "servers");
        Intrinsics.checkNotNullParameter(cid, "cid");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(addParamsCallback, "addParamsCallback");
        Intrinsics.checkNotNullParameter(addParamsByExternalOpponentIdsCallback, "addParamsByExternalOpponentIdsCallback");
        BasicApiRequest.Builder builderParam = BasicApiRequest.Companion.methodBuilder("vchat.startConversation").scope(ApiScope.OPT_SESSION).param("isVideo", params.isVideo()).param("turnServers", servers).param("conversationId", cid).param("createJoinLink", z).param("waitForAdmin", params.isWaitForAdminEnabled()).param("capabilities", params.getHexCapability());
        if (params.isMultipleDevicesEnabled()) {
            GlobalRTCLogger.log("StartConversation", "FEATURE_VOIP_MULTIPLE_DEVICES: Using protocolVersion = 6");
            builderParam.param("protocolVersion", 6);
        }
        String domainId = params.getDomainId();
        if (domainId != null) {
            builderParam.param("domainId", domainId);
        }
        String payload = params.getPayload();
        if (payload != null) {
            builderParam.param("payload", payload);
        }
        if (list != null) {
            addParamsCallback.invoke(conversationParticipant, list, params, builderParam);
        }
        if (list2 != null) {
            addParamsByExternalOpponentIdsCallback.invoke(conversationParticipant, list2, params, builderParam);
        }
        this.$$delegate_0 = builderParam.param("onlyAdminCanShareMovie", !params.isWatchTogetherEnabledForAll()).build(CallInfo.Companion.getPARSER());
    }

    @Override // ru.ok.android.sdk.api.OkApiInterruptedIOHandler
    public Object handleInterruptedIO() {
        return new CallInfo(null, null, null, null, null, null, false, null, null, false, 0, 2047, null);
    }
}
