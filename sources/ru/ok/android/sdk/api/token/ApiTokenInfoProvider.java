package ru.ok.android.sdk.api.token;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ApiTokenInfoProvider.kt */
/* JADX INFO: loaded from: classes5.dex */
public interface ApiTokenInfoProvider {
    Info getTokenInfo();

    /* JADX INFO: compiled from: ApiTokenInfoProvider.kt */
    public static final class Info {
        private final String apiEndpoint;
        private final String token;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Info)) {
                return false;
            }
            Info info = (Info) obj;
            return Intrinsics.areEqual(this.token, info.token) && Intrinsics.areEqual(this.apiEndpoint, info.apiEndpoint);
        }

        public int hashCode() {
            String str = this.token;
            return ((str == null ? 0 : str.hashCode()) * 31) + this.apiEndpoint.hashCode();
        }

        public String toString() {
            return "Info(token=" + this.token + ", apiEndpoint=" + this.apiEndpoint + ")";
        }

        public Info(String str, String apiEndpoint) {
            Intrinsics.checkNotNullParameter(apiEndpoint, "apiEndpoint");
            this.token = str;
            this.apiEndpoint = apiEndpoint;
        }

        public final String getToken() {
            return this.token;
        }

        public final String getApiEndpoint() {
            return this.apiEndpoint;
        }
    }
}
