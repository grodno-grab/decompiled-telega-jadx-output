package ru.ok.android.externcalls.sdk.rate.internal;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.sdk.net.internal.monitor.NetworkStat;
import ru.ok.android.externcalls.sdk.rate.RateHint;
import ru.ok.android.externcalls.sdk.rate.loss.LossHintConfig;
import ru.ok.android.webrtc.RTCLog;

/* JADX INFO: compiled from: LossHintTrigger.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class LossHintTrigger {
    private static final Companion Companion = new Companion(null);
    private final LossReporter audioReporter;
    private final RateHintCollection collection;
    private final LossHintConfig config;
    private final RTCLog log;
    private final LossReporter videoReporter;

    public LossHintTrigger(RTCLog log, LossHintConfig config, RateHintCollection collection) {
        Intrinsics.checkNotNullParameter(log, "log");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(collection, "collection");
        this.log = log;
        this.config = config;
        this.collection = collection;
        Long audioLoss = config.getAudioLoss();
        this.audioReporter = audioLoss != null ? new LossReporter(this, audioLoss.longValue(), config.getAudioLossCount(), "audioloss") : null;
        Long videoLoss = config.getVideoLoss();
        this.videoReporter = videoLoss != null ? new LossReporter(this, videoLoss.longValue(), config.getVideoLossCount(), "videoloss") : null;
    }

    public void onNetworkStat(NetworkStat stat) {
        Float videoLoss;
        Float audioLoss;
        Intrinsics.checkNotNullParameter(stat, "stat");
        LossReporter lossReporter = this.audioReporter;
        if (lossReporter != null && !lossReporter.getWasReported() && (audioLoss = stat.getAudioLoss()) != null) {
            this.audioReporter.onNewLoss(audioLoss.floatValue());
        }
        LossReporter lossReporter2 = this.videoReporter;
        if (lossReporter2 == null || lossReporter2.getWasReported() || (videoLoss = stat.getVideoLoss()) == null) {
            return;
        }
        this.videoReporter.onNewLoss(videoLoss.floatValue());
    }

    /* JADX INFO: compiled from: LossHintTrigger.kt */
    private final class LossReporter {
        private final String hintKey;
        private final int lossCount;
        private int lossDetectionCount;
        private final long maxLoss;
        final /* synthetic */ LossHintTrigger this$0;
        private boolean wasReported;

        public LossReporter(LossHintTrigger lossHintTrigger, long j, int i, String hintKey) {
            Intrinsics.checkNotNullParameter(hintKey, "hintKey");
            this.this$0 = lossHintTrigger;
            this.maxLoss = j;
            this.lossCount = i;
            this.hintKey = hintKey;
        }

        public final boolean getWasReported() {
            return this.wasReported;
        }

        public final void onNewLoss(float f) {
            float f2 = this.maxLoss / 100;
            this.this$0.log.log("RateManager", "measured " + this.hintKey + ": " + f);
            if (f >= f2) {
                this.lossDetectionCount++;
            } else {
                this.lossDetectionCount = 0;
            }
            if (this.lossDetectionCount >= this.lossCount) {
                this.this$0.collection.addRateHint(new RateHint(this.hintKey + "_" + this.maxLoss));
                this.wasReported = true;
            }
        }
    }

    /* JADX INFO: compiled from: LossHintTrigger.kt */
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
