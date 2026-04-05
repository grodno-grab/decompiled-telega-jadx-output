package ru.dahl.messenger.data.rest;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;
import ru.dahl.messenger.data.entity.BlacklistRequestObject;
import ru.dahl.messenger.data.entity.BlacklistResponseObject;

/* JADX INFO: compiled from: ModerationService.kt */
/* JADX INFO: loaded from: classes5.dex */
public interface ModerationService {
    @POST("api/blacklist/filter")
    Call<BlacklistResponseObject> isBlacklisted(@Body BlacklistRequestObject blacklistRequestObject);
}
