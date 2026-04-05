package ru.dahl.messenger.proxy;

import java.util.List;
import retrofit2.Call;
import retrofit2.http.GET;

/* JADX INFO: compiled from: ProxyRestService.kt */
/* JADX INFO: loaded from: classes5.dex */
public interface ProxyRestService {
    @GET("auth/proxy")
    Call<ProxyList> getProxyList();

    @GET("api/turn-creds")
    Call<List<TURNCreds>> getTURNCreds();
}
