package ru.ok.android.externcalls.analytics.internal.event;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import ru.ok.android.api.json.JsonWriter;
import ru.ok.android.externcalls.analytics.events.CallAnalyticsEvent;
import ru.ok.android.externcalls.analytics.events.EventItemValue;

/* JADX INFO: compiled from: EventSerializer.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class EventSerializer {
    public static final EventSerializer INSTANCE = new EventSerializer();

    private EventSerializer() {
    }

    public final void serialize(JsonWriter writer, CallAnalyticsEvent event) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(event, "event");
        writer.beginObject();
        for (Map.Entry entry : event.getItems().entrySet()) {
            writer.name((String) entry.getKey());
            writeValue(writer, (EventItemValue) entry.getValue());
        }
        writer.endObject();
    }

    private final void writeValue(JsonWriter jsonWriter, EventItemValue eventItemValue) {
        if (eventItemValue instanceof EventItemValue.FloatValue) {
            jsonWriter.value(Float.valueOf(((EventItemValue.FloatValue) eventItemValue).m18354unboximpl()));
            return;
        }
        if (eventItemValue instanceof EventItemValue.IntValue) {
            jsonWriter.value(((EventItemValue.IntValue) eventItemValue).m18360unboximpl());
            return;
        }
        if (eventItemValue instanceof EventItemValue.LongValue) {
            jsonWriter.value(((EventItemValue.LongValue) eventItemValue).m18366unboximpl());
            return;
        }
        if (eventItemValue instanceof EventItemValue.StringValue) {
            jsonWriter.value(((EventItemValue.StringValue) eventItemValue).m18378unboximpl());
        } else if (eventItemValue instanceof EventItemValue.ArrStringValue) {
            m18382writeValueiurDigI(jsonWriter, ((EventItemValue.ArrStringValue) eventItemValue).m18348unboximpl());
        } else if (eventItemValue instanceof EventItemValue.MapStringStringValue) {
            m18381writeValue4i0utlQ(jsonWriter, ((EventItemValue.MapStringStringValue) eventItemValue).m18372unboximpl());
        }
    }

    /* JADX INFO: renamed from: writeValue-iurDigI, reason: not valid java name */
    private final void m18382writeValueiurDigI(JsonWriter jsonWriter, Collection collection) {
        try {
            jsonWriter.beginArray();
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                jsonWriter.value((String) it.next());
            }
        } finally {
            jsonWriter.endArray();
        }
    }

    /* JADX INFO: renamed from: writeValue-4i0utlQ, reason: not valid java name */
    private final void m18381writeValue4i0utlQ(JsonWriter jsonWriter, Map map) {
        try {
            jsonWriter.beginObject();
            for (Map.Entry entry : map.entrySet()) {
                jsonWriter.name((String) entry.getKey());
                jsonWriter.value((String) entry.getValue());
            }
        } finally {
            jsonWriter.endObject();
        }
    }
}
