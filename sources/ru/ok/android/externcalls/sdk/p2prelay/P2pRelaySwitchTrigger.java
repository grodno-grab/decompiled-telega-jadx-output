package ru.ok.android.externcalls.sdk.p2prelay;

import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers;
import io.reactivex.rxjava3.disposables.Disposable;
import io.reactivex.rxjava3.functions.Consumer;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.sdk.net.internal.monitor.NetworkStat;
import ru.ok.android.externcalls.sdk.net.internal.monitor.StatMonitor;
import ru.ok.android.externcalls.sdk.stat.ConversationStats;
import ru.ok.android.externcalls.sdk.stat.p2prelay.P2PRelayRequestReason;
import ru.ok.android.webrtc.RTCLog;

/* JADX INFO: compiled from: P2pRelaySwitchTrigger.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class P2pRelaySwitchTrigger {
    public static final Companion Companion = new Companion(null);
    private final ConversationStats conversationStats;
    private final Disposable getConfigDisposable;
    private boolean isActive;
    private final RTCLog logger;
    private final Function0 onSwitchTrigger;
    private int rttViolationCount;
    private final StatMonitor statMonitor;
    private Disposable statObserveDisposable;

    public P2pRelaySwitchTrigger(StatMonitor statMonitor, RTCLog logger, Function0 onSwitchTrigger, ConversationStats conversationStats, P2PRelaySwitchConfigProvider p2PRelaySwitchConfigProvider) {
        Intrinsics.checkNotNullParameter(statMonitor, "statMonitor");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(onSwitchTrigger, "onSwitchTrigger");
        Intrinsics.checkNotNullParameter(conversationStats, "conversationStats");
        Intrinsics.checkNotNullParameter(p2PRelaySwitchConfigProvider, "p2PRelaySwitchConfigProvider");
        this.statMonitor = statMonitor;
        this.logger = logger;
        this.onSwitchTrigger = onSwitchTrigger;
        this.conversationStats = conversationStats;
        this.isActive = true;
        Disposable disposableSubscribe = p2PRelaySwitchConfigProvider.getConfig().observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: ru.ok.android.externcalls.sdk.p2prelay.P2pRelaySwitchTrigger$getConfigDisposable$1
            @Override // io.reactivex.rxjava3.functions.Consumer
            public final void accept(P2PRelaySwitchConfig p0) {
                Intrinsics.checkNotNullParameter(p0, "p0");
                this.$tmp0.maybeStartObserveStat(p0);
            }
        }, new Consumer() { // from class: ru.ok.android.externcalls.sdk.p2prelay.P2pRelaySwitchTrigger$getConfigDisposable$2
            @Override // io.reactivex.rxjava3.functions.Consumer
            public final void accept(Throwable it) {
                Intrinsics.checkNotNullParameter(it, "it");
                this.this$0.logger.reportException("P2pRelaySwitchTrigger", "Error getting p2p relay switch config", it);
            }
        });
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        this.getConfigDisposable = disposableSubscribe;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void maybeStartObserveStat(final P2PRelaySwitchConfig p2PRelaySwitchConfig) {
        this.logger.log("P2pRelaySwitchTrigger", "got remote p2p relay config " + p2PRelaySwitchConfig);
        if (p2PRelaySwitchConfig.getRttMs() == null) {
            release();
            return;
        }
        Disposable disposable = this.statObserveDisposable;
        if (disposable != null) {
            disposable.dispose();
        }
        this.statObserveDisposable = this.statMonitor.observeStat().observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: ru.ok.android.externcalls.sdk.p2prelay.P2pRelaySwitchTrigger.maybeStartObserveStat.1
            @Override // io.reactivex.rxjava3.functions.Consumer
            public final void accept(NetworkStat it) {
                Intrinsics.checkNotNullParameter(it, "it");
                P2pRelaySwitchTrigger.this.handleStats(it, p2PRelaySwitchConfig);
            }
        }, new Consumer() { // from class: ru.ok.android.externcalls.sdk.p2prelay.P2pRelaySwitchTrigger.maybeStartObserveStat.2
            @Override // io.reactivex.rxjava3.functions.Consumer
            public final void accept(Throwable it) {
                Intrinsics.checkNotNullParameter(it, "it");
                P2pRelaySwitchTrigger.this.logger.logException("P2pRelaySwitchTrigger", "Error during stat observing", it);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleStats(NetworkStat networkStat, P2PRelaySwitchConfig p2PRelaySwitchConfig) {
        Long rttMs = p2PRelaySwitchConfig.getRttMs();
        if (rttMs != null) {
            long jLongValue = rttMs.longValue();
            Integer rttMs2 = networkStat.getRttMs();
            if (rttMs2 != null) {
                int iIntValue = rttMs2.intValue();
                if (iIntValue >= jLongValue) {
                    this.rttViolationCount++;
                } else {
                    this.rttViolationCount = 0;
                }
                if (this.rttViolationCount >= p2PRelaySwitchConfig.getRttViolationCount()) {
                    this.logger.log("P2pRelaySwitchTrigger", "p2p relay switch triggered. actual rtt " + iIntValue + ", threshold " + jLongValue + ", violations " + this.rttViolationCount);
                    this.onSwitchTrigger.invoke();
                    this.conversationStats.p2pRelayRequestedStat.onP2PRelayRequested(new P2PRelayRequestReason("rtt", jLongValue, p2PRelaySwitchConfig.getRttViolationCount()));
                    release();
                }
            }
        }
    }

    public final void release() {
        if (this.isActive) {
            this.isActive = false;
            this.logger.log("P2pRelaySwitchTrigger", "Releasing");
            this.getConfigDisposable.dispose();
            Disposable disposable = this.statObserveDisposable;
            if (disposable != null) {
                disposable.dispose();
            }
        }
    }

    /* JADX INFO: compiled from: P2pRelaySwitchTrigger.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
