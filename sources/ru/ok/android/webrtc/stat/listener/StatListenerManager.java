package ru.ok.android.webrtc.stat.listener;

import android.os.Handler;
import android.os.Looper;
import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers;
import io.reactivex.rxjava3.core.Observable;
import io.reactivex.rxjava3.core.Single;
import io.reactivex.rxjava3.core.SingleEmitter;
import io.reactivex.rxjava3.core.SingleOnSubscribe;
import io.reactivex.rxjava3.disposables.Disposable;
import io.reactivex.rxjava3.functions.Consumer;
import io.reactivex.rxjava3.functions.Function;
import io.reactivex.rxjava3.schedulers.Schedulers;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import okcalls.j3;
import okcalls.k3;
import org.webrtc.StatsReport;
import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.RTCStatsObserver;
import ru.ok.android.webrtc.Topology;
import ru.ok.android.webrtc.stat.listener.StatListenerManager;
import ru.ok.android.webrtc.stat.listener.mapper.WebRTCToInternalStatsMapper;
import ru.ok.android.webrtc.stat.rtc.RTCStat;
import ru.ok.android.webrtc.topology.StatsCallback;
import ru.ok.android.webrtc.topology.StatsObserver;
import ru.ok.android.webrtc.utils.time.TimeProvider;

/* JADX INFO: loaded from: classes5.dex */
public final class StatListenerManager {
    public final RTCLog a;
    public final WebRTCToInternalStatsMapper b;
    public final Function1 c;
    public final Function1 d;
    public final ExtendedStatsObserver e;
    public final TimeProvider f;
    public final Handler g;
    public final LinkedHashSet h;
    public final HashMap i;
    public Disposable j;
    public boolean k;
    public final StatListenerManager$statsReportRunnable$1 l;

    public interface ExtendedStatsObserver {
        void handleStatReports(StatsReport[] statsReportArr, StatsReport[] statsReportArr2, StatsObserver.MediaTrackMapping[] mediaTrackMappingArr, Map map, Topology topology);
    }

    public StatListenerManager(RTCLog logger, WebRTCToInternalStatsMapper statsMapper, Function1 getDeprecatedStats, Function1 getStats, ExtendedStatsObserver extendedStatsObserver, TimeProvider timeProvider) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(statsMapper, "statsMapper");
        Intrinsics.checkNotNullParameter(getDeprecatedStats, "getDeprecatedStats");
        Intrinsics.checkNotNullParameter(getStats, "getStats");
        Intrinsics.checkNotNullParameter(extendedStatsObserver, "extendedStatsObserver");
        Intrinsics.checkNotNullParameter(timeProvider, "timeProvider");
        this.a = logger;
        this.b = statsMapper;
        this.c = getDeprecatedStats;
        this.d = getStats;
        this.e = extendedStatsObserver;
        this.f = timeProvider;
        this.g = new Handler(Looper.getMainLooper());
        this.h = new LinkedHashSet();
        this.i = new HashMap();
        this.l = new StatListenerManager$statsReportRunnable$1(this);
    }

    public static final void a(StatListenerManager this$0, RTCStatsObserver observer) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(observer, "$observer");
        this$0.registerRTCStatsObserver(observer);
    }

    public static final void access$notifyStatisticsListeners(StatListenerManager statListenerManager, RTCStat rTCStat) {
        long msSinceBoot = statListenerManager.f.getMsSinceBoot();
        for (Map.Entry entry : statListenerManager.i.entrySet()) {
            StatisticsListener statisticsListener = (StatisticsListener) entry.getKey();
            j3 j3Var = (j3) entry.getValue();
            if ((j3Var.b.toMillis(j3Var.a) + j3Var.c) - 10 < msSinceBoot) {
                j3Var.c = msSinceBoot;
                statisticsListener.onStatistics(rTCStat);
            }
        }
    }

    public static final void b(StatListenerManager this$0, RTCStatsObserver observer) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(observer, "$observer");
        this$0.h.remove(observer);
    }

    public final void addStatisticsListener(StatisticsListener listener, long j, TimeUnit timeUnit) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(timeUnit, "timeUnit");
        this.i.put(listener, new j3(j, timeUnit));
    }

    public final void registerRTCStatsObserver(final RTCStatsObserver observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (!Intrinsics.areEqual(this.g.getLooper().getThread(), Thread.currentThread())) {
            this.g.post(new Runnable() { // from class: ru.ok.android.webrtc.stat.listener.StatListenerManager$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    StatListenerManager.a(this.f$0, observer);
                }
            });
        } else {
            if (this.k) {
                return;
            }
            this.h.add(observer);
        }
    }

    public final void release() {
        this.k = true;
        this.g.removeCallbacks(this.l);
        this.h.clear();
        Disposable disposable = this.j;
        if (disposable != null) {
            disposable.dispose();
        }
        this.j = null;
    }

    public final void removeRTCStatsObserver(final RTCStatsObserver observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (Intrinsics.areEqual(this.g.getLooper().getThread(), Thread.currentThread())) {
            this.h.remove(observer);
        } else {
            this.g.post(new Runnable() { // from class: ru.ok.android.webrtc.stat.listener.StatListenerManager$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    StatListenerManager.b(this.f$0, observer);
                }
            });
        }
    }

    public final void removeStatisticsListener(StatisticsListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.i.remove(listener);
    }

    public final void start() {
        this.g.removeCallbacks(this.l);
        this.g.postDelayed(this.l, 1000L);
        Disposable disposable = this.j;
        if (disposable != null) {
            disposable.dispose();
        }
        this.j = null;
        Observable observableObserveOn = Observable.interval(1L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).flatMapSingle(new k3(this)).observeOn(Schedulers.computation());
        final WebRTCToInternalStatsMapper webRTCToInternalStatsMapper = this.b;
        this.j = observableObserveOn.map(new Function() { // from class: okcalls.l3
            @Override // io.reactivex.rxjava3.functions.Function
            public final Object apply(Object obj) {
                StatsCallback.Stats p0 = (StatsCallback.Stats) obj;
                Intrinsics.checkNotNullParameter(p0, "p0");
                return webRTCToInternalStatsMapper.transform(p0);
            }
        }).observeOn(AndroidSchedulers.mainThread()).forEach(new Consumer() { // from class: okcalls.m3
            @Override // io.reactivex.rxjava3.functions.Consumer
            public final void accept(Object obj) {
                RTCStat p0 = (RTCStat) obj;
                Intrinsics.checkNotNullParameter(p0, "p0");
                StatListenerManager.access$notifyStatisticsListeners(this.a, p0);
            }
        });
    }

    public final Single a() {
        Single singleSubscribeOn = Single.create(new SingleOnSubscribe() { // from class: ru.ok.android.webrtc.stat.listener.StatListenerManager$$ExternalSyntheticLambda1
            @Override // io.reactivex.rxjava3.core.SingleOnSubscribe
            public final void subscribe(SingleEmitter singleEmitter) {
                StatListenerManager.a(this.f$0, singleEmitter);
            }
        }).subscribeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(singleSubscribeOn, "subscribeOn(...)");
        return singleSubscribeOn;
    }

    public static final void a(StatListenerManager this$0, final SingleEmitter emitter) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        this$0.d.invoke(new StatsCallback() { // from class: ru.ok.android.webrtc.stat.listener.StatListenerManager$statsCallbackSingle$1$1
            @Override // ru.ok.android.webrtc.topology.StatsCallback
            public void onStatsReady(StatsCallback.Stats stats) {
                Intrinsics.checkNotNullParameter(stats, "stats");
                if (emitter.isDisposed()) {
                    return;
                }
                emitter.onSuccess(stats);
            }
        });
    }
}
