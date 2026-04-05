package ru.ok.android.sdk.api.session;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ApiSessionStore.kt */
/* JADX INFO: loaded from: classes5.dex */
public interface ApiSessionStore {
    SessionInfo getSessionInfo();

    void setSessionInfo(SessionInfo sessionInfo);

    /* JADX INFO: compiled from: ApiSessionStore.kt */
    public static final class SessionInfo {
        private final String apiEndpoint;
        private final String sessionKey;
        private final String sessionSecret;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof SessionInfo)) {
                return false;
            }
            SessionInfo sessionInfo = (SessionInfo) obj;
            return Intrinsics.areEqual(this.sessionKey, sessionInfo.sessionKey) && Intrinsics.areEqual(this.sessionSecret, sessionInfo.sessionSecret) && Intrinsics.areEqual(this.apiEndpoint, sessionInfo.apiEndpoint);
        }

        public int hashCode() {
            String str = this.sessionKey;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.sessionSecret;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.apiEndpoint;
            return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
        }

        public String toString() {
            return "SessionInfo(sessionKey=" + this.sessionKey + ", sessionSecret=" + this.sessionSecret + ", apiEndpoint=" + this.apiEndpoint + ")";
        }

        public SessionInfo(String str, String str2, String str3) {
            this.sessionKey = str;
            this.sessionSecret = str2;
            this.apiEndpoint = str3;
        }

        public final String getSessionKey() {
            return this.sessionKey;
        }

        public final String getSessionSecret() {
            return this.sessionSecret;
        }

        public final String getApiEndpoint() {
            return this.apiEndpoint;
        }
    }
}
