package ru.ok.android.sdk.api;

/* JADX INFO: loaded from: classes5.dex */
public interface ConfigurationStore {
    public static final ConfigurationStore STUB = new ConfigurationStore() { // from class: ru.ok.android.sdk.api.ConfigurationStore$$ExternalSyntheticLambda0
        @Override // ru.ok.android.sdk.api.ConfigurationStore
        public final String getAppKey() {
            return ConfigurationStore.lambda$static$0();
        }
    };

    String getAppKey();

    default SessionInfo getSessionInfo() {
        return null;
    }

    default void setSessionInfo(SessionInfo sessionInfo) {
    }

    default String getBaseEndpoint() {
        return "https://api.ok.ru";
    }

    public static class SessionInfo {
        public final String apiEndpoint;
        public final String authToken;
        public final String sessionKey;
        public final String sessionSecret;

        public SessionInfo(String str, String str2, String str3, String str4) {
            this.sessionKey = str;
            this.sessionSecret = str2;
            this.apiEndpoint = str3;
            this.authToken = str4;
        }

        public String toString() {
            return "SessionInfo{sessionKey='" + this.sessionKey + "', sessionSecret='" + this.sessionSecret + "', apiEndpoint='" + this.apiEndpoint + "', authToken='" + this.authToken + "'}";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static /* synthetic */ String lambda$static$0() {
        return "";
    }
}
