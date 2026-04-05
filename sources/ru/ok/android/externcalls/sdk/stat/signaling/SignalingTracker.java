package ru.ok.android.externcalls.sdk.stat.signaling;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.webrtc.utils.time.TimeProvider;

/* JADX INFO: compiled from: SignalingTracker.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class SignalingTracker {
    private final Object lock;
    private final Map requestInfos;
    private final ConcurrentHashMap requestTimestampMs;
    private final TimeProvider timeProvider;

    public SignalingTracker(TimeProvider timeProvider) {
        Intrinsics.checkNotNullParameter(timeProvider, "timeProvider");
        this.timeProvider = timeProvider;
        this.lock = new Object();
        this.requestTimestampMs = new ConcurrentHashMap();
        this.requestInfos = new LinkedHashMap();
    }

    public final void onRequest(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.requestTimestampMs.put(name, Long.valueOf(this.timeProvider.getMsSinceBoot()));
    }

    public final void onAnswer(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        Long l = (Long) this.requestTimestampMs.remove(name);
        if (l == null) {
            return;
        }
        long msSinceBoot = this.timeProvider.getMsSinceBoot() - l.longValue();
        synchronized (this.lock) {
            try {
                StatisticsInfo statisticsInfo = (StatisticsInfo) this.requestInfos.get(name);
                if (statisticsInfo != null) {
                    statisticsInfo.update(msSinceBoot);
                } else {
                    this.requestInfos.put(name, new StatisticsInfo(name, msSinceBoot));
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final Collection extractStatistics() {
        List list;
        synchronized (this.lock) {
            List list2 = CollectionsKt.toList(this.requestInfos.values());
            this.requestInfos.clear();
            this.requestTimestampMs.clear();
            list = list2;
        }
        return list;
    }

    /* JADX INFO: compiled from: SignalingTracker.kt */
    public static final class StatisticsInfo {
        private final OnlineQuantilesApproximator approximator50;
        private final OnlineQuantilesApproximator approximator95;
        private int count;
        private final String name;
        private double sum;

        public StatisticsInfo(String name, long j) {
            Intrinsics.checkNotNullParameter(name, "name");
            this.name = name;
            this.count = 1;
            this.sum = j;
            float f = j;
            this.approximator50 = new OnlineQuantilesApproximator(f, 0.5f, 0, 4, null);
            this.approximator95 = new OnlineQuantilesApproximator(f, 0.95f, 0, 4, null);
        }

        public final String getName() {
            return this.name;
        }

        public final int getCount() {
            return this.count;
        }

        public final long getMinValue() {
            return (long) this.approximator50.getMin();
        }

        public final long getMaxValue() {
            return (long) this.approximator50.getMax();
        }

        public final long getAverage() {
            return (long) (this.sum / ((double) this.count));
        }

        public final Long getMedian() {
            Float fValueOf = Float.valueOf(this.approximator50.get());
            float fFloatValue = fValueOf.floatValue();
            if (Float.isInfinite(fFloatValue) || Float.isNaN(fFloatValue)) {
                fValueOf = null;
            }
            if (fValueOf != null) {
                return Long.valueOf((long) fValueOf.floatValue());
            }
            return null;
        }

        public final Long getQuantile95() {
            Float fValueOf = Float.valueOf(this.approximator95.get());
            float fFloatValue = fValueOf.floatValue();
            if (Float.isInfinite(fFloatValue) || Float.isNaN(fFloatValue)) {
                fValueOf = null;
            }
            if (fValueOf != null) {
                return Long.valueOf((long) fValueOf.floatValue());
            }
            return null;
        }

        public final void update(long j) {
            this.count++;
            this.sum += j;
            float f = j;
            this.approximator50.submit(f);
            this.approximator95.submit(f);
        }
    }
}
