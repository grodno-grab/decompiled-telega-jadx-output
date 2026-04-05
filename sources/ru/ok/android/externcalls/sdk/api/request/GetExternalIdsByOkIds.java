package ru.ok.android.externcalls.sdk.api.request;

import android.net.Uri;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.api.common.BasicApiRequest;
import ru.ok.android.api.common.StringApiParam;
import ru.ok.android.api.core.ApiExecutableRequest;
import ru.ok.android.api.core.ApiScope;
import ru.ok.android.api.core.ApiScopeAfter;
import ru.ok.android.api.json.JsonParser;
import ru.ok.android.api.json.JsonWriter;
import ru.ok.android.api.session.ApiConfigExtractor;
import ru.ok.android.externcalls.sdk.api.ExternalIdsResponse;
import ru.ok.android.sdk.api.ApiRequestLoggable;
import ru.ok.android.sdk.api.OkApiInterruptedIOHandler;
import ru.ok.android.webrtc.participant.CallParticipant;

/* JADX INFO: compiled from: GetExternalIdsByOkIds.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class GetExternalIdsByOkIds {
    public static final Companion Companion = new Companion(null);

    /* JADX INFO: compiled from: GetExternalIdsByOkIds.kt */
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
            BasicApiRequest.Builder builderParam = BasicApiRequest.Companion.methodBuilder("vchat.getExternalIdsByOkIds").scope(ApiScope.OPT_SESSION).param(GetExternalIdsByOkIds.Companion.mapToStringApiParam(candidates));
            JsonParser INSTANCE = ExternalIdsResponse.INSTANCE;
            Intrinsics.checkNotNullExpressionValue(INSTANCE, "INSTANCE");
            this.$$delegate_0 = builderParam.build(INSTANCE);
        }

        @Override // ru.ok.android.sdk.api.OkApiInterruptedIOHandler
        public Object handleInterruptedIO() {
            return new ExternalIdsResponse(new LinkedHashMap());
        }
    }

    /* JADX INFO: compiled from: GetExternalIdsByOkIds.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final StringApiParam mapToStringApiParam(List list) {
            return new StringApiParam("uids", CollectionsKt.joinToString$default(list, StringUtils.COMMA, null, null, 0, null, new Function1() { // from class: ru.ok.android.externcalls.sdk.api.request.GetExternalIdsByOkIds$Companion$mapToStringApiParam$1
                @Override // kotlin.jvm.functions.Function1
                public final CharSequence invoke(CallParticipant.ParticipantId it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    return String.valueOf(it.id);
                }
            }, 30, null));
        }
    }
}
