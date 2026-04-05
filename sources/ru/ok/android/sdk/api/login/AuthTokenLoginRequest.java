package ru.ok.android.sdk.api.login;

import ru.ok.android.api.common.ApiParamList;
import ru.ok.android.sdk.api.ApiRequestLoggable;

/* JADX INFO: loaded from: classes5.dex */
public class AuthTokenLoginRequest extends LoginRequest implements ApiRequestLoggable {
    private final String authToken;

    public AuthTokenLoginRequest(String str, String str2, String str3, String str4) {
        super(str2, str3, str4);
        this.authToken = str;
    }

    @Override // ru.ok.android.sdk.api.login.LoginRequest
    public String getMethodName() {
        return "auth.anonymLogin";
    }

    @Override // ru.ok.android.sdk.api.login.LoginRequest, ru.ok.android.api.common.AbstractApiRequest
    protected void populateParams(ApiParamList apiParamList) {
        super.populateParams(apiParamList);
        apiParamList.add("session_data", buildSessionData());
    }

    private String buildSessionData() {
        String str = this.deviceId;
        if (str == null) {
            str = "test";
        }
        if (this.authToken != null) {
            return "{\"auth_token\": \"" + this.authToken + "\", \"version\": 3, \"device_id\": \"" + str + "\", \"client_version\": 1}";
        }
        return "{\"version\": 2, \"device_id\": \"" + str + "\", \"client_version\": 1}";
    }
}
