package ru.dahl.messenger.proxy;

import java.util.Map;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;

/* JADX INFO: compiled from: ProxyStatsRestService.kt */
/* JADX INFO: loaded from: classes5.dex */
public interface ProxyStatsRestService {
    @POST("proxy/ping")
    Call<ResponseBody> sendProxyPingInfo(@Body Map<String, Long> map);

    @POST("proxy/status")
    Call<ResponseBody> sendProxyStatus(@Body Map<String, String> map);
}
