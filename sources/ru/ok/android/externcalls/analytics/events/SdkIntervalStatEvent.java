package ru.ok.android.externcalls.analytics.events;

import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SdkIntervalStatEvent.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class SdkIntervalStatEvent extends CallAnalyticsEvent {
    private final String apiMethodName;
    private final Map items;

    @Override // ru.ok.android.externcalls.analytics.events.CallAnalyticsEvent
    public Map getItems() {
        return this.items;
    }

    public SdkIntervalStatEvent(Map items) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.items = items;
        this.apiMethodName = "vchat.clientStats";
    }

    /* JADX INFO: compiled from: SdkIntervalStatEvent.kt */
    public static final class Builder {
        private final EventItemsMap map = new EventItemsMap();

        public final Builder addAll(Map items) {
            Intrinsics.checkNotNullParameter(items, "items");
            this.map.addAll(items);
            return this;
        }

        public final Builder addAll(EventItemsMap map) {
            Intrinsics.checkNotNullParameter(map, "map");
            addAll(map.getItems());
            return this;
        }

        public final SdkIntervalStatEvent build() {
            return new SdkIntervalStatEvent(MapsKt.toMap(this.map.getItems()));
        }
    }

    @Override // ru.ok.android.externcalls.analytics.events.CallAnalyticsEvent
    public String getApiMethodName() {
        return this.apiMethodName;
    }

    public String toString() {
        return "SdkIntervalStatEvent apiMethod=" + getApiMethodName() + " " + CollectionsKt.joinToString$default(getItems().entrySet(), ", ", null, null, 0, null, new Function1() { // from class: ru.ok.android.externcalls.analytics.events.SdkIntervalStatEvent.toString.1
            @Override // kotlin.jvm.functions.Function1
            public final CharSequence invoke(Map.Entry it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return it.getKey() + "=" + it.getValue();
            }
        }, 30, null);
    }
}
