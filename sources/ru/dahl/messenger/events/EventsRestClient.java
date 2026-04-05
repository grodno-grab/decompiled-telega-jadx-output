package ru.dahl.messenger.events;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.Retrofit;
import ru.dahl.messenger.data.rest.RestClient;
import ru.dahl.messenger.settings.DahlSettings;

/* JADX INFO: compiled from: EventsRestClient.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class EventsRestClient {
    private static final String EVENTS_BASE_PROD_URL = "https://events.telega.info/v1/";
    private static final String EVENTS_BASE_STAGE_URL = "https://events.stage.telega.info/v1/";
    private static final String EVENTS_BASE_URL;
    public static final EventsRestClient INSTANCE = new EventsRestClient();
    private static final ConcurrentHashMap<Long, EventsRestService> restServices;

    private EventsRestClient() {
    }

    static {
        String str;
        if (DahlSettings.INSTANCE.isTestBaseUrl()) {
            str = EVENTS_BASE_STAGE_URL;
        } else {
            str = EVENTS_BASE_PROD_URL;
        }
        EVENTS_BASE_URL = str;
        restServices = new ConcurrentHashMap<>();
    }

    public final EventsRestService getEventsRestService(long j) {
        ConcurrentHashMap<Long, EventsRestService> concurrentHashMap = restServices;
        Long lValueOf = Long.valueOf(j);
        EventsRestService eventsRestService = concurrentHashMap.get(lValueOf);
        if (eventsRestService == null) {
            Retrofit.Builder builderBaseUrl = new Retrofit.Builder().baseUrl(EVENTS_BASE_URL);
            RestClient restClient = RestClient.INSTANCE;
            EventsRestService eventsRestService2 = (EventsRestService) builderBaseUrl.client(restClient.getOkHttpClient(j)).addConverterFactory(restClient.getGsonConverterFactory()).build().create(EventsRestService.class);
            EventsRestService eventsRestServicePutIfAbsent = concurrentHashMap.putIfAbsent(lValueOf, eventsRestService2);
            eventsRestService = eventsRestServicePutIfAbsent == null ? eventsRestService2 : eventsRestServicePutIfAbsent;
        }
        Intrinsics.checkNotNullExpressionValue(eventsRestService, "getOrPut(...)");
        return eventsRestService;
    }
}
