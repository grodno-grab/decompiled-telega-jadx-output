package ru.dahl.messenger.dc;

import kotlin.coroutines.Continuation;
import retrofit2.http.GET;

/* JADX INFO: compiled from: DCRestService.kt */
/* JADX INFO: loaded from: classes5.dex */
public interface DCRestService {
    @GET("dc-proxy")
    Object getDcConfig(Continuation<? super DcConfig> continuation);
}
