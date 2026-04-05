package ru.ok.android.externcalls.sdk.api.retry;

import io.reactivex.rxjava3.core.Single;
import java.io.IOException;
import java.net.ConnectException;
import java.net.HttpRetryException;
import java.net.NoRouteToHostException;
import java.net.ProtocolException;
import java.net.SocketException;
import java.net.UnknownHostException;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLProtocolException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.api.http.HttpStatusApiException;
import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.utils.retry.Backoff;
import ru.ok.android.webrtc.utils.retry.ExponentialAlgorithm;

/* JADX INFO: compiled from: retry.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class RetryKt {
    public static final Single retryApiCallForOutgoing(Single single, RTCLog logger) {
        Intrinsics.checkNotNullParameter(single, "<this>");
        Intrinsics.checkNotNullParameter(logger, "logger");
        return retryWithFastBackoff(single, logger);
    }

    public static final Single retryApiCallForJoining(Single single, RTCLog logger) {
        Intrinsics.checkNotNullParameter(single, "<this>");
        Intrinsics.checkNotNullParameter(logger, "logger");
        return retryWithFastBackoff(single, logger);
    }

    public static final Single retryApiCallForIncoming(Single single, RTCLog logger) {
        Intrinsics.checkNotNullParameter(single, "<this>");
        Intrinsics.checkNotNullParameter(logger, "logger");
        return retryWithSlowBackoff(single, logger);
    }

    public static final Single retryApiCallForBackgroundWork(Single single, RTCLog logger) {
        Intrinsics.checkNotNullParameter(single, "<this>");
        Intrinsics.checkNotNullParameter(logger, "logger");
        return retryWithSlowBackoff(single, logger);
    }

    public static final Single retryApiCallForFastWorkRequired(Single single, RTCLog logger) {
        Intrinsics.checkNotNullParameter(single, "<this>");
        Intrinsics.checkNotNullParameter(logger, "logger");
        return retryWithFastBackoff(single, logger);
    }

    private static final Single retryWithFastBackoff(Single single, RTCLog rTCLog) {
        return retryApiWithBackoff(single, rTCLog, createFastBackoff());
    }

    private static final Single retryWithSlowBackoff(Single single, RTCLog rTCLog) {
        return retryApiWithBackoff(single, rTCLog, createSlowBackoff());
    }

    /* JADX INFO: renamed from: ru.ok.android.externcalls.sdk.api.retry.RetryKt$retryApiWithBackoff$1, reason: invalid class name */
    /* JADX INFO: compiled from: retry.kt */
    /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1 {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(1, RetryKt.class, "retryApiExceptionFilter", "retryApiExceptionFilter(Ljava/lang/Throwable;)Z", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(Throwable p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            return Boolean.valueOf(RetryKt.retryApiExceptionFilter(p0));
        }
    }

    private static final Single retryApiWithBackoff(Single single, final RTCLog rTCLog, Backoff backoff) {
        return ru.ok.android.webrtc.utils.retry.RetryKt.retryWithBackoff$default(single, backoff, AnonymousClass1.INSTANCE, new Function2() { // from class: ru.ok.android.externcalls.sdk.api.retry.RetryKt.retryApiWithBackoff.2
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((Throwable) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(Throwable throwable, int i) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                rTCLog.log("CallsApiRetry", "retry attempt " + i + " after " + throwable);
            }
        }, new Function1() { // from class: ru.ok.android.externcalls.sdk.api.retry.RetryKt.retryApiWithBackoff.3
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(Throwable it) {
                Intrinsics.checkNotNullParameter(it, "it");
                rTCLog.log("CallsApiRetry", "retry failed with last exception " + it);
            }
        }, null, 16, null);
    }

    private static final Backoff createFastBackoff() {
        return new Backoff(new ExponentialAlgorithm(0L, 0L, 0.0f, 0.0f, 15, null), 3, 5000L);
    }

    private static final Backoff createSlowBackoff() {
        return new Backoff(new ExponentialAlgorithm(1000L, 0L, 2.0f, 0.0f, 10, null), 3, 10000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean retryApiExceptionFilter(Throwable th) {
        if ((th instanceof UnknownHostException) || (th instanceof ConnectException) || (th instanceof NoRouteToHostException) || (th instanceof SocketException) || (th instanceof SSLProtocolException) || (th instanceof SSLPeerUnverifiedException) || (th instanceof SSLHandshakeException) || (th instanceof SSLException) || (th instanceof HttpRetryException)) {
            return true;
        }
        if (th instanceof HttpStatusApiException) {
            int statusCode = ((HttpStatusApiException) th).getStatusCode();
            if (statusCode == 502 || statusCode == 504) {
                return true;
            }
        } else if ((th instanceof ProtocolException) || (th instanceof IOException)) {
            return true;
        }
        return false;
    }
}
