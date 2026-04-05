package ru.ok.android.externcalls.sdk.log;

import android.content.Context;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.sdk.log.LogItem;
import ru.ok.android.webrtc.RTCStatistics;
import ru.ok.android.webrtc.StatKeys;

/* JADX INFO: compiled from: ExtLogger.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class ExtLogger extends RTCStatistics {
    public static final Companion Companion = new Companion(null);
    private final ItemToLogConverter itemLogger;
    private final String place;
    private final TimeProviderAdapter timeProvider;

    /* JADX INFO: compiled from: ExtLogger.kt */
    public interface TimeProvider {
        long getCurrentTimeMillis();
    }

    public static final LogItem.Builder simpleBuilderAny(String str) {
        return Companion.simpleBuilderAny(str);
    }

    public ExtLogger(Context context, TimeProvider timeProvider, ItemToLogConverter itemLogger) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(timeProvider, "timeProvider");
        Intrinsics.checkNotNullParameter(itemLogger, "itemLogger");
        this.itemLogger = itemLogger;
        String packageName = context.getApplicationInfo().packageName;
        Intrinsics.checkNotNullExpressionValue(packageName, "packageName");
        this.place = packageName;
        this.timeProvider = new TimeProviderAdapter(timeProvider);
    }

    public void logSimple(StatKeys operation, String str, String str2) {
        Intrinsics.checkNotNullParameter(operation, "operation");
        log(Companion.simpleBuilder(operation).setCustom("vcid", str).setCustom("param", str2).setTime(this.timeProvider.utcTimeMs()).build());
    }

    public final void log(LogItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        this.itemLogger.log(item);
    }

    @Override // ru.ok.android.webrtc.RTCStatistics
    protected void log(String str, long j, String str2, String str3) {
        LogItem.Builder time = new LogItem.Builder().setCollector("ok.mobile.apps.video").setType(1).setOperation(str).setCount(1).setTime(j);
        if (str2 != null) {
            time.setCustom("param", str2);
        }
        if (Intrinsics.areEqual(StatKeys.callStart.value, str)) {
            time.setCustom("place", this.place);
        }
        if (str3 != null) {
            time.setCustom("stat_type", str3);
        }
        log(time.build());
    }

    @Override // ru.ok.android.webrtc.RTCStatistics
    protected long time() {
        return this.timeProvider.utcTimeMs();
    }

    @Override // ru.ok.android.webrtc.RTCStatistics
    public void log(String str, String str2, Map custom) {
        Intrinsics.checkNotNullParameter(custom, "custom");
        log(str, str2, custom, null, null);
    }

    public void log(String str, String str2, Map custom, String str3, Long l) {
        Intrinsics.checkNotNullParameter(custom, "custom");
        LogItem.Builder count = new LogItem.Builder().setCollector(str).setType(1).setOperation(str2).setCount(1);
        if (str3 != null) {
            count.setUid(str3);
        }
        if (l != null) {
            count.setTime(l.longValue());
        } else {
            count.setTime(this.timeProvider.utcTimeMs());
        }
        for (Map.Entry entry : custom.entrySet()) {
            count.setCustom((String) entry.getKey(), (String) entry.getValue());
        }
        log(count.build());
    }

    /* JADX INFO: compiled from: ExtLogger.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final LogItem.Builder simpleBuilder(StatKeys operation) {
            Intrinsics.checkNotNullParameter(operation, "operation");
            return new LogItem.Builder().setCollector("ok.mobile.apps.video").setType(1).setOperation(operation).setCount(1);
        }

        public final LogItem.Builder simpleBuilderAny(String operation) {
            Intrinsics.checkNotNullParameter(operation, "operation");
            return new LogItem.Builder().setCollector("ok.mobile.apps.video").setType(1).setOperation(operation).setCount(1);
        }
    }
}
