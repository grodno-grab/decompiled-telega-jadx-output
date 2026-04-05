package ru.ok.android.externcalls.sdk.log;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.sdk.log.LogItem;
import ru.ok.android.onelog.OneLogItem;
import ru.ok.android.webrtc.RTCLog;

/* JADX INFO: compiled from: ItemToLogConverter.kt */
/* JADX INFO: loaded from: classes5.dex */
final class OneLogItemLogger implements ItemToLogConverter {
    public static final Companion Companion = new Companion(null);
    private final RTCLog log;

    public OneLogItemLogger(RTCLog log) {
        Intrinsics.checkNotNullParameter(log, "log");
        this.log = log;
    }

    @Override // ru.ok.android.externcalls.sdk.log.ItemToLogConverter
    public void log(LogItem item) {
        OneLogItem oneLogItem$calls_sdk_release;
        Intrinsics.checkNotNullParameter(item, "item");
        try {
            LogItem.Builder builder = item instanceof LogItem.Builder ? (LogItem.Builder) item : null;
            if (builder == null || (oneLogItem$calls_sdk_release = builder.toOneLogItem$calls_sdk_release()) == null) {
                return;
            }
            oneLogItem$calls_sdk_release.log();
        } catch (Throwable th) {
            this.log.reportException("OneLogItemLogger", "Can't log", th);
        }
    }

    /* JADX INFO: compiled from: ItemToLogConverter.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
