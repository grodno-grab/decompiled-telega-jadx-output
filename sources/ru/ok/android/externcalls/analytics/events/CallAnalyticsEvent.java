package ru.ok.android.externcalls.analytics.events;

import java.util.Map;

/* JADX INFO: compiled from: CallAnalyticsEvent.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class CallAnalyticsEvent {
    private final String collector;

    public abstract String getApiMethodName();

    public abstract Map getItems();

    public String getCollector() {
        return this.collector;
    }
}
