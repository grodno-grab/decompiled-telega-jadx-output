package ru.ok.android.sdk.api.config;

import android.net.Uri;
import java.util.Objects;
import ru.ok.android.api.core.ApiConfig;

/* JADX INFO: loaded from: classes5.dex */
public class SdkApiConfig {
    public static final SdkApiConfig DEFAULT;
    public static final SdkApiConfig EMPTY;
    private final ApiConfig actual;
    public final SimpleSnapshotMap uris;

    static {
        SdkApiConfig sdkApiConfig = new SdkApiConfig(SimpleSnapshotMap.empty(), ApiConfig.EMPTY);
        EMPTY = sdkApiConfig;
        DEFAULT = sdkApiConfig.withUri("api", Uri.parse("https://api.odnoklassniki.ru"));
    }

    private SdkApiConfig(SimpleSnapshotMap simpleSnapshotMap, ApiConfig apiConfig) {
        this.uris = simpleSnapshotMap;
        this.actual = apiConfig;
    }

    public SdkApiConfig withUri(String str, Uri uri) {
        SimpleSnapshotMap simpleSnapshotMapWith = this.uris.with(str, uri);
        return simpleSnapshotMapWith == this.uris ? this : new SdkApiConfig(simpleSnapshotMapWith, this.actual);
    }

    public SdkApiConfig withApplication(String str) {
        return Objects.equals(str, this.actual.getApplicationKey()) ? this : new SdkApiConfig(this.uris, this.actual.withApplication(str));
    }

    public SdkApiConfig withSession(String str, String str2) {
        return (Objects.equals(str, this.actual.getSessionKey()) && Objects.equals(str2, this.actual.getSessionSecret())) ? this : new SdkApiConfig(this.uris, this.actual.withSession(str, str2));
    }

    public Uri getUri(String str) {
        return (Uri) this.uris.get(str);
    }

    public Uri getApiAddressUri() {
        return getUri("api");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        SdkApiConfig sdkApiConfig = (SdkApiConfig) obj;
        return this.actual.equals(sdkApiConfig.actual) && this.uris.equals(sdkApiConfig.uris);
    }

    public int hashCode() {
        return (this.actual.hashCode() * 31) + this.uris.hashCode();
    }

    public String toString() {
        return "SdkApiConfig{apiConfig=" + this.actual + ", uris=" + this.uris + '}';
    }

    public String getAuthToken() {
        return this.actual.getAuthToken();
    }

    public String getSessionKey() {
        return this.actual.getSessionKey();
    }

    public String getSessionSecret() {
        return this.actual.getSessionSecret();
    }

    public ApiConfig getApiConfig() {
        return this.actual;
    }
}
