package ru.ok.android.sdk.api.dns.dns;

import android.os.SystemClock;
import ru.ok.android.sdk.api.ExternApiConfigProvider;
import ru.ok.android.sdk.api.dns.GoogleDns;

/* JADX INFO: loaded from: classes5.dex */
public class ApiEndpointResolver {
    private static final ApiEndpointResolver INSTANCE = new ApiEndpointResolver();
    private ExternApiConfigProvider apiConfigProvider;
    private String cachedUrl;
    private boolean enable = false;
    private long expireRealtime;

    private ApiEndpointResolver() {
    }

    public static ApiEndpointResolver getInstance() {
        return INSTANCE;
    }

    public void overrideUri() {
        if (this.enable) {
            ExternApiConfigProvider externApiConfigProvider = this.apiConfigProvider;
            if ((externApiConfigProvider == null || externApiConfigProvider.getApiConfig() == null || "https://api.ok.ru".equals(this.apiConfigProvider.getApiConfig().getApiAddressUri().toString())) && getCachedUrl() == null) {
                try {
                    GoogleDns.Answer answerResolve = GoogleDns.resolve("api._endpoint.ok.ru.", 16);
                    setCachedUrl(parseUrl(answerResolve.data), SystemClock.elapsedRealtime() + (((long) answerResolve.ttl) * 1000));
                } catch (Exception unused) {
                    setCachedUrl(null, 0L);
                }
            }
        }
    }

    private synchronized String getCachedUrl() {
        try {
            if (SystemClock.elapsedRealtime() > this.expireRealtime) {
                this.cachedUrl = null;
                this.expireRealtime = 0L;
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.cachedUrl;
    }

    private synchronized void setCachedUrl(String str, long j) {
        this.cachedUrl = str;
        this.expireRealtime = j;
    }

    private static String parseUrl(String str) {
        String strTrim = str.trim();
        if (strTrim.charAt(0) == '\"' && strTrim.charAt(strTrim.length() - 1) == '\"') {
            strTrim = strTrim.substring(1, strTrim.length() - 1).trim();
        }
        return strTrim.indexOf(32) > 0 ? strTrim.substring(strTrim.lastIndexOf(32) + 1) : strTrim;
    }
}
