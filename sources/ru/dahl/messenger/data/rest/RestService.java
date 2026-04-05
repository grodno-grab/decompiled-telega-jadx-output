package ru.dahl.messenger.data.rest;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import ru.dahl.messenger.data.entity.AuthUser;
import ru.dahl.messenger.data.entity.DahlUser;
import ru.dahl.messenger.data.entity.ParentalControlListObject;
import ru.dahl.messenger.data.entity.PushTokenData;
import ru.dahl.messenger.data.entity.ReferrerData;
import ru.dahl.messenger.data.entity.ServiceResponse;

/* JADX INFO: compiled from: RestService.kt */
/* JADX INFO: loaded from: classes5.dex */
public interface RestService {
    @GET("api/account/services/whitelist")
    Call<ServiceResponse> getParentalControlList();

    @POST("api/device/register")
    Call<ResponseBody> registerPushToken(@Body PushTokenData pushTokenData);

    @POST("api/referral/register")
    Call<ApiResult<ResponseBody>> registerReferrer(@Body ReferrerData referrerData);

    @POST("api/account/services/whitelist")
    Call<ApiResult<ParentalControlListObject>> requestPermission(@Body ParentalControlListObject parentalControlListObject);

    @POST("api/account")
    Call<ApiResult<DahlUser>> sendAccount(@Body AuthUser authUser);
}
