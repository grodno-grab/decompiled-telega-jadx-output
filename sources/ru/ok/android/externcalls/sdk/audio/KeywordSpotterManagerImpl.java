package ru.ok.android.externcalls.sdk.audio;

import android.os.Handler;
import android.os.Looper;
import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers;
import io.reactivex.rxjava3.core.Single;
import io.reactivex.rxjava3.disposables.Disposable;
import io.reactivex.rxjava3.functions.Consumer;
import io.reactivex.rxjava3.subjects.BehaviorSubject;
import java.util.Arrays;
import java.util.concurrent.TimeUnit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.webrtc.NativeDoubleArrayConsumer;
import ru.ok.android.externcalls.sdk.audio.KeywordSpotterManager;
import ru.ok.android.externcalls.sdk.audio.KeywordSpotterManagerImpl;
import ru.ok.android.externcalls.sdk.audio.internal.KeywordSpotterConfigProvider;
import ru.ok.android.externcalls.sdk.stat.kws.ConversationKwsStat;
import ru.ok.android.webrtc.Call;
import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.kws.KeywordSpotterParams;
import ru.ok.android.webrtc.utils.time.TimeProvider;

/* JADX INFO: compiled from: KeywordSpotterManagerImpl.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class KeywordSpotterManagerImpl implements KeywordSpotterManager {
    public static final Companion Companion = new Companion(null);
    private final Call call;
    private final NativeDoubleArrayConsumer.Consumer consumer;
    private final Disposable initDisposable;
    private final RTCLog logger;
    private final Handler mainHandler;
    private Disposable shutDownDisposable;
    private long startTimeMs;
    private final ConversationKwsStat stat;
    private final TimeProvider timeProvider;
    private Disposable turnOffDisposable;
    private final BehaviorSubject turnOffInMs;

    public KeywordSpotterManagerImpl(Call call, ConversationKwsStat stat, KeywordSpotterConfigProvider configProvider, TimeProvider timeProvider, RTCLog logger) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(stat, "stat");
        Intrinsics.checkNotNullParameter(configProvider, "configProvider");
        Intrinsics.checkNotNullParameter(timeProvider, "timeProvider");
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.call = call;
        this.stat = stat;
        this.timeProvider = timeProvider;
        this.logger = logger;
        BehaviorSubject behaviorSubjectCreate = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create(...)");
        this.turnOffInMs = behaviorSubjectCreate;
        Disposable disposableDisposed = Disposable.disposed();
        Intrinsics.checkNotNullExpressionValue(disposableDisposed, "disposed(...)");
        this.turnOffDisposable = disposableDisposed;
        Disposable disposableDisposed2 = Disposable.disposed();
        Intrinsics.checkNotNullExpressionValue(disposableDisposed2, "disposed(...)");
        this.shutDownDisposable = disposableDisposed2;
        Disposable disposableSubscribe = configProvider.getConfig().observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: ru.ok.android.externcalls.sdk.audio.KeywordSpotterManagerImpl$initDisposable$1
            @Override // io.reactivex.rxjava3.functions.Consumer
            public final void accept(KeywordSpotterManager.KeywordSpotterConfig config) {
                Intrinsics.checkNotNullParameter(config, "config");
                this.this$0.logger.log("KeywordSpotterManagerImpl", "Wordspotter control config ready: " + config);
                if (config.getTurnOffInMs() != null) {
                    this.this$0.turnOffInMs.onNext(config.getTurnOffInMs());
                }
            }
        }, new Consumer() { // from class: ru.ok.android.externcalls.sdk.audio.KeywordSpotterManagerImpl$initDisposable$2
            @Override // io.reactivex.rxjava3.functions.Consumer
            public final void accept(Throwable ex) {
                Intrinsics.checkNotNullParameter(ex, "ex");
                this.this$0.logger.logException("KeywordSpotterManagerImpl", "Error getting wordspotter control config", ex);
            }
        });
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        this.initDisposable = disposableSubscribe;
        this.mainHandler = new Handler(Looper.getMainLooper());
        this.consumer = new NativeDoubleArrayConsumer.Consumer() { // from class: ru.ok.android.externcalls.sdk.audio.KeywordSpotterManagerImpl$$ExternalSyntheticLambda0
            @Override // org.webrtc.NativeDoubleArrayConsumer.Consumer
            public final void consume(Double[] dArr) {
                KeywordSpotterManagerImpl.consumer$lambda$2(this.f$0, dArr);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void consumer$lambda$2(final KeywordSpotterManagerImpl this$0, final Double[] dArr) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNull(dArr);
        for (Double d : dArr) {
            RTCLog rTCLog = this$0.logger;
            String str = String.format("%6f", Arrays.copyOf(new Object[]{d}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            rTCLog.log("KeywordSpotterManagerImpl", "Keyword detected: " + str);
        }
        if (dArr.length == 0) {
            return;
        }
        this$0.mainHandler.post(new Runnable() { // from class: ru.ok.android.externcalls.sdk.audio.KeywordSpotterManagerImpl$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                KeywordSpotterManagerImpl.consumer$lambda$2$lambda$1(this.f$0, dArr);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void consumer$lambda$2$lambda$1(KeywordSpotterManagerImpl this$0, Double[] dArr) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ConversationKwsStat conversationKwsStat = this$0.stat;
        Intrinsics.checkNotNull(dArr);
        conversationKwsStat.onKeyword((float) ArraysKt.maxOrThrow(dArr));
    }

    @Override // ru.ok.android.externcalls.sdk.audio.KeywordSpotterManager
    public void setKeywordSpotterParams(KeywordSpotterManager.KeywordSpotterParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.logger.log("KeywordSpotterManagerImpl", "Cleaning scheduled actions");
        this.turnOffDisposable.dispose();
        this.shutDownDisposable.dispose();
        this.logger.log("KeywordSpotterManagerImpl", "Updating wordspotter stat with params " + params);
        this.call.setKeywordSpotterParams(new KeywordSpotterParams(params.isEnabled(), params.getFilePath(), this.consumer));
        if (params.isEnabled()) {
            this.startTimeMs = this.timeProvider.getMsSinceBoot();
            Disposable disposableSubscribe = this.turnOffInMs.observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: ru.ok.android.externcalls.sdk.audio.KeywordSpotterManagerImpl.setKeywordSpotterParams.1
                @Override // io.reactivex.rxjava3.functions.Consumer
                public final void accept(Long l) {
                    KeywordSpotterManagerImpl.this.scheduleTurnOff(RangesKt.coerceAtLeast(l.longValue() - (KeywordSpotterManagerImpl.this.timeProvider.getMsSinceBoot() - KeywordSpotterManagerImpl.this.startTimeMs), 0L));
                }
            }, new Consumer() { // from class: ru.ok.android.externcalls.sdk.audio.KeywordSpotterManagerImpl.setKeywordSpotterParams.2
                @Override // io.reactivex.rxjava3.functions.Consumer
                public final void accept(Throwable ex) {
                    Intrinsics.checkNotNullParameter(ex, "ex");
                    KeywordSpotterManagerImpl.this.logger.logException("KeywordSpotterManagerImpl", "Error on schedule worspotter shutdown", ex);
                }
            });
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            this.turnOffDisposable = disposableSubscribe;
        }
    }

    public final void release() {
        this.logger.log("KeywordSpotterManagerImpl", "Releasing wordspotter manager");
        this.initDisposable.dispose();
        this.turnOffDisposable.dispose();
        this.shutDownDisposable.dispose();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void scheduleTurnOff(long j) {
        this.logger.log("KeywordSpotterManagerImpl", "Schedule wordspotter shutdown in " + j + " ms");
        Disposable disposableSubscribe = Single.timer(j, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AnonymousClass1(), new Consumer() { // from class: ru.ok.android.externcalls.sdk.audio.KeywordSpotterManagerImpl.scheduleTurnOff.2
            @Override // io.reactivex.rxjava3.functions.Consumer
            public final void accept(Throwable ex) {
                Intrinsics.checkNotNullParameter(ex, "ex");
                KeywordSpotterManagerImpl.this.logger.logException("KeywordSpotterManagerImpl", "Error on worspotter shutdown", ex);
            }
        });
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        this.shutDownDisposable = disposableSubscribe;
    }

    /* JADX INFO: renamed from: ru.ok.android.externcalls.sdk.audio.KeywordSpotterManagerImpl$scheduleTurnOff$1, reason: invalid class name */
    /* JADX INFO: compiled from: KeywordSpotterManagerImpl.kt */
    static final class AnonymousClass1 implements Consumer {
        AnonymousClass1() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void accept$lambda$0(Double[] dArr) {
        }

        @Override // io.reactivex.rxjava3.functions.Consumer
        public /* bridge */ /* synthetic */ void accept(Object obj) {
            accept(((Number) obj).longValue());
        }

        public final void accept(long j) {
            KeywordSpotterManagerImpl.this.logger.log("KeywordSpotterManagerImpl", "Turning wordspotter off");
            KeywordSpotterManagerImpl.this.call.setKeywordSpotterParams(new KeywordSpotterParams(false, null, new NativeDoubleArrayConsumer.Consumer() { // from class: ru.ok.android.externcalls.sdk.audio.KeywordSpotterManagerImpl$scheduleTurnOff$1$$ExternalSyntheticLambda0
                @Override // org.webrtc.NativeDoubleArrayConsumer.Consumer
                public final void consume(Double[] dArr) {
                    KeywordSpotterManagerImpl.AnonymousClass1.accept$lambda$0(dArr);
                }
            }));
        }
    }

    /* JADX INFO: compiled from: KeywordSpotterManagerImpl.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
