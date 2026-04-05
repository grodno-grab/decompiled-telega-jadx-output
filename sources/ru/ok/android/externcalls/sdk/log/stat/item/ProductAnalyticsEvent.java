package ru.ok.android.externcalls.sdk.log.stat.item;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.dahl.messenger.utils.Tracker;
import ru.ok.android.externcalls.analytics.events.CallAnalyticsEvent;
import ru.ok.android.externcalls.analytics.events.EventItemValueKt;

/* JADX INFO: compiled from: ProductAnalyticsEvent.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class ProductAnalyticsEvent extends CallAnalyticsEvent {
    private static final Companion Companion = new Companion(null);
    private final String collector;
    private final ProductStatItem item;

    public ProductAnalyticsEvent(ProductStatItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        this.item = item;
        this.collector = item.getCollector();
    }

    @Override // ru.ok.android.externcalls.analytics.events.CallAnalyticsEvent
    public String getCollector() {
        return this.collector;
    }

    @Override // ru.ok.android.externcalls.analytics.events.CallAnalyticsEvent
    public Map getItems() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("timestamp", EventItemValueKt.toEventItemValue(this.item.getTimestamp()));
        linkedHashMap.put(Tracker.InviteAnalyticsConstants.PARAM_TYPE, EventItemValueKt.toEventItemValue(this.item.getType()));
        linkedHashMap.put("operation", EventItemValueKt.toEventItemValue(this.item.getOperation()));
        linkedHashMap.put("time", EventItemValueKt.toEventItemValue(this.item.getTime()));
        String uid = this.item.getUid();
        if (uid != null) {
        }
        String network = this.item.getNetwork();
        if (network != null) {
        }
        linkedHashMap.put("count", EventItemValueKt.toEventItemValue(this.item.getCount()));
        if (!this.item.getGroups().isEmpty()) {
            linkedHashMap.put("groups", EventItemValueKt.toEventItemValue(this.item.getGroups()));
        }
        if (!this.item.getData().isEmpty()) {
            linkedHashMap.put("data", EventItemValueKt.toEventItemValue(this.item.getData()));
        }
        if (!this.item.getCustom().isEmpty()) {
            linkedHashMap.put("custom", EventItemValueKt.toEventItemValue(this.item.getCustom()));
        }
        return linkedHashMap;
    }

    @Override // ru.ok.android.externcalls.analytics.events.CallAnalyticsEvent
    public String getApiMethodName() {
        return "log.externalLog";
    }

    public String toString() {
        return "ProductAnalyticsEvent apiMethod=" + getApiMethodName() + ", collector=" + getCollector() + " " + CollectionsKt.joinToString$default(getItems().entrySet(), ", ", null, null, 0, null, new Function1() { // from class: ru.ok.android.externcalls.sdk.log.stat.item.ProductAnalyticsEvent.toString.1
            @Override // kotlin.jvm.functions.Function1
            public final CharSequence invoke(Map.Entry it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return it.getKey() + "=" + it.getValue();
            }
        }, 30, null);
    }

    /* JADX INFO: compiled from: ProductAnalyticsEvent.kt */
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
