package ru.ok.android.externcalls.analytics.events;

import java.util.Collection;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.externcalls.analytics.events.EventItemValue;

/* JADX INFO: compiled from: EventItemValue.kt */
/* JADX INFO: loaded from: classes5.dex */
public abstract class EventItemValueKt {
    public static final EventItemValue toEventItemValue(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return EventItemValue.StringValue.m18373boximpl(EventItemValue.StringValue.m18374constructorimpl(str));
    }

    public static final EventItemValue toEventItemValue(int i) {
        return EventItemValue.IntValue.m18355boximpl(EventItemValue.IntValue.m18356constructorimpl(i));
    }

    public static final EventItemValue toEventItemValue(long j) {
        return EventItemValue.LongValue.m18361boximpl(EventItemValue.LongValue.m18362constructorimpl(j));
    }

    public static final EventItemValue toEventItemValue(Collection collection) {
        Intrinsics.checkNotNullParameter(collection, "<this>");
        return EventItemValue.ArrStringValue.m18343boximpl(EventItemValue.ArrStringValue.m18344constructorimpl(collection));
    }

    public static final EventItemValue toEventItemValue(Map map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        return EventItemValue.MapStringStringValue.m18367boximpl(EventItemValue.MapStringStringValue.m18368constructorimpl(map));
    }
}
