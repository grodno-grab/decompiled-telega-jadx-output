package ru.dahl.messenger.waitlist;

import io.github.aakira.napier.Napier;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.SupervisorKt;
import okhttp3.ResponseBody;
import retrofit2.HttpException;
import retrofit2.Response;
import ru.dahl.messenger.remoteconfig.FeatureManager;
import ru.dahl.messenger.settings.DahlSettings;
import ru.dahl.messenger.utils.Json;
import ru.dahl.messenger.utils.Tracker;

/* JADX INFO: loaded from: classes5.dex */
public final class WaitlistRepository {
    private static final String KEY_WAITLIST_PASSED = "waitlist_passed";
    private static final String KEY_WAITLIST_PERMISSION_ASKED = "waitlist_notification_permission_shown";
    private static final String KEY_WAITLIST_SHOWN = "waitlist_shown";
    private static final String KEY_WAS_EVER_AUTHORIZED = "was_ever_authorized";
    public static final WaitlistRepository INSTANCE = new WaitlistRepository();
    private static final AtomicBoolean isChecking = new AtomicBoolean(false);
    private static final AtomicBoolean isPushTokenRegistering = new AtomicBoolean(false);
    private static final CoroutineScope scope = CoroutineScopeKt.CoroutineScope(Dispatchers.getMain().plus(SupervisorKt.SupervisorJob$default(null, 1, null)));
    private static final Lazy restService$delegate = LazyKt.lazy(new Function0() { // from class: ru.dahl.messenger.waitlist.WaitlistRepository$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return WaitlistRepository.restService_delegate$lambda$0();
        }
    });

    /* JADX INFO: renamed from: ru.dahl.messenger.waitlist.WaitlistRepository$check$1, reason: invalid class name */
    @DebugMetadata(c = "ru.dahl.messenger.waitlist.WaitlistRepository$check$1", f = "WaitlistRepository.kt", l = {43}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                try {
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        if (WaitlistRepository.isWasEverAuthorized() || WaitlistRepository.isWaitlistPassed()) {
                            WaitlistRepository.isChecking.set(false);
                            return Unit.INSTANCE;
                        }
                        if (WaitlistRepository.isChecking.getAndSet(true)) {
                            return Unit.INSTANCE;
                        }
                        WaitlistRestService restService = WaitlistRepository.INSTANCE.getRestService();
                        this.label = 1;
                        obj = restService.getStatus(this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    Status status = (Status) obj;
                    if (!WaitlistRepository.isWaitlistPassed()) {
                        WaitlistRepository.setWaitlistPassed(!status.getWaitlist());
                    }
                    Tracker.trackEvent(Tracker.WaitlistConstants.EVENT_WAITLIST_STATUS_CHECK, MapsKt.hashMapOf(TuplesKt.to(Tracker.WaitlistConstants.PARAM_BACKEND, String.valueOf(status.getWaitlist()))));
                } catch (Exception e) {
                    Napier.w$default(Napier.INSTANCE, "Check waitlist status error", e, null, 4, null);
                    boolean zIsWaitlistEnabled = FeatureManager.Companion.currentInstance().isWaitlistEnabled();
                    if (!WaitlistRepository.isWaitlistPassed()) {
                        WaitlistRepository.setWaitlistPassed(!zIsWaitlistEnabled);
                    }
                    Tracker.trackEvent(Tracker.WaitlistConstants.EVENT_WAITLIST_STATUS_CHECK, MapsKt.hashMapOf(TuplesKt.to(Tracker.WaitlistConstants.PARAM_FIREBASE, String.valueOf(zIsWaitlistEnabled))));
                }
                WaitlistRepository.isChecking.set(false);
                return Unit.INSTANCE;
            } catch (Throwable th) {
                WaitlistRepository.isChecking.set(false);
                throw th;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: ru.dahl.messenger.waitlist.WaitlistRepository$doRegister$1, reason: invalid class name and case insensitive filesystem */
    @DebugMetadata(c = "ru.dahl.messenger.waitlist.WaitlistRepository", f = "WaitlistRepository.kt", l = {110, 111}, m = "doRegister")
    public static final class C08361 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C08361(Continuation<? super C08361> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WaitlistRepository.this.doRegister(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: ru.dahl.messenger.waitlist.WaitlistRepository$doRegisterWithRetry$1, reason: invalid class name and case insensitive filesystem */
    @DebugMetadata(c = "ru.dahl.messenger.waitlist.WaitlistRepository", f = "WaitlistRepository.kt", l = {85, 87, 92, 92}, m = "doRegisterWithRetry")
    public static final class C08371 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C08371(Continuation<? super C08371> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WaitlistRepository.this.doRegisterWithRetry(null, null, this);
        }
    }

    /* JADX INFO: renamed from: ru.dahl.messenger.waitlist.WaitlistRepository$fetchChallenge$1, reason: invalid class name and case insensitive filesystem */
    @DebugMetadata(c = "ru.dahl.messenger.waitlist.WaitlistRepository", f = "WaitlistRepository.kt", l = {100}, m = "fetchChallenge")
    public static final class C08381 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C08381(Continuation<? super C08381> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WaitlistRepository.this.fetchChallenge(this);
        }
    }

    /* JADX INFO: renamed from: ru.dahl.messenger.waitlist.WaitlistRepository$registerPushToken$1, reason: invalid class name and case insensitive filesystem */
    @DebugMetadata(c = "ru.dahl.messenger.waitlist.WaitlistRepository$registerPushToken$1", f = "WaitlistRepository.kt", l = {73}, m = "invokeSuspend")
    public static final class C08391 extends SuspendLambda implements Function2 {
        final /* synthetic */ String $token;
        final /* synthetic */ String $type;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C08391(String str, String str2, Continuation<? super C08391> continuation) {
            super(2, continuation);
            this.$token = str;
            this.$type = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C08391(this.$token, this.$type, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                try {
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        if (WaitlistRepository.isWaitlistShown() && !WaitlistRepository.isWaitlistPassed() && !WaitlistRepository.isWasEverAuthorized()) {
                            String str = this.$token;
                            if (str != null && !StringsKt.isBlank(str)) {
                                String str2 = this.$token;
                                WaitlistRepository waitlistRepository = WaitlistRepository.INSTANCE;
                                if (!Intrinsics.areEqual(str2, waitlistRepository.getRegisteredToken())) {
                                    if (WaitlistRepository.isPushTokenRegistering.getAndSet(true)) {
                                        return Unit.INSTANCE;
                                    }
                                    waitlistRepository.setRegisteredToken("");
                                    String str3 = this.$token;
                                    String str4 = this.$type;
                                    this.label = 1;
                                    if (waitlistRepository.doRegisterWithRetry(str3, str4, this) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                }
                            }
                            return Unit.INSTANCE;
                        }
                        return Unit.INSTANCE;
                    }
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    WaitlistRepository.INSTANCE.setRegisteredToken(this.$token);
                    Tracker.trackEvent(Tracker.WaitlistConstants.EVENT_WAITLIST_TOKEN_SENT);
                } catch (Exception e) {
                    Napier.w$default(Napier.INSTANCE, "Waitlist push token registration error!", e, null, 4, null);
                }
                WaitlistRepository.isPushTokenRegistering.set(false);
                return Unit.INSTANCE;
            } catch (Throwable th) {
                WaitlistRepository.isPushTokenRegistering.set(false);
                throw th;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C08391) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    private WaitlistRepository() {
    }

    public static final void check() {
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new AnonymousClass1(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object doRegister(java.lang.String r22, java.lang.String r23, ru.dahl.messenger.waitlist.Challenge r24, kotlin.coroutines.Continuation<? super kotlin.Unit> r25) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 285
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.dahl.messenger.waitlist.WaitlistRepository.doRegister(java.lang.String, java.lang.String, ru.dahl.messenger.waitlist.Challenge, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(12:0|2|(2:4|(1:6)(1:7))(0)|8|(1:(3:(1:(1:(1:14)(2:15|16))(3:17|45|(1:47)))(3:18|53|19)|48|49)(1:23))(2:24|(2:26|(1:28)(1:29))(6:31|51|32|(1:34)|48|49))|30|51|32|(0)|48|49|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00ae, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00af, code lost:
    
        r7 = r4;
        r4 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00bf, code lost:
    
        io.github.aakira.napier.Napier.w$default(io.github.aakira.napier.Napier.INSTANCE, "Challenge error (" + r0.code() + "), retrying with fresh challenge", null, null, 6, null);
        r8.setChallenge(null);
        r2.L$0 = r8;
        r2.L$1 = r7;
        r2.L$2 = r4;
        r2.label = 3;
        r0 = r8.fetchChallenge(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00f2, code lost:
    
        if (r0 == r3) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00f4, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00f5, code lost:
    
        r6 = r7;
        r7 = r8;
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00ad A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0107 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object doRegisterWithRetry(java.lang.String r19, java.lang.String r20, kotlin.coroutines.Continuation<? super kotlin.Unit> r21) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 268
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.dahl.messenger.waitlist.WaitlistRepository.doRegisterWithRetry(java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object fetchChallenge(kotlin.coroutines.Continuation<? super ru.dahl.messenger.waitlist.Challenge> r5) throws java.lang.Throwable {
        /*
            r4 = this;
            boolean r0 = r5 instanceof ru.dahl.messenger.waitlist.WaitlistRepository.C08381
            if (r0 == 0) goto L13
            r0 = r5
            ru.dahl.messenger.waitlist.WaitlistRepository$fetchChallenge$1 r0 = (ru.dahl.messenger.waitlist.WaitlistRepository.C08381) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            ru.dahl.messenger.waitlist.WaitlistRepository$fetchChallenge$1 r0 = new ru.dahl.messenger.waitlist.WaitlistRepository$fetchChallenge$1
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r5)
            goto L41
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L31:
            kotlin.ResultKt.throwOnFailure(r5)
            ru.dahl.messenger.waitlist.WaitlistRestService r5 = r4.getRestService()
            r0.label = r3
            java.lang.Object r5 = r5.challenge(r0)
            if (r5 != r1) goto L41
            return r1
        L41:
            r0 = r5
            ru.dahl.messenger.waitlist.Challenge r0 = (ru.dahl.messenger.waitlist.Challenge) r0
            ru.dahl.messenger.waitlist.WaitlistRepository r1 = ru.dahl.messenger.waitlist.WaitlistRepository.INSTANCE
            r1.setChallenge(r0)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.dahl.messenger.waitlist.WaitlistRepository.fetchChallenge(kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final Challenge getChallenge() {
        try {
            Challenge challenge = (Challenge) Json.INSTANCE.getGson().fromJson(DahlSettings.INSTANCE.getString("waitlist_challenge", ""), Challenge.class);
            if (challenge.isExpired()) {
                return null;
            }
            return challenge;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getRegisteredToken() {
        return DahlSettings.INSTANCE.getString("waitlist_push_token", "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final WaitlistRestService getRestService() {
        return (WaitlistRestService) restService$delegate.getValue();
    }

    private final byte[] hexDecode(String str) {
        if (str.length() % 2 != 0) {
            return new byte[0];
        }
        List listChunked = StringsKt.chunked(str, 2);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listChunked, 10));
        Iterator it = listChunked.iterator();
        while (it.hasNext()) {
            arrayList.add(Byte.valueOf((byte) Integer.parseInt((String) it.next(), CharsKt.checkRadix(16))));
        }
        return CollectionsKt.toByteArray(arrayList);
    }

    private final boolean isChallengeError(HttpException httpException) {
        ResponseBody responseBodyErrorBody;
        String strString;
        Response response = httpException.response();
        if (response == null || (responseBodyErrorBody = response.errorBody()) == null || (strString = responseBodyErrorBody.string()) == null) {
            return false;
        }
        return StringsKt.contains$default((CharSequence) strString, (CharSequence) "invalid challenge", false, 2, (Object) null) || StringsKt.contains$default((CharSequence) strString, (CharSequence) "expired", false, 2, (Object) null);
    }

    public static final boolean isInWaitlist() {
        if (isWasEverAuthorized() || isWaitlistPassed()) {
            return false;
        }
        if (!isChecking.get()) {
            return true;
        }
        boolean zIsWaitlistEnabled = FeatureManager.Companion.currentInstance().isWaitlistEnabled();
        setWaitlistPassed(!zIsWaitlistEnabled);
        return zIsWaitlistEnabled;
    }

    public static /* synthetic */ void isInWaitlist$annotations() {
    }

    public static final boolean isWaitlistPassed() {
        return DahlSettings.INSTANCE.getBoolean(KEY_WAITLIST_PASSED, false);
    }

    public static /* synthetic */ void isWaitlistPassed$annotations() {
    }

    public static final boolean isWaitlistPermissionAsked() {
        return DahlSettings.INSTANCE.getBoolean(KEY_WAITLIST_PERMISSION_ASKED, false);
    }

    public static /* synthetic */ void isWaitlistPermissionAsked$annotations() {
    }

    public static final boolean isWaitlistShown() {
        return DahlSettings.INSTANCE.getBoolean(KEY_WAITLIST_SHOWN, false);
    }

    public static /* synthetic */ void isWaitlistShown$annotations() {
    }

    public static final boolean isWasEverAuthorized() {
        return DahlSettings.INSTANCE.getBoolean(KEY_WAS_EVER_AUTHORIZED, false);
    }

    public static /* synthetic */ void isWasEverAuthorized$annotations() {
    }

    public static final void registerPushToken(String str, String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new C08391(str, type, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WaitlistRestService restService_delegate$lambda$0() {
        return WaitlistRestClient.INSTANCE.getRestService();
    }

    private final void setChallenge(Challenge challenge) {
        try {
            String json = Json.INSTANCE.getGson().toJson(challenge);
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            DahlSettings.INSTANCE.putString("waitlist_challenge", json);
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setRegisteredToken(String str) {
        DahlSettings.INSTANCE.putString("waitlist_push_token", str);
    }

    public static final void setWaitlistPassed(boolean z) {
        DahlSettings.INSTANCE.putBoolean(KEY_WAITLIST_PASSED, z);
    }

    public static final void setWaitlistPermissionAsked(boolean z) {
        DahlSettings.INSTANCE.putBoolean(KEY_WAITLIST_PERMISSION_ASKED, z);
    }

    public static final void setWaitlistShown(boolean z) {
        DahlSettings.INSTANCE.putBoolean(KEY_WAITLIST_SHOWN, z);
    }

    public static final void setWasEverAuthorized(boolean z) {
        DahlSettings.INSTANCE.putBoolean(KEY_WAS_EVER_AUTHORIZED, z);
    }
}
