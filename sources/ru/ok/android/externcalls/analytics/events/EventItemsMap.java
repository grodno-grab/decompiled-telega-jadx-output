package ru.ok.android.externcalls.analytics.events;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.analytics.events.EventItemValue;

/* JADX INFO: compiled from: EventItemsMap.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class EventItemsMap {
    private final Map items;

    public EventItemsMap() {
        this.items = new LinkedHashMap();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EventItemsMap(Map items) {
        this();
        Intrinsics.checkNotNullParameter(items, "items");
        addAll(items);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EventItemsMap(Pair item) {
        this();
        Intrinsics.checkNotNullParameter(item, "item");
        set((String) item.getFirst(), (EventItemValue) item.getSecond());
    }

    public final EventItemsMap set(String key, EventItemValue value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.items.put(key, value);
        return this;
    }

    public final EventItemsMap set(String key, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (str != null) {
            this.items.put(key, EventItemValue.StringValue.m18373boximpl(EventItemValue.StringValue.m18374constructorimpl(str)));
        }
        return this;
    }

    public final EventItemsMap set(String key, Integer num) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (num != null) {
            this.items.put(key, EventItemValue.IntValue.m18355boximpl(EventItemValue.IntValue.m18356constructorimpl(num.intValue())));
        }
        return this;
    }

    public final EventItemsMap set(String key, Long l) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (l != null) {
            this.items.put(key, EventItemValue.LongValue.m18361boximpl(EventItemValue.LongValue.m18362constructorimpl(l.longValue())));
        }
        return this;
    }

    public final EventItemsMap set(String key, Float f) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (f != null) {
            this.items.put(key, EventItemValue.FloatValue.m18349boximpl(EventItemValue.FloatValue.m18350constructorimpl(f.floatValue())));
        }
        return this;
    }

    public final EventItemsMap addAll(Map items) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.items.putAll(items);
        return this;
    }

    public final EventItemsMap addAll(EventItemsMap map) {
        Intrinsics.checkNotNullParameter(map, "map");
        addAll(map.getItems());
        return this;
    }

    public final Map getItems() {
        return this.items;
    }

    public String toString() {
        return "EventItemsMap(\"items\" = " + this.items + ")";
    }
}
