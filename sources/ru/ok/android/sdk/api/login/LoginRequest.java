package ru.ok.android.sdk.api.login;

import android.net.Uri;
import ru.ok.android.api.common.AbstractApiRequest;
import ru.ok.android.api.common.ApiParamList;
import ru.ok.android.api.core.ApiScope;
import ru.ok.android.api.core.ApiUris;

/* JADX INFO: loaded from: classes5.dex */
public abstract class LoginRequest extends AbstractApiRequest {
    protected final String deviceId;
    protected final String referrer;
    protected final String verificationToken;

    public abstract String getMethodName();

    LoginRequest(String str, String str2, String str3) {
        this.deviceId = str;
        this.referrer = str2;
        this.verificationToken = str3;
    }

    @Override // ru.ok.android.api.core.ApiRequest
    public ApiScope getScope() {
        return ApiScope.APPLICATION;
    }

    @Override // ru.ok.android.api.common.AbstractApiRequest
    protected void populateParams(ApiParamList apiParamList) {
        apiParamList.add("referrer", this.referrer);
        apiParamList.add("deviceId", this.deviceId);
        apiParamList.add("verification_supported", true);
        apiParamList.add("verification_token", this.verificationToken);
        apiParamList.add("verification_supported_v", "1");
        apiParamList.add("client", "test");
        apiParamList.add("gen_token", true);
    }

    @Override // ru.ok.android.api.core.ApiRequest
    public final Uri getUri() {
        return ApiUris.methodUri(getMethodName());
    }
}
