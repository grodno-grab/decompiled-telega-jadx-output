package ru.dahl.messenger.waitlist;

import kotlin.coroutines.Continuation;
import okhttp3.ResponseBody;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;

/* JADX INFO: loaded from: classes5.dex */
public interface WaitlistRestService {
    @GET("waitlist/challenge")
    Object challenge(Continuation<? super Challenge> continuation);

    @GET("waitlist/status")
    Object getStatus(Continuation<? super Status> continuation);

    @POST("waitlist/register")
    Object registerPushToken(@Body Token token, Continuation<? super ResponseBody> continuation);
}
