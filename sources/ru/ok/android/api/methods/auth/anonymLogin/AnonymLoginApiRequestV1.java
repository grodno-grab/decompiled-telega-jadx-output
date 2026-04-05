package ru.ok.android.api.methods.auth.anonymLogin;

import android.net.Uri;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.api.core.ApiExecutableRequest;
import ru.ok.android.api.core.ApiScope;
import ru.ok.android.api.core.ApiScopeAfter;
import ru.ok.android.api.core.ApiUris;
import ru.ok.android.api.json.JsonParser;
import ru.ok.android.api.json.JsonWriter;
import ru.ok.android.api.methods.authV2.anonymLogin.AnonymLoginApiExtractor;
import ru.ok.android.api.methods.authV2.anonymLogin.AnonymLoginApiParser;
import ru.ok.android.api.session.ApiConfigExtractor;

/* JADX INFO: compiled from: AnonymLoginApiRequestV1.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class AnonymLoginApiRequestV1 implements ApiExecutableRequest {
    public static final Companion Companion = new Companion(null);
    public static final Uri URI = ApiUris.methodUri("auth.anonymLogin");
    private final String deviceId;
    private final String gaid;
    private final String mtid;
    private final String oaid;

    public AnonymLoginApiRequestV1(String deviceId, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        this.deviceId = deviceId;
        this.gaid = str;
        this.oaid = str2;
        this.mtid = str3;
    }

    @Override // ru.ok.android.api.core.ApiRequest
    public Uri getUri() {
        return URI;
    }

    @Override // ru.ok.android.api.core.ApiRequest
    public ApiScope getScope() {
        return ApiScope.APPLICATION;
    }

    @Override // ru.ok.android.api.core.ApiExecutableRequest
    public ApiScopeAfter getScopeAfter() {
        return ApiScopeAfter.ANONYMOUS_SESSION;
    }

    @Override // ru.ok.android.api.core.ApiRequest
    public void writeParams(JsonWriter writer) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        writer.name("session_data");
        writer.beginObject();
        writer.name("device_id").value(this.deviceId);
        writer.name("version").value(2);
        writer.name("client_version").value("android_8");
        writer.name("client_type").value("SDK_ANDROID");
        writer.endObject();
        String str = this.gaid;
        if (str != null) {
            writer.name("gaid").value(str);
        }
        String str2 = this.oaid;
        if (str2 != null) {
            writer.name(CommonUrlParts.HUAWEI_OAID).value(str2);
        }
        String str3 = this.mtid;
        if (str3 != null) {
            writer.name("mtid").value(str3);
        }
    }

    @Override // ru.ok.android.api.core.ApiExecutableRequest
    public JsonParser getOkParser() {
        return AnonymLoginApiParser.INSTANCE;
    }

    @Override // ru.ok.android.api.core.ApiExecutableRequest
    public ApiConfigExtractor getConfigExtractor() {
        return AnonymLoginApiExtractor.INSTANCE;
    }

    /* JADX INFO: compiled from: AnonymLoginApiRequestV1.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
