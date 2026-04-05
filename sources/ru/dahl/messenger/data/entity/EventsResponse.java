package ru.dahl.messenger.data.entity;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Event.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class EventsResponse {
    private final List<Event> events;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ EventsResponse copy$default(EventsResponse eventsResponse, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = eventsResponse.events;
        }
        return eventsResponse.copy(list);
    }

    public final List<Event> component1() {
        return this.events;
    }

    public final EventsResponse copy(List<Event> events) {
        Intrinsics.checkNotNullParameter(events, "events");
        return new EventsResponse(events);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof EventsResponse) && Intrinsics.areEqual(this.events, ((EventsResponse) obj).events);
    }

    public int hashCode() {
        return this.events.hashCode();
    }

    public String toString() {
        return "EventsResponse(events=" + this.events + ")";
    }

    public EventsResponse(List<Event> events) {
        Intrinsics.checkNotNullParameter(events, "events");
        this.events = events;
    }

    public final List<Event> getEvents() {
        return this.events;
    }
}
