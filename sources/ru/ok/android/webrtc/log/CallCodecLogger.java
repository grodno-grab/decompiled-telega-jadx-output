package ru.ok.android.webrtc.log;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import io.reactivex.rxjava3.core.Completable;
import io.reactivex.rxjava3.disposables.CompositeDisposable;
import io.reactivex.rxjava3.disposables.Disposable;
import io.reactivex.rxjava3.schedulers.Schedulers;
import java.util.Locale;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.RTCStatistics;
import ru.ok.android.webrtc.StatKeys;

/* JADX INFO: loaded from: classes5.dex */
public final class CallCodecLogger {
    public final RTCLog a;
    public final RTCStatistics b;
    public final CompositeDisposable c;

    public CallCodecLogger(RTCLog logger, RTCStatistics stat) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(stat, "stat");
        this.a = logger;
        this.b = stat;
        this.c = new CompositeDisposable();
    }

    public static final Unit a(CallCodecLogger this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.a();
        return Unit.INSTANCE;
    }

    public final void logCodecs() {
        Disposable disposableSubscribe = Completable.fromCallable(new Callable() { // from class: ru.ok.android.webrtc.log.CallCodecLogger$$ExternalSyntheticLambda0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return CallCodecLogger.a(this.f$0);
            }
        }).subscribeOn(Schedulers.computation()).subscribe();
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        this.c.add(disposableSubscribe);
    }

    public final void release() {
        this.c.dispose();
    }

    public final void a() {
        int codecCount = MediaCodecList.getCodecCount();
        for (int i = 0; i < codecCount; i++) {
            try {
                MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i);
                String name = codecInfoAt.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                Locale locale = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
                String lowerCase = name.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                String[] supportedTypes = codecInfoAt.getSupportedTypes();
                this.a.log("OKRTCCall", "codec=" + codecInfoAt.getName());
                Intrinsics.checkNotNull(supportedTypes);
                int length = supportedTypes.length;
                for (int i2 = 0; i2 < length; i2++) {
                    String str = supportedTypes[i2];
                    Intrinsics.checkNotNull(str);
                    if (StringsKt.contains$default((CharSequence) str, (CharSequence) "avc", false, 2, (Object) null)) {
                        this.b.log(StatKeys.app_event, "rtc.enc.hw." + lowerCase, (String) null);
                    }
                }
            } catch (Exception e) {
                this.a.reportException("OKRTCCall", "codec.log", e);
            }
        }
    }
}
