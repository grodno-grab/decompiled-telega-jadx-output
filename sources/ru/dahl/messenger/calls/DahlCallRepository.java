package ru.dahl.messenger.calls;

import io.github.aakira.napier.Napier;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;
import kotlinx.coroutines.SupervisorKt;
import org.telegram.messenger.MediaDataController;
import retrofit2.Response;
import retrofit2.Retrofit;
import ru.dahl.messenger.calls.entity.CallAcknowledgement;
import ru.dahl.messenger.calls.entity.CallData;
import ru.dahl.messenger.calls.entity.CallEndRequestBody;
import ru.dahl.messenger.calls.entity.CallParticipant;
import ru.dahl.messenger.calls.entity.CallToken;
import ru.dahl.messenger.calls.enums.CallAckReason;
import ru.dahl.messenger.data.rest.ApiResult;
import ru.dahl.messenger.data.rest.RestClient;
import ru.dahl.messenger.utils.ResultCompat;

/* JADX INFO: compiled from: DahlCallRepository.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class DahlCallRepository {
    private static final String ID_CREATE_CALL_LINK = "createCallLink";
    private static final String ID_CREATE_P2P_CALL = "createP2pCall";
    private static final String ID_JOIN_CALL = "joinCall";
    private AtomicReference<String> callToken;
    private final Map<String, Job> jobs;
    private final Lazy restClient$delegate = LazyKt.lazy(new Function0() { // from class: ru.dahl.messenger.calls.DahlCallRepository$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return DahlCallRepository.restClient_delegate$lambda$0(this.f$0);
        }
    });
    private final CoroutineScope scope;
    private final CompletableJob supervisorJob;
    private final long userId;
    public static final Companion Companion = new Companion(null);
    private static final ConcurrentHashMap<Long, DahlCallRepository> instances = new ConcurrentHashMap<>();

    public static final DahlCallRepository getInstance(long j) {
        return Companion.getInstance(j);
    }

    public DahlCallRepository(long j) {
        this.userId = j;
        CompletableJob completableJobSupervisorJob$default = SupervisorKt.SupervisorJob$default(null, 1, null);
        this.supervisorJob = completableJobSupervisorJob$default;
        this.scope = CoroutineScopeKt.CoroutineScope(completableJobSupervisorJob$default.plus(Dispatchers.getMain()));
        this.jobs = new LinkedHashMap();
        this.callToken = new AtomicReference<>();
    }

    /* JADX INFO: compiled from: DahlCallRepository.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final DahlCallRepository getInstance(long j) {
            Object objPutIfAbsent;
            ConcurrentHashMap concurrentHashMap = DahlCallRepository.instances;
            Long lValueOf = Long.valueOf(j);
            Object dahlCallRepository = concurrentHashMap.get(lValueOf);
            if (dahlCallRepository == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(lValueOf, (dahlCallRepository = new DahlCallRepository(j)))) != null) {
                dahlCallRepository = objPutIfAbsent;
            }
            Intrinsics.checkNotNullExpressionValue(dahlCallRepository, "getOrPut(...)");
            return (DahlCallRepository) dahlCallRepository;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final RestService getRestClient() {
        Object value = this.restClient$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (RestService) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RestService restClient_delegate$lambda$0(DahlCallRepository dahlCallRepository) {
        Retrofit.Builder builder = new Retrofit.Builder();
        RestClient restClient = RestClient.INSTANCE;
        return (RestService) builder.baseUrl(restClient.getBASE_URL()).client(restClient.getOkHttpClient(dahlCallRepository.userId)).addConverterFactory(restClient.getGsonConverterFactory()).build().create(RestService.class);
    }

    public final void cancelRequest(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        Job job = this.jobs.get(id);
        if (job != null && job.isActive()) {
            Job.DefaultImpls.cancel$default(job, null, 1, null);
        }
        this.jobs.remove(id);
    }

    public final String getToken() {
        CallToken callToken;
        String token;
        try {
            String andSet = this.callToken.getAndSet("");
            if (andSet != null && !StringsKt.isBlank(andSet)) {
                return andSet;
            }
            Response responseExecute = getRestClient().getToken().execute();
            if (responseExecute.isSuccessful()) {
                ApiResult apiResult = (ApiResult) responseExecute.body();
                if (apiResult != null && (callToken = (CallToken) apiResult.getData()) != null && (token = callToken.getToken()) != null) {
                    return token;
                }
                Napier.e$default(Napier.INSTANCE, "Get call token error!", new Throwable(apiResult != null ? apiResult.getMessage() : null), null, 4, null);
                return null;
            }
            Napier.e$default(Napier.INSTANCE, "Get call token error!", new Throwable(responseExecute.code() + " " + responseExecute.message()), null, 4, null);
            return null;
        } catch (Throwable th) {
            Napier.e$default(Napier.INSTANCE, "Get call token error!", th, null, 4, null);
            return null;
        }
    }

    public final void setToken(String str) {
        this.callToken.set(str);
    }

    public static /* synthetic */ String createP2PCall$default(DahlCallRepository dahlCallRepository, long j, String str, boolean z, boolean z2, Function1 function1, int i, Object obj) {
        if ((i & 8) != 0) {
            z2 = false;
        }
        return dahlCallRepository.createP2PCall(j, str, z, z2, function1);
    }

    /* JADX INFO: renamed from: ru.dahl.messenger.calls.DahlCallRepository$createP2PCall$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DahlCallRepository.kt */
    @DebugMetadata(c = "ru.dahl.messenger.calls.DahlCallRepository$createP2PCall$1", f = "DahlCallRepository.kt", l = {130}, m = "invokeSuspend")
    static final class C08051 extends SuspendLambda implements Function2 {
        final /* synthetic */ Function1 $callback;
        final /* synthetic */ String $conversationId;
        final /* synthetic */ boolean $isRetry;
        final /* synthetic */ long $userId;
        final /* synthetic */ boolean $videoCall;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08051(long j, String str, boolean z, Function1 function1, boolean z2, Continuation<? super C08051> continuation) {
            super(2, continuation);
            this.$userId = j;
            this.$conversationId = str;
            this.$videoCall = z;
            this.$callback = function1;
            this.$isRetry = z2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C08051 c08051 = DahlCallRepository.this.new C08051(this.$userId, this.$conversationId, this.$videoCall, this.$callback, this.$isRetry, continuation);
            c08051.L$0 = obj;
            return c08051;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C08051) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:41:0x00f5  */
        /* JADX WARN: Removed duplicated region for block: B:49:0x0119  */
        /* JADX WARN: Removed duplicated region for block: B:56:0x013a  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r18) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 397
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: ru.dahl.messenger.calls.DahlCallRepository.C08051.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$5$lambda$4(DahlCallRepository dahlCallRepository, long j, String str, boolean z, Function1 function1, ResultCompat resultCompat) {
            dahlCallRepository.createP2PCall(j, str, z, true, function1);
            return Unit.INSTANCE;
        }
    }

    public final String createP2PCall(long j, String conversationId, boolean z, boolean z2, Function1 callback) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.jobs.put(ID_CREATE_P2P_CALL, BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C08051(j, conversationId, z, callback, z2, null), 3, null));
        return ID_CREATE_P2P_CALL;
    }

    /* JADX INFO: renamed from: ru.dahl.messenger.calls.DahlCallRepository$createLink$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DahlCallRepository.kt */
    @DebugMetadata(c = "ru.dahl.messenger.calls.DahlCallRepository$createLink$1", f = "DahlCallRepository.kt", l = {206}, m = "invokeSuspend")
    static final class C08041 extends SuspendLambda implements Function2 {
        final /* synthetic */ Function1 $callback;
        final /* synthetic */ long $chatId;
        final /* synthetic */ boolean $createNew;
        final /* synthetic */ boolean $isRetry;
        final /* synthetic */ long $userId;
        final /* synthetic */ boolean $videoCall;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08041(long j, boolean z, boolean z2, Function1 function1, boolean z3, long j2, Continuation<? super C08041> continuation) {
            super(2, continuation);
            this.$chatId = j;
            this.$videoCall = z;
            this.$createNew = z2;
            this.$callback = function1;
            this.$isRetry = z3;
            this.$userId = j2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C08041 c08041 = DahlCallRepository.this.new C08041(this.$chatId, this.$videoCall, this.$createNew, this.$callback, this.$isRetry, this.$userId, continuation);
            c08041.L$0 = obj;
            return c08041;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C08041) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:46:0x0121  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r13) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 301
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: ru.dahl.messenger.calls.DahlCallRepository.C08041.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$3$lambda$2(DahlCallRepository dahlCallRepository, long j, long j2, boolean z, boolean z2, Function1 function1, ResultCompat resultCompat) {
            dahlCallRepository.createLink(j, j2, z, z2, true, function1);
            return Unit.INSTANCE;
        }
    }

    public final String createLink(long j, long j2, boolean z, boolean z2, boolean z3, Function1 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.jobs.put(ID_CREATE_CALL_LINK, BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C08041(j, z, z2, callback, z3, j2, null), 3, null));
        return ID_CREATE_CALL_LINK;
    }

    /* JADX INFO: renamed from: ru.dahl.messenger.calls.DahlCallRepository$joinCall$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DahlCallRepository.kt */
    @DebugMetadata(c = "ru.dahl.messenger.calls.DahlCallRepository$joinCall$1", f = "DahlCallRepository.kt", l = {MediaDataController.MAX_LINKS_COUNT, 253}, m = "invokeSuspend")
    static final class C08081 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $callId;
        final /* synthetic */ Function1 $onError;
        final /* synthetic */ Function2 $onSuccess;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08081(String str, Function2 function2, Function1 function1, Continuation<? super C08081> continuation) {
            super(2, continuation);
            this.$callId = str;
            this.$onSuccess = function2;
            this.$onError = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C08081 c08081 = DahlCallRepository.this.new C08081(this.$callId, this.$onSuccess, this.$onError, continuation);
            c08081.L$0 = obj;
            return c08081;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C08081) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:40:0x00ba  */
        /* JADX WARN: Removed duplicated region for block: B:49:0x011a  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r15) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 293
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: ru.dahl.messenger.calls.DahlCallRepository.C08081.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public final String joinCall(String callId, Function2 onSuccess, Function1 onError) {
        Intrinsics.checkNotNullParameter(callId, "callId");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onError, "onError");
        this.jobs.put(ID_JOIN_CALL, BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C08081(callId, onSuccess, onError, null), 3, null));
        return ID_JOIN_CALL;
    }

    /* JADX INFO: renamed from: ru.dahl.messenger.calls.DahlCallRepository$endCall$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DahlCallRepository.kt */
    @DebugMetadata(c = "ru.dahl.messenger.calls.DahlCallRepository$endCall$1", f = "DahlCallRepository.kt", l = {291}, m = "invokeSuspend")
    static final class C08061 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $callId;
        final /* synthetic */ Function1 $callback;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08061(String str, Function1 function1, Continuation<? super C08061> continuation) {
            super(2, continuation);
            this.$callId = str;
            this.$callback = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C08061 c08061 = DahlCallRepository.this.new C08061(this.$callId, this.$callback, continuation);
            c08061.L$0 = obj;
            return c08061;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C08061) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM829constructorimpl;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    DahlCallRepository dahlCallRepository = DahlCallRepository.this;
                    String str = this.$callId;
                    Result.Companion companion = Result.Companion;
                    RestService restClient = dahlCallRepository.getRestClient();
                    CallEndRequestBody callEndRequestBody = new CallEndRequestBody(str);
                    this.label = 1;
                    obj = restClient.endCall(callEndRequestBody, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                objM829constructorimpl = Result.m829constructorimpl((ApiResult) obj);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                objM829constructorimpl = Result.m829constructorimpl(ResultKt.createFailure(th));
            }
            Function1 function1 = this.$callback;
            if (Result.m834isSuccessimpl(objM829constructorimpl)) {
                ApiResult apiResult = (ApiResult) objM829constructorimpl;
                if (apiResult.getSuccess()) {
                    function1.invoke(ResultCompat.Companion.success(Unit.INSTANCE));
                } else {
                    function1.invoke(ResultCompat.Companion.failure(new Throwable(apiResult.getMessage())));
                }
            }
            Function1 function12 = this.$callback;
            Throwable thM831exceptionOrNullimpl = Result.m831exceptionOrNullimpl(objM829constructorimpl);
            if (thM831exceptionOrNullimpl != null) {
                function12.invoke(ResultCompat.Companion.failure(thM831exceptionOrNullimpl));
            }
            return Unit.INSTANCE;
        }
    }

    public final void endCall(String callId, Function1 callback) {
        Intrinsics.checkNotNullParameter(callId, "callId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C08061(callId, callback, null), 3, null);
    }

    /* JADX INFO: renamed from: ru.dahl.messenger.calls.DahlCallRepository$kill$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DahlCallRepository.kt */
    @DebugMetadata(c = "ru.dahl.messenger.calls.DahlCallRepository$kill$1", f = "DahlCallRepository.kt", l = {307}, m = "invokeSuspend")
    static final class C08091 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $callId;
        final /* synthetic */ Function1 $callback;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08091(String str, Function1 function1, Continuation<? super C08091> continuation) {
            super(2, continuation);
            this.$callId = str;
            this.$callback = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C08091 c08091 = DahlCallRepository.this.new C08091(this.$callId, this.$callback, continuation);
            c08091.L$0 = obj;
            return c08091;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C08091) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM829constructorimpl;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    DahlCallRepository dahlCallRepository = DahlCallRepository.this;
                    String str = this.$callId;
                    Result.Companion companion = Result.Companion;
                    RestService restClient = dahlCallRepository.getRestClient();
                    CallEndRequestBody callEndRequestBody = new CallEndRequestBody(str);
                    this.label = 1;
                    obj = restClient.kill(callEndRequestBody, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                objM829constructorimpl = Result.m829constructorimpl((ApiResult) obj);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                objM829constructorimpl = Result.m829constructorimpl(ResultKt.createFailure(th));
            }
            Function1 function1 = this.$callback;
            if (Result.m834isSuccessimpl(objM829constructorimpl)) {
                ApiResult apiResult = (ApiResult) objM829constructorimpl;
                if (apiResult.getSuccess()) {
                    function1.invoke(ResultCompat.Companion.success(Unit.INSTANCE));
                } else {
                    function1.invoke(ResultCompat.Companion.failure(new Throwable(apiResult.getMessage())));
                }
            }
            Function1 function12 = this.$callback;
            Throwable thM831exceptionOrNullimpl = Result.m831exceptionOrNullimpl(objM829constructorimpl);
            if (thM831exceptionOrNullimpl != null) {
                function12.invoke(ResultCompat.Companion.failure(thM831exceptionOrNullimpl));
            }
            return Unit.INSTANCE;
        }
    }

    public final void kill(String callId, Function1 callback) {
        Intrinsics.checkNotNullParameter(callId, "callId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C08091(callId, callback, null), 3, null);
    }

    /* JADX INFO: renamed from: ru.dahl.messenger.calls.DahlCallRepository$acknowledgeCall$1, reason: invalid class name */
    /* JADX INFO: compiled from: DahlCallRepository.kt */
    @DebugMetadata(c = "ru.dahl.messenger.calls.DahlCallRepository$acknowledgeCall$1", f = "DahlCallRepository.kt", l = {323}, m = "invokeSuspend")
    static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $callId;
        final /* synthetic */ CallAckReason $reason;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, CallAckReason callAckReason, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$callId = str;
            this.$reason = callAckReason;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DahlCallRepository.this.new AnonymousClass1(this.$callId, this.$reason, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    RestService restClient = DahlCallRepository.this.getRestClient();
                    CallAcknowledgement callAcknowledgement = new CallAcknowledgement(this.$callId, this.$reason);
                    this.label = 1;
                    if (restClient.acknowledgeCall(callAcknowledgement, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
            } catch (Throwable th) {
                Napier.e$default(Napier.INSTANCE, "Call acknowledge (" + this.$reason + ") error", th, null, 4, null);
            }
            return Unit.INSTANCE;
        }
    }

    public final void acknowledgeCall(String callId, CallAckReason reason) {
        Intrinsics.checkNotNullParameter(callId, "callId");
        Intrinsics.checkNotNullParameter(reason, "reason");
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new AnonymousClass1(callId, reason, null), 3, null);
    }

    public final void cancelAll() {
        JobKt__JobKt.cancelChildren$default((Job) this.supervisorJob, (CancellationException) null, 1, (Object) null);
        this.jobs.clear();
    }

    /* JADX INFO: renamed from: ru.dahl.messenger.calls.DahlCallRepository$getCallParticipants$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DahlCallRepository.kt */
    @DebugMetadata(c = "ru.dahl.messenger.calls.DahlCallRepository$getCallParticipants$1", f = "DahlCallRepository.kt", l = {339}, m = "invokeSuspend")
    static final class C08071 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $callId;
        final /* synthetic */ Function1 $callback;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ DahlCallRepository this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08071(String str, DahlCallRepository dahlCallRepository, Function1 function1, Continuation<? super C08071> continuation) {
            super(2, continuation);
            this.$callId = str;
            this.this$0 = dahlCallRepository;
            this.$callback = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C08071 c08071 = new C08071(this.$callId, this.this$0, this.$callback, continuation);
            c08071.L$0 = obj;
            return c08071;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C08071) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objM829constructorimpl;
            List<CallParticipant> listEmptyList;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    String str = this.$callId;
                    DahlCallRepository dahlCallRepository = this.this$0;
                    Result.Companion companion = Result.Companion;
                    Napier.d$default(Napier.INSTANCE, "getCallParticipants: " + str, null, null, 6, null);
                    RestService restClient = dahlCallRepository.getRestClient();
                    this.label = 1;
                    obj = restClient.getCall(str, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                objM829constructorimpl = Result.m829constructorimpl((ApiResult) obj);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                objM829constructorimpl = Result.m829constructorimpl(ResultKt.createFailure(th));
            }
            Function1 function1 = this.$callback;
            if (Result.m834isSuccessimpl(objM829constructorimpl)) {
                ApiResult apiResult = (ApiResult) objM829constructorimpl;
                if (apiResult.getSuccess()) {
                    ResultCompat.Companion companion3 = ResultCompat.Companion;
                    CallData callData = (CallData) apiResult.getData();
                    if (callData == null || (listEmptyList = callData.getParticipants()) == null) {
                        listEmptyList = CollectionsKt.emptyList();
                    }
                    function1.invoke(companion3.success(listEmptyList));
                } else {
                    function1.invoke(ResultCompat.Companion.failure(new Throwable(apiResult.getMessage())));
                }
            }
            Function1 function12 = this.$callback;
            Throwable thM831exceptionOrNullimpl = Result.m831exceptionOrNullimpl(objM829constructorimpl);
            if (thM831exceptionOrNullimpl != null) {
                Napier.w$default(Napier.INSTANCE, "getCallParticipants error", thM831exceptionOrNullimpl, null, 4, null);
                function12.invoke(ResultCompat.Companion.failure(thM831exceptionOrNullimpl));
            }
            return Unit.INSTANCE;
        }
    }

    public final void getCallParticipants(String callId, Function1 callback) {
        Intrinsics.checkNotNullParameter(callId, "callId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C08071(callId, this, callback, null), 3, null);
    }
}
