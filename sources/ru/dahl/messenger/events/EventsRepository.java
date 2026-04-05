package ru.dahl.messenger.events;

import io.github.aakira.napier.Napier;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ru.dahl.messenger.DahlInitializer;
import ru.dahl.messenger.data.entity.Event;
import ru.dahl.messenger.data.entity.EventsResponse;
import ru.dahl.messenger.data.repository.ParentControlRepository;
import ru.dahl.messenger.data.rest.ApiCallbackKt;
import ru.dahl.messenger.data.rest.ApiError;

/* JADX INFO: compiled from: EventsRepository.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class EventsRepository {
    public static final Companion Companion = new Companion(null);
    private static final ConcurrentHashMap<Long, EventsRepository> instances = new ConcurrentHashMap<>();
    private final EventsRestService eventsRestClient;
    private final long userId;

    /* JADX INFO: compiled from: EventsRepository.kt */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Event.Type.values().length];
            try {
                iArr[Event.Type.WHITELIST_UPDATED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final EventsRepository currentInstance() {
        return Companion.currentInstance();
    }

    public static final EventsRepository getInstance(long j) {
        return Companion.getInstance(j);
    }

    public EventsRepository(long j) {
        this.userId = j;
        this.eventsRestClient = EventsRestClient.INSTANCE.getEventsRestService(j);
    }

    /* JADX INFO: compiled from: EventsRepository.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final EventsRepository currentInstance() {
            return getInstance(DahlInitializer.INSTANCE.getBridge().getCurrentUserId());
        }

        public final EventsRepository getInstance(long j) {
            Object objPutIfAbsent;
            ConcurrentHashMap concurrentHashMap = EventsRepository.instances;
            Long lValueOf = Long.valueOf(j);
            Object eventsRepository = concurrentHashMap.get(lValueOf);
            if (eventsRepository == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(lValueOf, (eventsRepository = new EventsRepository(j)))) != null) {
                eventsRepository = objPutIfAbsent;
            }
            Intrinsics.checkNotNullExpressionValue(eventsRepository, "getOrPut(...)");
            return (EventsRepository) eventsRepository;
        }
    }

    public final void fetchEvents() {
        ApiCallbackKt.enqueueWith(this.eventsRestClient.fetchEvents(), new Function1() { // from class: ru.dahl.messenger.events.EventsRepository$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return EventsRepository.fetchEvents$lambda$1(this.f$0, (EventsResponse) obj);
            }
        }, new Function1() { // from class: ru.dahl.messenger.events.EventsRepository$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return EventsRepository.fetchEvents$lambda$2((ApiError) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit fetchEvents$lambda$1(EventsRepository eventsRepository, EventsResponse response) {
        Intrinsics.checkNotNullParameter(response, "response");
        Iterator<T> it = response.getEvents().iterator();
        while (it.hasNext()) {
            eventsRepository.handleEvent((Event) it.next());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit fetchEvents$lambda$2(ApiError it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Napier.e$default(Napier.INSTANCE, "Error getting events", new Throwable(it.getMessage()), null, 4, null);
        return Unit.INSTANCE;
    }

    private final void handleEvent(Event event) {
        Napier.d$default(Napier.INSTANCE, "Event: " + event, null, null, 6, null);
        Event.Type type = event.getType();
        if ((type == null ? -1 : WhenMappings.$EnumSwitchMapping$0[type.ordinal()]) == 1) {
            ParentControlRepository.Companion.getInstance(this.userId).updateList();
        }
    }
}
