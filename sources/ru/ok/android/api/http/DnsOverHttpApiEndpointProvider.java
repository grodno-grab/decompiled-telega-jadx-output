package ru.ok.android.api.http;

import android.net.Uri;
import android.os.SystemClock;
import com.fasterxml.jackson.core.JsonPointer;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import ru.ok.android.api.core.ApiUris;
import ru.ok.android.api.http.GoogleDns;

/* JADX INFO: compiled from: DnsOverHttpApiEndpointProvider.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class DnsOverHttpApiEndpointProvider implements HttpApiEndpointProvider {
    public static final Companion Companion = new Companion(null);
    private final CacheStrategy cacheStrategy;
    private final HttpApiEndpointProvider delegate;
    private volatile long expireRealtime;
    private final FallbackStrategy fallbackStrategy;
    private volatile Uri resolvedEndpoint;

    /* JADX INFO: compiled from: DnsOverHttpApiEndpointProvider.kt */
    public enum CacheStrategy {
        ONCE,
        TTL,
        NEVER
    }

    /* JADX INFO: compiled from: DnsOverHttpApiEndpointProvider.kt */
    public enum FallbackStrategy {
        REPORT,
        ONCE,
        FOREVER
    }

    /* JADX INFO: compiled from: DnsOverHttpApiEndpointProvider.kt */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[FallbackStrategy.values().length];
            try {
                iArr[FallbackStrategy.REPORT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FallbackStrategy.ONCE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FallbackStrategy.FOREVER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[CacheStrategy.values().length];
            try {
                iArr2[CacheStrategy.ONCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[CacheStrategy.TTL.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[CacheStrategy.NEVER.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public DnsOverHttpApiEndpointProvider(HttpApiEndpointProvider delegate, CacheStrategy cacheStrategy, FallbackStrategy fallbackStrategy) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(cacheStrategy, "cacheStrategy");
        Intrinsics.checkNotNullParameter(fallbackStrategy, "fallbackStrategy");
        this.delegate = delegate;
        this.cacheStrategy = cacheStrategy;
        this.fallbackStrategy = fallbackStrategy;
        this.expireRealtime = Long.MIN_VALUE;
    }

    @Override // ru.ok.android.api.http.HttpApiEndpointProvider
    public Uri getApiEndpoint(String authority) {
        Intrinsics.checkNotNullParameter(authority, "authority");
        Uri apiEndpoint = this.delegate.getApiEndpoint(authority);
        if (!Intrinsics.areEqual(authority, "api")) {
            return apiEndpoint;
        }
        Uri http_uri_api_default = ApiUris.INSTANCE.getHTTP_URI_API_DEFAULT();
        String string = apiEndpoint.toString();
        Intrinsics.checkNotNullExpressionValue(string, "lhs.toString()");
        String string2 = http_uri_api_default.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "rhs.toString()");
        if (!Intrinsics.areEqual(string, string2)) {
            int lastIndex = StringsKt.endsWith$default((CharSequence) string, JsonPointer.SEPARATOR, false, 2, (Object) null) ? StringsKt.getLastIndex(string) : string.length();
            if (lastIndex != (StringsKt.endsWith$default((CharSequence) string2, JsonPointer.SEPARATOR, false, 2, (Object) null) ? StringsKt.getLastIndex(string2) : string2.length()) || !StringsKt.regionMatches$default(string, 0, string2, 0, lastIndex, false, 16, null)) {
                return apiEndpoint;
            }
        }
        if (SystemClock.elapsedRealtime() > this.expireRealtime) {
            synchronized (this) {
                try {
                    if (SystemClock.elapsedRealtime() > this.expireRealtime) {
                        long jElapsedRealtime = Long.MAX_VALUE;
                        try {
                            GoogleDns.Answer answerResolve$default = GoogleDns.resolve$default(GoogleDns.INSTANCE, "api._endpoint.ok.ru.", 16, null, 4, null);
                            String string3 = StringsKt.trim(answerResolve$default.getDataUnquoted()).toString();
                            if (StringsKt.contains$default((CharSequence) string3, ' ', false, 2, (Object) null)) {
                                string3 = string3.substring(StringsKt.lastIndexOf$default((CharSequence) string3, ' ', 0, false, 6, (Object) null) + 1);
                                Intrinsics.checkNotNullExpressionValue(string3, "this as java.lang.String).substring(startIndex)");
                            }
                            if (StringsKt.endsWith$default((CharSequence) string3, JsonPointer.SEPARATOR, false, 2, (Object) null)) {
                                string3 = string3.substring(0, StringsKt.getLastIndex(string3));
                                Intrinsics.checkNotNullExpressionValue(string3, "this as java.lang.String…ing(startIndex, endIndex)");
                            }
                            Uri fetchedEndpoint = Uri.parse(string3);
                            this.resolvedEndpoint = fetchedEndpoint;
                            int i = WhenMappings.$EnumSwitchMapping$1[this.cacheStrategy.ordinal()];
                            if (i != 1) {
                                if (i == 2) {
                                    jElapsedRealtime = SystemClock.elapsedRealtime() + ((long) answerResolve$default.getTtlMillis());
                                } else {
                                    if (i != 3) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    jElapsedRealtime = Long.MIN_VALUE;
                                }
                            }
                            this.expireRealtime = jElapsedRealtime;
                            Intrinsics.checkNotNullExpressionValue(fetchedEndpoint, "fetchedEndpoint");
                            return fetchedEndpoint;
                        } catch (Exception e) {
                            int i2 = WhenMappings.$EnumSwitchMapping$0[this.fallbackStrategy.ordinal()];
                            if (i2 != 1) {
                                if (i2 == 2) {
                                    jElapsedRealtime = Long.MIN_VALUE;
                                } else if (i2 != 3) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                this.expireRealtime = jElapsedRealtime;
                                Uri uri = this.resolvedEndpoint;
                                return uri == null ? apiEndpoint : uri;
                            }
                            throw e;
                        }
                    }
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        Uri uri2 = this.resolvedEndpoint;
        return uri2 == null ? apiEndpoint : uri2;
    }

    /* JADX INFO: compiled from: DnsOverHttpApiEndpointProvider.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
