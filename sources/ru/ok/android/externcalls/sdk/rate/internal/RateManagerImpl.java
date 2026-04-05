package ru.ok.android.externcalls.sdk.rate.internal;

import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers;
import io.reactivex.rxjava3.disposables.Disposable;
import io.reactivex.rxjava3.functions.Consumer;
import java.util.ArrayList;
import java.util.List;
import kotlin.Function;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.sdk.net.internal.monitor.NetworkStat;
import ru.ok.android.externcalls.sdk.net.internal.monitor.StatMonitor;
import ru.ok.android.externcalls.sdk.rate.RateHint;
import ru.ok.android.externcalls.sdk.rate.RateManager;
import ru.ok.android.externcalls.sdk.rate.RateManagerConfig;
import ru.ok.android.externcalls.sdk.rate.RateManagerConfigProvider;
import ru.ok.android.webrtc.RTCLog;
import ru.ok.android.webrtc.Topology;

/* JADX INFO: compiled from: RateManagerImpl.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class RateManagerImpl implements RateManager {
    public static final Companion Companion = new Companion(null);
    private final List _rateHints;
    private final Function0 currentTopology;
    private CandidateTypeHintTrigger directCandidateTypeTrigger;
    private final Disposable initDisposable;
    private final RTCLog log;
    private LossHintTrigger lossTrigger;
    private Disposable observeDisposable;
    private final List rateHints;
    private RttRateHintTrigger rttTrigger;
    private CandidateTypeHintTrigger serverCandidateTypeTrigger;
    private final StatMonitor statMonitor;

    public RateManagerImpl(RTCLog log, RateManagerConfigProvider configProvider, Function0 currentTopology, StatMonitor statMonitor) {
        Intrinsics.checkNotNullParameter(log, "log");
        Intrinsics.checkNotNullParameter(configProvider, "configProvider");
        Intrinsics.checkNotNullParameter(currentTopology, "currentTopology");
        Intrinsics.checkNotNullParameter(statMonitor, "statMonitor");
        this.log = log;
        this.currentTopology = currentTopology;
        this.statMonitor = statMonitor;
        ArrayList arrayList = new ArrayList();
        this._rateHints = arrayList;
        this.rateHints = arrayList;
        Disposable disposableSubscribe = configProvider.getConfig().observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: ru.ok.android.externcalls.sdk.rate.internal.RateManagerImpl.1
            @Override // io.reactivex.rxjava3.functions.Consumer
            public final void accept(RateManagerConfig config) {
                Intrinsics.checkNotNullParameter(config, "config");
                RateManagerImpl.this.onConfigReceived(config);
            }
        }, new Consumer() { // from class: ru.ok.android.externcalls.sdk.rate.internal.RateManagerImpl.2
            @Override // io.reactivex.rxjava3.functions.Consumer
            public final void accept(Throwable error) {
                Intrinsics.checkNotNullParameter(error, "error");
                RateManagerImpl.this.log.reportException("RateManager", "Can't get rate manager config", error);
            }
        });
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        this.initDisposable = disposableSubscribe;
    }

    @Override // ru.ok.android.externcalls.sdk.rate.RateManager
    public List getRateHints() {
        return this.rateHints;
    }

    /* JADX INFO: renamed from: ru.ok.android.externcalls.sdk.rate.internal.RateManagerImpl$onConfigReceived$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RateManagerImpl.kt */
    /* synthetic */ class C08761 implements RateHintCollection, FunctionAdapter {
        C08761() {
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof RateHintCollection) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function getFunctionDelegate() {
            return new FunctionReferenceImpl(1, RateManagerImpl.this, RateManagerImpl.class, "addRateHint", "addRateHint(Lru/ok/android/externcalls/sdk/rate/RateHint;)V", 0);
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // ru.ok.android.externcalls.sdk.rate.internal.RateHintCollection
        public final void addRateHint(RateHint p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            RateManagerImpl.this.addRateHint(p0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onConfigReceived(RateManagerConfig rateManagerConfig) {
        if (rateManagerConfig.getRttRateHintConfig().isNotEmpty()) {
            this.rttTrigger = new RttRateHintTrigger(this.log, rateManagerConfig.getRttRateHintConfig(), new C08761());
        }
        if (rateManagerConfig.getLossHintConfig().isNotEmpty()) {
            this.lossTrigger = new LossHintTrigger(this.log, rateManagerConfig.getLossHintConfig(), new C08772());
        }
        if (rateManagerConfig.getDirectCandidateTypeHintConfig().isNotEmpty()) {
            this.directCandidateTypeTrigger = new CandidateTypeHintTrigger(this.log, rateManagerConfig.getDirectCandidateTypeHintConfig(), new AnonymousClass3(), "");
        }
        if (rateManagerConfig.getServerCandidateTypeHintConfig().isNotEmpty()) {
            this.serverCandidateTypeTrigger = new CandidateTypeHintTrigger(this.log, rateManagerConfig.getServerCandidateTypeHintConfig(), new AnonymousClass4(), "s");
        }
        this.observeDisposable = observeStats();
    }

    /* JADX INFO: renamed from: ru.ok.android.externcalls.sdk.rate.internal.RateManagerImpl$onConfigReceived$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RateManagerImpl.kt */
    /* synthetic */ class C08772 implements RateHintCollection, FunctionAdapter {
        C08772() {
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof RateHintCollection) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function getFunctionDelegate() {
            return new FunctionReferenceImpl(1, RateManagerImpl.this, RateManagerImpl.class, "addRateHint", "addRateHint(Lru/ok/android/externcalls/sdk/rate/RateHint;)V", 0);
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // ru.ok.android.externcalls.sdk.rate.internal.RateHintCollection
        public final void addRateHint(RateHint p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            RateManagerImpl.this.addRateHint(p0);
        }
    }

    /* JADX INFO: renamed from: ru.ok.android.externcalls.sdk.rate.internal.RateManagerImpl$onConfigReceived$3, reason: invalid class name */
    /* JADX INFO: compiled from: RateManagerImpl.kt */
    /* synthetic */ class AnonymousClass3 implements RateHintCollection, FunctionAdapter {
        AnonymousClass3() {
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof RateHintCollection) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function getFunctionDelegate() {
            return new FunctionReferenceImpl(1, RateManagerImpl.this, RateManagerImpl.class, "addRateHint", "addRateHint(Lru/ok/android/externcalls/sdk/rate/RateHint;)V", 0);
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // ru.ok.android.externcalls.sdk.rate.internal.RateHintCollection
        public final void addRateHint(RateHint p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            RateManagerImpl.this.addRateHint(p0);
        }
    }

    /* JADX INFO: renamed from: ru.ok.android.externcalls.sdk.rate.internal.RateManagerImpl$onConfigReceived$4, reason: invalid class name */
    /* JADX INFO: compiled from: RateManagerImpl.kt */
    /* synthetic */ class AnonymousClass4 implements RateHintCollection, FunctionAdapter {
        AnonymousClass4() {
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof RateHintCollection) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function getFunctionDelegate() {
            return new FunctionReferenceImpl(1, RateManagerImpl.this, RateManagerImpl.class, "addRateHint", "addRateHint(Lru/ok/android/externcalls/sdk/rate/RateHint;)V", 0);
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // ru.ok.android.externcalls.sdk.rate.internal.RateHintCollection
        public final void addRateHint(RateHint p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            RateManagerImpl.this.addRateHint(p0);
        }
    }

    private final Disposable observeStats() {
        return this.statMonitor.observeStat().observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: ru.ok.android.externcalls.sdk.rate.internal.RateManagerImpl.observeStats.1

            /* JADX INFO: renamed from: ru.ok.android.externcalls.sdk.rate.internal.RateManagerImpl$observeStats$1$WhenMappings */
            /* JADX INFO: compiled from: RateManagerImpl.kt */
            public /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[Topology.values().length];
                    try {
                        iArr[Topology.DIRECT.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[Topology.SERVER.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[Topology.DUMMY.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            @Override // io.reactivex.rxjava3.functions.Consumer
            public final void accept(NetworkStat stat) {
                CandidateTypeHintTrigger candidateTypeHintTrigger;
                Intrinsics.checkNotNullParameter(stat, "stat");
                RttRateHintTrigger rttRateHintTrigger = RateManagerImpl.this.rttTrigger;
                if (rttRateHintTrigger != null) {
                    rttRateHintTrigger.onNetworkStat(stat);
                }
                LossHintTrigger lossHintTrigger = RateManagerImpl.this.lossTrigger;
                if (lossHintTrigger != null) {
                    lossHintTrigger.onNetworkStat(stat);
                }
                int i = WhenMappings.$EnumSwitchMapping$0[((Topology) RateManagerImpl.this.currentTopology.invoke()).ordinal()];
                if (i != 1) {
                    if (i == 2 && (candidateTypeHintTrigger = RateManagerImpl.this.serverCandidateTypeTrigger) != null) {
                        candidateTypeHintTrigger.onNetworkStat(stat);
                        return;
                    }
                    return;
                }
                CandidateTypeHintTrigger candidateTypeHintTrigger2 = RateManagerImpl.this.directCandidateTypeTrigger;
                if (candidateTypeHintTrigger2 != null) {
                    candidateTypeHintTrigger2.onNetworkStat(stat);
                }
            }
        }, new Consumer() { // from class: ru.ok.android.externcalls.sdk.rate.internal.RateManagerImpl.observeStats.2
            @Override // io.reactivex.rxjava3.functions.Consumer
            public final void accept(Throwable error) {
                Intrinsics.checkNotNullParameter(error, "error");
                RateManagerImpl.this.log.reportException("RateManager", "Can't get rate manager config", error);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void addRateHint(RateHint rateHint) {
        this._rateHints.add(rateHint);
        this.log.log("RateManager", "addRateHint " + rateHint);
    }

    public final void logHints() {
        this.log.log("RateManager", "rateHints = " + getRateHints() + ", shouldRateConversation=" + getShouldRateConversation());
    }

    public final void release() {
        this.initDisposable.dispose();
        Disposable disposable = this.observeDisposable;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    /* JADX INFO: compiled from: RateManagerImpl.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
