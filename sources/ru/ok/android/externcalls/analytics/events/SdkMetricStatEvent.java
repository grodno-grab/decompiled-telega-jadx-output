package ru.ok.android.externcalls.analytics.events;

import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.analytics.events.EventItemValue;

/* JADX INFO: compiled from: SdkMetricStatEvent.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class SdkMetricStatEvent extends CallAnalyticsEvent {
    public static final Companion Companion = new Companion(null);
    private final String apiMethodName;
    private final Map items;

    @Override // ru.ok.android.externcalls.analytics.events.CallAnalyticsEvent
    public Map getItems() {
        return this.items;
    }

    public SdkMetricStatEvent(Map items) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.items = items;
        this.apiMethodName = "vchat.clientStats";
    }

    /* JADX INFO: compiled from: SdkMetricStatEvent.kt */
    public static final class Builder {
        private final EventItemsMap map;

        public Builder(String metricName, EventItemValue eventItemValue) {
            Intrinsics.checkNotNullParameter(metricName, "metricName");
            EventItemsMap eventItemsMap = new EventItemsMap();
            this.map = eventItemsMap;
            eventItemsMap.set("name", metricName);
            if (eventItemValue != null) {
                if (eventItemValue instanceof EventItemValue.StringValue) {
                    eventItemsMap.set("string_value", eventItemValue);
                } else {
                    eventItemsMap.set("value", eventItemValue);
                }
            }
        }

        public final Builder set(String key, Long l) {
            Intrinsics.checkNotNullParameter(key, "key");
            this.map.set(key, l);
            return this;
        }

        public final Builder addAll(Map items) {
            Intrinsics.checkNotNullParameter(items, "items");
            this.map.addAll(items);
            return this;
        }

        public final SdkMetricStatEvent build() {
            return new SdkMetricStatEvent(MapsKt.toMap(this.map.getItems()));
        }
    }

    @Override // ru.ok.android.externcalls.analytics.events.CallAnalyticsEvent
    public String getApiMethodName() {
        return this.apiMethodName;
    }

    public String toString() {
        return "SdkMetricStatEvent apiMethod=" + getApiMethodName() + " " + CollectionsKt.joinToString$default(getItems().entrySet(), ", ", null, null, 0, null, new Function1() { // from class: ru.ok.android.externcalls.analytics.events.SdkMetricStatEvent.toString.1
            @Override // kotlin.jvm.functions.Function1
            public final CharSequence invoke(Map.Entry it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return it.getKey() + "=" + it.getValue();
            }
        }, 30, null);
    }

    /* JADX INFO: compiled from: SdkMetricStatEvent.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
