package ru.ok.android.externcalls.sdk.log;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.analytics.internal.event.EventChannel;
import ru.ok.android.externcalls.analytics.internal.event.EventQueueCollector;
import ru.ok.android.externcalls.sdk.log.LogItem;
import ru.ok.android.externcalls.sdk.log.stat.item.ProductAnalyticsEvent;
import ru.ok.android.webrtc.RTCLog;

/* JADX INFO: compiled from: ItemToLogConverter.kt */
/* JADX INFO: loaded from: classes5.dex */
final class ProductStatItemLogger implements ItemToLogConverter {
    public static final Companion Companion = new Companion(null);
    private final String application;
    private final boolean isObsoleteStatisticsEnabled;
    private final RTCLog log;
    private final String platform;

    public ProductStatItemLogger(Context context, boolean z, RTCLog log) throws PackageManager.NameNotFoundException {
        String strCalcApplicationName;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(log, "log");
        this.isObsoleteStatisticsEnabled = z;
        this.log = log;
        if (!z) {
            strCalcApplicationName = "";
        } else {
            strCalcApplicationName = Companion.calcApplicationName(context);
        }
        this.application = strCalcApplicationName;
        this.platform = z ? Companion.calcApplicationPlatform(context) : "";
    }

    @Override // ru.ok.android.externcalls.sdk.log.ItemToLogConverter
    public void log(LogItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (this.isObsoleteStatisticsEnabled) {
            try {
                LogItem.Builder builder = item instanceof LogItem.Builder ? (LogItem.Builder) item : null;
                if (builder == null) {
                    return;
                }
                ProductAnalyticsEvent productAnalyticsEvent = new ProductAnalyticsEvent(builder.toProductStatItem$calls_sdk_release());
                EventQueueCollector.getInstance(new EventChannel(productAnalyticsEvent.getApiMethodName(), productAnalyticsEvent.getCollector(), this.application, this.platform, true)).addEvent(productAnalyticsEvent);
            } catch (Throwable th) {
                this.log.reportException("ProductStatItemLogger", "Can't log", th);
            }
        }
    }

    /* JADX INFO: compiled from: ItemToLogConverter.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String calcApplicationName(Context context) throws PackageManager.NameNotFoundException {
            String packageName = context.getPackageName();
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
            return packageName + StringUtils.PROCESS_POSTFIX_DELIMITER + packageInfo.versionName + StringUtils.PROCESS_POSTFIX_DELIMITER + packageInfo.versionCode;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String calcApplicationPlatform(Context context) {
            return "android:" + (context.getResources().getConfiguration().smallestScreenWidthDp < 600 ? "phone" : "tablet") + StringUtils.PROCESS_POSTFIX_DELIMITER + Build.VERSION.RELEASE;
        }
    }
}
