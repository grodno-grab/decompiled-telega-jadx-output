package ru.dahl.messenger.dc;

import androidx.datastore.core.CorruptionException;
import androidx.datastore.core.DataStore;
import androidx.datastore.core.DataStoreFactory;
import androidx.datastore.core.handlers.ReplaceFileCorruptionHandler;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.google.protobuf.GeneratedMessageLite;
import io.github.aakira.napier.Napier;
import java.io.File;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import ru.dahl.messenger.DahlInitializer;
import ru.dahl.messenger.dc.entity.DcConfiguration;
import ru.dahl.messenger.utils.RetryWithRecoveryKt;

/* JADX INFO: compiled from: DCRepository.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class DCRepository {
    public static final DCRepository INSTANCE = new DCRepository();
    private static final Lazy dataStore$delegate = LazyKt.lazy(new Function0() { // from class: ru.dahl.messenger.dc.DCRepository$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return DCRepository.dataStore_delegate$lambda$2();
        }
    });

    /* JADX INFO: renamed from: ru.dahl.messenger.dc.DCRepository$fallbackToTelegramMode$1, reason: invalid class name */
    /* JADX INFO: compiled from: DCRepository.kt */
    @DebugMetadata(c = "ru.dahl.messenger.dc.DCRepository", f = "DCRepository.kt", l = {187}, m = "fallbackToTelegramMode")
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DCRepository.this.fallbackToTelegramMode(this);
        }
    }

    /* JADX INFO: renamed from: ru.dahl.messenger.dc.DCRepository$fetchAndSaveDcs$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DCRepository.kt */
    @DebugMetadata(c = "ru.dahl.messenger.dc.DCRepository", f = "DCRepository.kt", l = {178, 179}, m = "fetchAndSaveDcs")
    static final class C08161 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C08161(Continuation<? super C08161> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DCRepository.this.fetchAndSaveDcs(this);
        }
    }

    /* JADX INFO: renamed from: ru.dahl.messenger.dc.DCRepository$handleAuthorizedUser$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DCRepository.kt */
    @DebugMetadata(c = "ru.dahl.messenger.dc.DCRepository", f = "DCRepository.kt", l = {88, 93}, m = "handleAuthorizedUser")
    static final class C08171 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C08171(Continuation<? super C08171> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DCRepository.this.handleAuthorizedUser(null, this);
        }
    }

    /* JADX INFO: renamed from: ru.dahl.messenger.dc.DCRepository$handleDcConfig$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DCRepository.kt */
    @DebugMetadata(c = "ru.dahl.messenger.dc.DCRepository", f = "DCRepository.kt", l = {ModuleDescriptor.MODULE_VERSION, 142}, m = "handleDcConfig")
    static final class C08181 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C08181(Continuation<? super C08181> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DCRepository.this.handleDcConfig(null, false, this);
        }
    }

    /* JADX INFO: renamed from: ru.dahl.messenger.dc.DCRepository$handleUnauthorizedUser$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DCRepository.kt */
    @DebugMetadata(c = "ru.dahl.messenger.dc.DCRepository", f = "DCRepository.kt", l = {102, 103, 106}, m = "handleUnauthorizedUser")
    static final class C08211 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C08211(Continuation<? super C08211> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DCRepository.this.handleUnauthorizedUser(this);
        }
    }

    private DCRepository() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DataStore getDataStore() {
        return (DataStore) dataStore$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DataStore dataStore_delegate$lambda$2() {
        return DataStoreFactory.create$default(DataStoreFactory.INSTANCE, DcConfigSerializer.INSTANCE, new ReplaceFileCorruptionHandler(new Function1() { // from class: ru.dahl.messenger.dc.DCRepository$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DCRepository.dataStore_delegate$lambda$2$lambda$0((CorruptionException) obj);
            }
        }), null, null, new Function0() { // from class: ru.dahl.messenger.dc.DCRepository$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DCRepository.dataStore_delegate$lambda$2$lambda$1();
            }
        }, 12, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final File dataStore_delegate$lambda$2$lambda$1() {
        return new File(DahlInitializer.INSTANCE.getBridge().getApplicationContext().getFilesDir(), "datastore/dc_config.pb");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DcConfiguration dataStore_delegate$lambda$2$lambda$0(CorruptionException it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Napier.w$default(Napier.INSTANCE, "DataStore corrupted, replacing with default", null, null, 6, null);
        DcConfiguration defaultInstance = DcConfiguration.getDefaultInstance();
        Intrinsics.checkNotNullExpressionValue(defaultInstance, "getDefaultInstance(...)");
        return defaultInstance;
    }

    /* JADX INFO: renamed from: ru.dahl.messenger.dc.DCRepository$setDCVersion$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DCRepository.kt */
    @DebugMetadata(c = "ru.dahl.messenger.dc.DCRepository$setDCVersion$2", f = "DCRepository.kt", l = {}, m = "invokeSuspend")
    static final class C08222 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $value;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08222(int i, Continuation<? super C08222> continuation) {
            super(2, continuation);
            this.$value = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C08222(this.$value, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(DcConfiguration dcConfiguration, Continuation<? super DcConfiguration> continuation) {
            return ((C08222) create(dcConfiguration, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            GeneratedMessageLite generatedMessageLiteM806build = ((DcConfiguration.Builder) DcConfiguration.getDefaultInstance().toBuilder()).setVersion(this.$value).m806build();
            Intrinsics.checkNotNullExpressionValue(generatedMessageLiteM806build, "build(...)");
            return generatedMessageLiteM806build;
        }
    }

    public final Object setDCVersion(int i, Continuation<? super Unit> continuation) {
        Object objUpdateData = getDataStore().updateData(new C08222(i, null), continuation);
        return objUpdateData == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objUpdateData : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: ru.dahl.messenger.dc.DCRepository$clearAll$2, reason: invalid class name */
    /* JADX INFO: compiled from: DCRepository.kt */
    @DebugMetadata(c = "ru.dahl.messenger.dc.DCRepository$clearAll$2", f = "DCRepository.kt", l = {}, m = "invokeSuspend")
    static final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(DcConfiguration dcConfiguration, Continuation<? super DcConfiguration> continuation) {
            return ((AnonymousClass2) create(dcConfiguration, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            DcConfiguration defaultInstance = DcConfiguration.getDefaultInstance();
            Intrinsics.checkNotNullExpressionValue(defaultInstance, "getDefaultInstance(...)");
            return defaultInstance;
        }
    }

    public final Object clearAll(Continuation<? super Unit> continuation) {
        Object objUpdateData = getDataStore().updateData(new AnonymousClass2(null), continuation);
        return objUpdateData == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objUpdateData : Unit.INSTANCE;
    }

    public final Object handleStartAuth(Continuation<? super AppStartupResult> continuation) {
        return RetryWithRecoveryKt.retryWithRecovery(3, 100L, new C08202(null), new AnonymousClass3(null), continuation);
    }

    /* JADX INFO: renamed from: ru.dahl.messenger.dc.DCRepository$handleStartAuth$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DCRepository.kt */
    @DebugMetadata(c = "ru.dahl.messenger.dc.DCRepository$handleStartAuth$2", f = "DCRepository.kt", l = {57, 58, 59}, m = "invokeSuspend")
    static final class C08202 extends SuspendLambda implements Function2 {
        int label;

        C08202(Continuation<? super C08202> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C08202(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Throwable th, Continuation<? super AppStartupResult> continuation) {
            return ((C08202) create(th, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:25:0x004b A[RETURN] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) throws java.lang.Throwable {
            /*
                r6 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r6.label
                r2 = 3
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L28
                if (r1 == r4) goto L24
                if (r1 == r3) goto L20
                if (r1 != r2) goto L18
                kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Exception -> L15
                goto L4c
            L15:
                r7 = move-exception
                r2 = r7
                goto L4f
            L18:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L20:
                kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Exception -> L15
                goto L41
            L24:
                kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Exception -> L15
                goto L36
            L28:
                kotlin.ResultKt.throwOnFailure(r7)
                ru.dahl.messenger.dc.DCRepository r7 = ru.dahl.messenger.dc.DCRepository.INSTANCE     // Catch: java.lang.Exception -> L15
                r6.label = r4     // Catch: java.lang.Exception -> L15
                java.lang.Object r7 = r7.clearAll(r6)     // Catch: java.lang.Exception -> L15
                if (r7 != r0) goto L36
                return r0
            L36:
                r6.label = r3     // Catch: java.lang.Exception -> L15
                r3 = 200(0xc8, double:9.9E-322)
                java.lang.Object r7 = kotlinx.coroutines.DelayKt.delay(r3, r6)     // Catch: java.lang.Exception -> L15
                if (r7 != r0) goto L41
                return r0
            L41:
                ru.dahl.messenger.dc.DCRepository r7 = ru.dahl.messenger.dc.DCRepository.INSTANCE     // Catch: java.lang.Exception -> L15
                r6.label = r2     // Catch: java.lang.Exception -> L15
                java.lang.Object r7 = ru.dahl.messenger.dc.DCRepository.access$handleUnauthorizedUser(r7, r6)     // Catch: java.lang.Exception -> L15
                if (r7 != r0) goto L4c
                return r0
            L4c:
                ru.dahl.messenger.dc.AppStartupResult r7 = (ru.dahl.messenger.dc.AppStartupResult) r7     // Catch: java.lang.Exception -> L15
                goto L5b
            L4f:
                io.github.aakira.napier.Napier r0 = io.github.aakira.napier.Napier.INSTANCE
                r4 = 4
                r5 = 0
                java.lang.String r1 = "Recovery failed"
                r3 = 0
                io.github.aakira.napier.Napier.e$default(r0, r1, r2, r3, r4, r5)
                ru.dahl.messenger.dc.AppStartupResult$TelegramMode r7 = ru.dahl.messenger.dc.AppStartupResult.TelegramMode.INSTANCE
            L5b:
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: ru.dahl.messenger.dc.DCRepository.C08202.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: ru.dahl.messenger.dc.DCRepository$handleStartAuth$3, reason: invalid class name */
    /* JADX INFO: compiled from: DCRepository.kt */
    @DebugMetadata(c = "ru.dahl.messenger.dc.DCRepository$handleStartAuth$3", f = "DCRepository.kt", l = {66, 68, 70}, m = "invokeSuspend")
    static final class AnonymousClass3 extends SuspendLambda implements Function1 {
        int label;

        AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass3(continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super AppStartupResult> continuation) {
            return ((AnonymousClass3) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow data = DCRepository.INSTANCE.getDataStore().getData();
                this.label = 1;
                obj = FlowKt.first(data, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    if (i == 2) {
                        ResultKt.throwOnFailure(obj);
                        return (AppStartupResult) obj;
                    }
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return (AppStartupResult) obj;
                }
                ResultKt.throwOnFailure(obj);
            }
            DcConfiguration dcConfiguration = (DcConfiguration) obj;
            if (!Intrinsics.areEqual(dcConfiguration, DcConfiguration.getDefaultInstance())) {
                DCRepository dCRepository = DCRepository.INSTANCE;
                this.label = 2;
                obj = dCRepository.handleAuthorizedUser(dcConfiguration, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return (AppStartupResult) obj;
            }
            DCRepository dCRepository2 = DCRepository.INSTANCE;
            this.label = 3;
            obj = dCRepository2.handleUnauthorizedUser(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            return (AppStartupResult) obj;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object handleAuthorizedUser(ru.dahl.messenger.dc.entity.DcConfiguration r12, kotlin.coroutines.Continuation<? super ru.dahl.messenger.dc.AppStartupResult> r13) throws java.lang.Throwable {
        /*
            r11 = this;
            boolean r0 = r13 instanceof ru.dahl.messenger.dc.DCRepository.C08171
            if (r0 == 0) goto L13
            r0 = r13
            ru.dahl.messenger.dc.DCRepository$handleAuthorizedUser$1 r0 = (ru.dahl.messenger.dc.DCRepository.C08171) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            ru.dahl.messenger.dc.DCRepository$handleAuthorizedUser$1 r0 = new ru.dahl.messenger.dc.DCRepository$handleAuthorizedUser$1
            r0.<init>(r13)
        L18:
            java.lang.Object r13 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L38
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.throwOnFailure(r13)
            goto L6a
        L2c:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L34:
            kotlin.ResultKt.throwOnFailure(r13)
            goto L92
        L38:
            kotlin.ResultKt.throwOnFailure(r13)
            io.github.aakira.napier.Napier r5 = io.github.aakira.napier.Napier.INSTANCE
            int r13 = r12.getVersion()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r6 = "Authorized user: cached dc_version="
            r2.append(r6)
            r2.append(r13)
            java.lang.String r6 = r2.toString()
            r9 = 6
            r10 = 0
            r7 = 0
            r8 = 0
            io.github.aakira.napier.Napier.d$default(r5, r6, r7, r8, r9, r10)
            int r13 = r12.getVersion()
            if (r13 == r4) goto L93
            if (r13 == r3) goto L6d
            r0.label = r3
            java.lang.Object r12 = r11.setDCVersion(r4, r0)
            if (r12 != r1) goto L6a
            return r1
        L6a:
            ru.dahl.messenger.dc.AppStartupResult$TelegramMode r12 = ru.dahl.messenger.dc.AppStartupResult.TelegramMode.INSTANCE
            goto L95
        L6d:
            java.util.List r13 = r12.getDcsList()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r13)
            r2 = r13
            java.util.Collection r2 = (java.util.Collection) r2
            boolean r2 = r2.isEmpty()
            if (r2 != 0) goto L89
            ru.dahl.messenger.dc.AppStartupResult$TelegaMode r0 = new ru.dahl.messenger.dc.AppStartupResult$TelegaMode
            ru.dahl.messenger.dc.entity.DcOptions r12 = r12.getOptions()
            r1 = 0
            r0.<init>(r13, r12, r1)
            r12 = r0
            goto L95
        L89:
            r0.label = r4
            java.lang.Object r13 = r11.fetchAndSaveDcs(r0)
            if (r13 != r1) goto L92
            return r1
        L92:
            return r13
        L93:
            ru.dahl.messenger.dc.AppStartupResult$TelegramMode r12 = ru.dahl.messenger.dc.AppStartupResult.TelegramMode.INSTANCE
        L95:
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.dahl.messenger.dc.DCRepository.handleAuthorizedUser(ru.dahl.messenger.dc.entity.DcConfiguration, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(10:0|2|(2:4|(1:6)(1:7))(0)|8|(1:48)|(1:(1:(1:(3:13|42|43)(2:14|15))(4:16|17|33|50))(3:21|22|23))(4:24|44|25|(1:27)(1:28))|46|29|(1:31)(3:32|33|50)|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0088, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0089, code lost:
    
        r13 = r0;
        r3 = r11;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a5 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Type inference failed for: r3v0, types: [int] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v2, types: [ru.dahl.messenger.dc.DCRepository] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object handleUnauthorizedUser(kotlin.coroutines.Continuation<? super ru.dahl.messenger.dc.AppStartupResult> r18) throws java.lang.Throwable {
        /*
            r17 = this;
            r1 = r17
            r0 = r18
            boolean r2 = r0 instanceof ru.dahl.messenger.dc.DCRepository.C08211
            if (r2 == 0) goto L17
            r2 = r0
            ru.dahl.messenger.dc.DCRepository$handleUnauthorizedUser$1 r2 = (ru.dahl.messenger.dc.DCRepository.C08211) r2
            int r3 = r2.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.label = r3
            goto L1c
        L17:
            ru.dahl.messenger.dc.DCRepository$handleUnauthorizedUser$1 r2 = new ru.dahl.messenger.dc.DCRepository$handleUnauthorizedUser$1
            r2.<init>(r0)
        L1c:
            java.lang.Object r0 = r2.result
            java.lang.Object r9 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r3 = r2.label
            r10 = 3
            r4 = 2
            r5 = 1
            if (r3 == 0) goto L50
            if (r3 == r5) goto L47
            if (r3 == r4) goto L3c
            if (r3 != r10) goto L34
            kotlin.ResultKt.throwOnFailure(r0)
            goto La6
        L34:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r2)
            throw r0
        L3c:
            java.lang.Object r3 = r2.L$0
            ru.dahl.messenger.dc.DCRepository r3 = (ru.dahl.messenger.dc.DCRepository) r3
            kotlin.ResultKt.throwOnFailure(r0)     // Catch: java.lang.Exception -> L44
            goto L85
        L44:
            r0 = move-exception
            r13 = r0
            goto L8f
        L47:
            java.lang.Object r3 = r2.L$0
            ru.dahl.messenger.dc.DCRepository r3 = (ru.dahl.messenger.dc.DCRepository) r3
            kotlin.ResultKt.throwOnFailure(r0)     // Catch: java.lang.Exception -> L44
            r11 = r3
            goto L71
        L50:
            kotlin.ResultKt.throwOnFailure(r0)
            io.github.aakira.napier.Napier r11 = io.github.aakira.napier.Napier.INSTANCE
            r15 = 6
            r16 = 0
            java.lang.String r12 = "Unauthorized user: fetching dc_version from API"
            r13 = 0
            r14 = 0
            io.github.aakira.napier.Napier.d$default(r11, r12, r13, r14, r15, r16)
            ru.dahl.messenger.dc.DCRestClient r0 = ru.dahl.messenger.dc.DCRestClient.INSTANCE     // Catch: java.lang.Exception -> L8c
            ru.dahl.messenger.dc.DCRestService r0 = r0.getRestService()     // Catch: java.lang.Exception -> L8c
            r2.L$0 = r1     // Catch: java.lang.Exception -> L8c
            r2.label = r5     // Catch: java.lang.Exception -> L8c
            java.lang.Object r0 = r0.getDcConfig(r2)     // Catch: java.lang.Exception -> L8c
            if (r0 != r9) goto L70
            return r9
        L70:
            r11 = r1
        L71:
            ru.dahl.messenger.dc.DcConfig r0 = (ru.dahl.messenger.dc.DcConfig) r0     // Catch: java.lang.Exception -> L88
            r2.L$0 = r11     // Catch: java.lang.Exception -> L88
            r2.label = r4     // Catch: java.lang.Exception -> L88
            r5 = 0
            r7 = 2
            r8 = 0
            r3 = r11
            r4 = r0
            r6 = r2
            java.lang.Object r0 = handleDcConfig$default(r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Exception -> L88
            if (r0 != r9) goto L84
            return r9
        L84:
            r3 = r11
        L85:
            ru.dahl.messenger.dc.AppStartupResult r0 = (ru.dahl.messenger.dc.AppStartupResult) r0     // Catch: java.lang.Exception -> L44
            goto La8
        L88:
            r0 = move-exception
            r13 = r0
            r3 = r11
            goto L8f
        L8c:
            r0 = move-exception
            r13 = r0
            r3 = r1
        L8f:
            io.github.aakira.napier.Napier r11 = io.github.aakira.napier.Napier.INSTANCE
            r15 = 4
            r16 = 0
            java.lang.String r12 = "Error fetching dc_version"
            r14 = 0
            io.github.aakira.napier.Napier.e$default(r11, r12, r13, r14, r15, r16)
            r0 = 0
            r2.L$0 = r0
            r2.label = r10
            java.lang.Object r0 = r3.fallbackToTelegramMode(r2)
            if (r0 != r9) goto La6
            return r9
        La6:
            ru.dahl.messenger.dc.AppStartupResult r0 = (ru.dahl.messenger.dc.AppStartupResult) r0
        La8:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.dahl.messenger.dc.DCRepository.handleUnauthorizedUser(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(10:0|2|(2:4|(1:6)(1:7))(0)|8|(1:(1:(5:12|69|13|57|(1:(2:60|73)(2:61|(2:63|74)(2:64|75)))(2:65|66))(2:17|18))(1:19))(8:20|(3:22|(5:25|(2:28|26)|72|29|23)|71)(1:30)|31|(1:35)|36|(1:40)|41|(1:43)(1:44))|45|(1:49)|67|50|(1:52)(3:53|57|(0)(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x017e, code lost:
    
        r13 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x017f, code lost:
    
        r14 = r15;
        r1 = r5;
        r0 = r7;
        r7 = r13;
        r13 = r2;
     */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object handleDcConfig(ru.dahl.messenger.dc.DcConfig r13, boolean r14, kotlin.coroutines.Continuation<? super ru.dahl.messenger.dc.AppStartupResult> r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 471
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.dahl.messenger.dc.DCRepository.handleDcConfig(ru.dahl.messenger.dc.DcConfig, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    static /* synthetic */ Object handleDcConfig$default(DCRepository dCRepository, DcConfig dcConfig, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        return dCRepository.handleDcConfig(dcConfig, z, continuation);
    }

    /* JADX INFO: renamed from: ru.dahl.messenger.dc.DCRepository$handleDcConfig$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DCRepository.kt */
    @DebugMetadata(c = "ru.dahl.messenger.dc.DCRepository$handleDcConfig$2", f = "DCRepository.kt", l = {}, m = "invokeSuspend")
    static final class C08192 extends SuspendLambda implements Function2 {
        final /* synthetic */ List<ru.dahl.messenger.dc.entity.Datacenter> $dcList;
        final /* synthetic */ Ref$IntRef $dcVersion;
        final /* synthetic */ ru.dahl.messenger.dc.entity.DcOptions $opts;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08192(Ref$IntRef ref$IntRef, List<ru.dahl.messenger.dc.entity.Datacenter> list, ru.dahl.messenger.dc.entity.DcOptions dcOptions, Continuation<? super C08192> continuation) {
            super(2, continuation);
            this.$dcVersion = ref$IntRef;
            this.$dcList = list;
            this.$opts = dcOptions;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C08192 c08192 = new C08192(this.$dcVersion, this.$dcList, this.$opts, continuation);
            c08192.L$0 = obj;
            return c08192;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(DcConfiguration dcConfiguration, Continuation<? super DcConfiguration> continuation) {
            return ((C08192) create(dcConfiguration, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            GeneratedMessageLite.Builder builder = ((DcConfiguration) this.L$0).toBuilder();
            Ref$IntRef ref$IntRef = this.$dcVersion;
            List<ru.dahl.messenger.dc.entity.Datacenter> list = this.$dcList;
            ru.dahl.messenger.dc.entity.DcOptions dcOptions = this.$opts;
            DcConfiguration.Builder builder2 = (DcConfiguration.Builder) builder;
            builder2.setVersion(ref$IntRef.element);
            builder2.clearDcs();
            if (!list.isEmpty()) {
                builder2.addAllDcs(list);
            }
            builder2.setOptions(dcOptions);
            GeneratedMessageLite generatedMessageLiteM806build = builder2.m806build();
            Intrinsics.checkNotNullExpressionValue(generatedMessageLiteM806build, "build(...)");
            return generatedMessageLiteM806build;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object fetchAndSaveDcs(kotlin.coroutines.Continuation<? super ru.dahl.messenger.dc.AppStartupResult> r6) throws java.lang.Throwable {
        /*
            r5 = this;
            boolean r0 = r6 instanceof ru.dahl.messenger.dc.DCRepository.C08161
            if (r0 == 0) goto L13
            r0 = r6
            ru.dahl.messenger.dc.DCRepository$fetchAndSaveDcs$1 r0 = (ru.dahl.messenger.dc.DCRepository.C08161) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            ru.dahl.messenger.dc.DCRepository$fetchAndSaveDcs$1 r0 = new ru.dahl.messenger.dc.DCRepository$fetchAndSaveDcs$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3e
            if (r2 == r4) goto L36
            if (r2 != r3) goto L2e
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Exception -> L2c
            goto L62
        L2c:
            r6 = move-exception
            goto L65
        L2e:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L36:
            java.lang.Object r2 = r0.L$0
            ru.dahl.messenger.dc.DCRepository r2 = (ru.dahl.messenger.dc.DCRepository) r2
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Exception -> L2c
            goto L53
        L3e:
            kotlin.ResultKt.throwOnFailure(r6)
            ru.dahl.messenger.dc.DCRestClient r6 = ru.dahl.messenger.dc.DCRestClient.INSTANCE     // Catch: java.lang.Exception -> L2c
            ru.dahl.messenger.dc.DCRestService r6 = r6.getRestService()     // Catch: java.lang.Exception -> L2c
            r0.L$0 = r5     // Catch: java.lang.Exception -> L2c
            r0.label = r4     // Catch: java.lang.Exception -> L2c
            java.lang.Object r6 = r6.getDcConfig(r0)     // Catch: java.lang.Exception -> L2c
            if (r6 != r1) goto L52
            return r1
        L52:
            r2 = r5
        L53:
            ru.dahl.messenger.dc.DcConfig r6 = (ru.dahl.messenger.dc.DcConfig) r6     // Catch: java.lang.Exception -> L2c
            r4 = 0
            r0.L$0 = r4     // Catch: java.lang.Exception -> L2c
            r0.label = r3     // Catch: java.lang.Exception -> L2c
            r3 = 0
            java.lang.Object r6 = r2.handleDcConfig(r6, r3, r0)     // Catch: java.lang.Exception -> L2c
            if (r6 != r1) goto L62
            return r1
        L62:
            ru.dahl.messenger.dc.AppStartupResult r6 = (ru.dahl.messenger.dc.AppStartupResult) r6     // Catch: java.lang.Exception -> L2c
            goto L73
        L65:
            ru.dahl.messenger.dc.AppStartupResult$Error r0 = new ru.dahl.messenger.dc.AppStartupResult$Error
            java.lang.String r6 = r6.getMessage()
            if (r6 != 0) goto L6f
            java.lang.String r6 = "Unknown error"
        L6f:
            r0.<init>(r6)
            r6 = r0
        L73:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.dahl.messenger.dc.DCRepository.fetchAndSaveDcs(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object fallbackToTelegramMode(kotlin.coroutines.Continuation<? super ru.dahl.messenger.dc.AppStartupResult> r5) throws java.lang.Throwable {
        /*
            r4 = this;
            boolean r0 = r5 instanceof ru.dahl.messenger.dc.DCRepository.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r5
            ru.dahl.messenger.dc.DCRepository$fallbackToTelegramMode$1 r0 = (ru.dahl.messenger.dc.DCRepository.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            ru.dahl.messenger.dc.DCRepository$fallbackToTelegramMode$1 r0 = new ru.dahl.messenger.dc.DCRepository$fallbackToTelegramMode$1
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.throwOnFailure(r5)
            goto L3d
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L31:
            kotlin.ResultKt.throwOnFailure(r5)
            r0.label = r3
            java.lang.Object r5 = r4.setDCVersion(r3, r0)
            if (r5 != r1) goto L3d
            return r1
        L3d:
            ru.dahl.messenger.dc.AppStartupResult$TelegramMode r5 = ru.dahl.messenger.dc.AppStartupResult.TelegramMode.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.dahl.messenger.dc.DCRepository.fallbackToTelegramMode(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
