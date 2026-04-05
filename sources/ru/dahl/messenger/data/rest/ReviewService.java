package ru.dahl.messenger.data.rest;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;
import ru.dahl.messenger.data.entity.ReviewObject;

/* JADX INFO: compiled from: ReviewService.kt */
/* JADX INFO: loaded from: classes5.dex */
public interface ReviewService {
    @POST("api/review")
    Call<ResponseBody> sendReview(@Body ReviewObject reviewObject);
}
