package ru.ok.android.externcalls.analytics;

import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.analytics.config.CallAnalyticsConfig;
import ru.ok.android.externcalls.analytics.events.CallAnalyticsEvent;
import ru.ok.android.externcalls.analytics.internal.config.CallAnalyticsConfigStorage;
import ru.ok.android.externcalls.analytics.internal.event.EventChannel;
import ru.ok.android.externcalls.analytics.internal.event.EventQueueCollector;

/* JADX INFO: compiled from: CallAnalyticsSender.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class CallAnalyticsSender {
    public static final CallAnalyticsSender INSTANCE = new CallAnalyticsSender();
    private static volatile Listener listener;

    /* JADX INFO: compiled from: CallAnalyticsSender.kt */
    public interface Listener {
        void onNewEvent(CallAnalyticsEvent callAnalyticsEvent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean setIdle$lambda$0(boolean z) {
        return z;
    }

    private CallAnalyticsSender() {
    }

    public final synchronized void initialize(CallAnalyticsConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        CallAnalyticsConfigStorage callAnalyticsConfigStorage = CallAnalyticsConfigStorage.INSTANCE;
        if (callAnalyticsConfigStorage.getConfig() == null) {
            callAnalyticsConfigStorage.setConfig(config);
        }
    }

    public final void send(CallAnalyticsEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        try {
            Listener listener2 = listener;
            if (listener2 != null) {
                listener2.onNewEvent(event);
            }
        } catch (Throwable th) {
            CallAnalyticsConfigStorage.INSTANCE.getLogger().e("CallAnalyticsSender", "Error while notifying external listener", th);
        }
        CallAnalyticsConfigStorage callAnalyticsConfigStorage = CallAnalyticsConfigStorage.INSTANCE;
        if (callAnalyticsConfigStorage.getConfig() == null) {
            callAnalyticsConfigStorage.getLogger().e("CallAnalyticsSender", "CallAnalyticsSender is not initialized, event=" + event + " is skipped");
            return;
        }
        EventQueueCollector.getInstance(new EventChannel(event.getApiMethodName(), null, null, null, false, 30, null)).addEvent(event);
    }

    public final void setIdle(final boolean z) {
        CallAnalyticsConfigStorage.INSTANCE.getLogger().d("CallAnalyticsSender", "CallAnalyticsSender setIdle(isIdle=" + z + ")");
        EventQueueCollector.setIdleStateProvider(new EventQueueCollector.IdleStateProvider() { // from class: ru.ok.android.externcalls.analytics.CallAnalyticsSender$$ExternalSyntheticLambda0
            @Override // ru.ok.android.externcalls.analytics.internal.event.EventQueueCollector.IdleStateProvider
            public final boolean isIdle() {
                return CallAnalyticsSender.setIdle$lambda$0(z);
            }
        });
    }
}
