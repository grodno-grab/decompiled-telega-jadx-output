package ru.dahl.messenger.promo;

import java.util.List;
import kotlin.Unit;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Path;
import retrofit2.http.Query;
import ru.dahl.messenger.data.entity.PromoResponse;
import ru.dahl.messenger.utils.Tracker;

/* JADX INFO: compiled from: PromoService.kt */
/* JADX INFO: loaded from: classes5.dex */
public interface PromoService {
    @POST("api/account/promo/{promo_id}/disable")
    Call<Unit> dismiss(@Path("promo_id") String str);

    @GET("api/account/promo")
    Call<List<PromoResponse>> getAds(@Query(Tracker.InviteAnalyticsConstants.PARAM_TYPE) String str);

    @POST("api/account/promo/{promo_id}/click")
    Call<Unit> registerClick(@Path("promo_id") String str, @Query(Tracker.InviteAnalyticsConstants.PARAM_TYPE) String str2);
}
