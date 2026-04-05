package ru.ok.android.api.core;

import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: compiled from: ApiConfig.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class ApiConfig {
    public static final Companion Companion = new Companion(null);
    public static final ApiConfig EMPTY = new ApiConfig(null, null, null, null, null);
    private final String applicationKey;
    private final String authToken;
    private final String sessionKey;
    private final String sessionSecret;
    private final String userId;

    private ApiConfig(String str, String str2, String str3, String str4, String str5) {
        this.applicationKey = str;
        this.userId = str2;
        this.authToken = str3;
        this.sessionKey = str4;
        this.sessionSecret = str5;
    }

    public final String getApplicationKey() {
        return this.applicationKey;
    }

    public final String getAuthToken() {
        return this.authToken;
    }

    public final String getUserId() {
        return this.userId;
    }

    public final String getSessionKey() {
        return this.sessionKey;
    }

    public final String getSessionSecret() {
        return this.sessionSecret;
    }

    public final ApiConfig withApplication(String appKey) {
        Intrinsics.checkNotNullParameter(appKey, "appKey");
        if (this.sessionKey != null) {
            throw new IllegalStateException("Some session key");
        }
        if (this.authToken == null) {
            return Intrinsics.areEqual(appKey, this.applicationKey) ? this : new ApiConfig(appKey, this.userId, this.authToken, this.sessionKey, this.sessionSecret);
        }
        throw new IllegalStateException("Some auth token");
    }

    public final ApiConfig withUser(String userId, String token) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(token, "token");
        if (this.applicationKey != null) {
            return (Intrinsics.areEqual(userId, this.userId) && Intrinsics.areEqual(token, this.authToken)) ? this : new ApiConfig(this.applicationKey, userId, token, this.sessionKey, this.sessionSecret);
        }
        throw new IllegalStateException("No application key");
    }

    public final ApiConfig withSession(String sessionKey, String sessionSecret) {
        Intrinsics.checkNotNullParameter(sessionKey, "sessionKey");
        Intrinsics.checkNotNullParameter(sessionSecret, "sessionSecret");
        if (this.applicationKey != null) {
            return (Intrinsics.areEqual(sessionKey, this.sessionKey) && Intrinsics.areEqual(sessionSecret, this.sessionSecret)) ? this : new ApiConfig(this.applicationKey, this.userId, this.authToken, sessionKey, sessionSecret);
        }
        throw new IllegalStateException("No app key");
    }

    public final ApiConfig withoutUser() {
        return this.userId == null ? this : new ApiConfig(this.applicationKey, null, null, null, null);
    }

    public final ApiConfig withoutSession() {
        return this.sessionKey == null ? this : new ApiConfig(this.applicationKey, this.userId, this.authToken, null, null);
    }

    public int hashCode() {
        String str = this.applicationKey;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.userId;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.authToken;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.sessionKey;
        int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.sessionSecret;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof ApiConfig) {
                ApiConfig apiConfig = (ApiConfig) obj;
                if (!Intrinsics.areEqual(this.sessionSecret, apiConfig.sessionSecret) || !Intrinsics.areEqual(this.sessionKey, apiConfig.sessionKey) || !Intrinsics.areEqual(this.authToken, apiConfig.authToken) || !Intrinsics.areEqual(this.userId, apiConfig.userId) || !Intrinsics.areEqual(this.applicationKey, apiConfig.applicationKey)) {
                }
            }
            return false;
        }
        return true;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("ApiConfig{appKey='");
        sb.append(this.applicationKey);
        sb.append("', userId='");
        sb.append(this.userId);
        sb.append("', token='");
        sb.append(this.authToken);
        sb.append("', sessionKey='");
        sb.append(this.sessionKey);
        sb.append("', sessionSecret='");
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        Locale locale = Locale.US;
        String str = this.sessionSecret;
        String str2 = String.format(locale, "0x%08x", Arrays.copyOf(new Object[]{Integer.valueOf(str != null ? str.hashCode() : 0)}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(locale, format, *args)");
        sb.append(str2);
        sb.append("'}");
        return sb.toString();
    }

    /* JADX INFO: compiled from: ApiConfig.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
