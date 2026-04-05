package ru.dahl.messenger.data.rest;

import kotlin.coroutines.Continuation;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;
import ru.dahl.messenger.data.entity.AuthRequest;
import ru.dahl.messenger.data.entity.AuthToken;
import ru.dahl.messenger.data.entity.TokenRequest;
import ru.dahl.messenger.data.entity.TokenResponse;

/* JADX INFO: compiled from: AuthService.kt */
/* JADX INFO: loaded from: classes5.dex */
public interface AuthService {
    @POST("auth")
    Call<AuthToken> auth(@Body AuthRequest authRequest);

    @POST("auth/token")
    Object getToken(@Body TokenRequest tokenRequest, Continuation<? super TokenResponse> continuation);
}
