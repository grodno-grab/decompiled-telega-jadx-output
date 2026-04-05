package ru.dahl.messenger.calls;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.Query;
import ru.dahl.messenger.calls.entity.CallAcknowledgement;
import ru.dahl.messenger.calls.entity.CallData;
import ru.dahl.messenger.calls.entity.CallEndRequestBody;
import ru.dahl.messenger.calls.entity.CallRequestBody;
import ru.dahl.messenger.calls.entity.CallResponseBody;
import ru.dahl.messenger.calls.entity.CallToken;
import ru.dahl.messenger.calls.entity.JoinCallBody;
import ru.dahl.messenger.calls.enums.CallType;
import ru.dahl.messenger.data.rest.ApiResult;
import ru.dahl.messenger.utils.TelegaPushHandler;
import ru.dahl.messenger.utils.Tracker;

/* JADX INFO: compiled from: RestService.kt */
/* JADX INFO: loaded from: classes5.dex */
public interface RestService {
    @POST("api/calls/ack")
    Object acknowledgeCall(@Body CallAcknowledgement callAcknowledgement, Continuation<? super Unit> continuation);

    @POST("api/calls/create")
    Object createCall(@Body CallRequestBody callRequestBody, @Query(Tracker.InviteAnalyticsConstants.PARAM_TYPE) CallType callType, @Query("create_new") Boolean bool, Continuation<? super ApiResult<CallResponseBody>> continuation);

    @POST("api/calls/end")
    Object endCall(@Body CallEndRequestBody callEndRequestBody, Continuation<? super ApiResult<String>> continuation);

    @GET("api/calls/active")
    Object getCall(@Query(TelegaPushHandler.KEY_CALL_ID) String str, Continuation<? super ApiResult<CallData>> continuation);

    @POST("api/calls/anonym-token")
    Call<ApiResult<CallToken>> getToken();

    @POST("api/calls/join")
    Object joinCall(@Body JoinCallBody joinCallBody, Continuation<? super ApiResult<CallResponseBody>> continuation);

    @POST("api/calls/kill")
    Object kill(@Body CallEndRequestBody callEndRequestBody, Continuation<? super ApiResult<String>> continuation);

    /* JADX INFO: compiled from: RestService.kt */
    public static final class DefaultImpls {
        public static /* synthetic */ Object createCall$default(RestService restService, CallRequestBody callRequestBody, CallType callType, Boolean bool, Continuation continuation, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createCall");
            }
            if ((i & 4) != 0) {
                bool = null;
            }
            return restService.createCall(callRequestBody, callType, bool, continuation);
        }
    }
}
