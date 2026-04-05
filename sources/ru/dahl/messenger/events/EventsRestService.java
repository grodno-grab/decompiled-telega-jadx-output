package ru.dahl.messenger.events;

import retrofit2.Call;
import retrofit2.http.GET;
import ru.dahl.messenger.data.entity.EventsResponse;

/* JADX INFO: compiled from: EventsRestService.kt */
/* JADX INFO: loaded from: classes5.dex */
public interface EventsRestService {
    @GET("api/account/events")
    Call<EventsResponse> fetchEvents();
}
