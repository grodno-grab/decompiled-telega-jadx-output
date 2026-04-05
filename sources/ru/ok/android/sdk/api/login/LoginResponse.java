package ru.ok.android.sdk.api.login;

import ru.ok.android.api.json.JsonParser;
import ru.ok.android.api.json.JsonReader;

/* JADX INFO: loaded from: classes5.dex */
public class LoginResponse {
    public static final JsonParser PARSER = new JsonParser() { // from class: ru.ok.android.sdk.api.login.LoginResponse$$ExternalSyntheticLambda0
        @Override // ru.ok.android.api.json.JsonParser
        public final Object parse(JsonReader jsonReader) {
            return LoginResponse.parse(jsonReader);
        }
    };
    public String apiServer;
    public String authenticationHash;
    public String authenticationToken;
    public String secretSessionKey;
    public String sessionKey;
    public String uid;

    public static LoginResponse parse(JsonReader jsonReader) {
        LoginResponse loginResponse = new LoginResponse();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strName = jsonReader.name();
            strName.hashCode();
            switch (strName) {
                case "auth_token":
                    loginResponse.authenticationToken = jsonReader.stringValue();
                    break;
                case "session_key":
                    loginResponse.sessionKey = jsonReader.stringValue();
                    break;
                case "uid":
                    loginResponse.uid = jsonReader.stringValue();
                    break;
                case "session_secret_key":
                    loginResponse.secretSessionKey = jsonReader.stringValue();
                    break;
                case "auth_hash":
                    loginResponse.authenticationHash = jsonReader.stringValue();
                    break;
                case "api_server":
                    loginResponse.apiServer = jsonReader.stringValue();
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return loginResponse;
    }

    public String toString() {
        return "LoginResponse{uid='" + this.uid + "', sessionKey='" + this.sessionKey + "', secretSessionKey='" + this.secretSessionKey + "', authenticationToken='" + this.authenticationToken + "', apiServer='" + this.apiServer + "', authenticationHash='" + this.authenticationHash + "'}";
    }
}
