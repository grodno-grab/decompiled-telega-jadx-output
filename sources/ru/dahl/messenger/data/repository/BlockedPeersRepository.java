package ru.dahl.messenger.data.repository;

import androidx.datastore.core.CorruptionException;
import androidx.datastore.core.DataStore;
import androidx.datastore.core.DataStoreFactory;
import androidx.datastore.core.handlers.ReplaceFileCorruptionHandler;
import com.google.protobuf.GeneratedMessageLite;
import io.github.aakira.napier.Napier;
import j$.time.Instant;
import j$.time.temporal.ChronoUnit;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import ru.dahl.messenger.DahlInitializer;
import ru.dahl.messenger.bridge.ITelegramBridge;
import ru.dahl.messenger.data.entity.BlockedPeers;
import ru.dahl.messenger.data.serializer.BlockedPeersSerializer;

/* JADX INFO: compiled from: BlockedPeersRepository.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class BlockedPeersRepository {
    private static final int PAGE_SIZE = 100;
    private final StateFlow blockedPeers;
    private final ITelegramBridge bridge;
    private final DataStore dataStore;
    private final AtomicBoolean loading;
    private final CoroutineScope scope;
    private final long selfId;
    public static final Companion Companion = new Companion(null);
    private static final ConcurrentHashMap<Long, BlockedPeersRepository> instances = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: ru.dahl.messenger.data.repository.BlockedPeersRepository$isBlocked$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BlockedPeersRepository.kt */
    @DebugMetadata(c = "ru.dahl.messenger.data.repository.BlockedPeersRepository", f = "BlockedPeersRepository.kt", l = {81}, m = "isBlocked")
    static final class C08111 extends ContinuationImpl {
        long J$0;
        int label;
        /* synthetic */ Object result;

        C08111(Continuation<? super C08111> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BlockedPeersRepository.this.isBlocked(0L, this);
        }
    }

    public static final BlockedPeersRepository getInstance(long j) {
        return Companion.getInstance(j);
    }

    public BlockedPeersRepository(long j, ITelegramBridge bridge) {
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        this.selfId = j;
        this.bridge = bridge;
        CoroutineScope CoroutineScope = CoroutineScopeKt.CoroutineScope(Dispatchers.getMain().plus(SupervisorKt.SupervisorJob$default(null, 1, null)));
        this.scope = CoroutineScope;
        this.loading = new AtomicBoolean(false);
        DataStore dataStoreCreate$default = DataStoreFactory.create$default(DataStoreFactory.INSTANCE, BlockedPeersSerializer.INSTANCE, new ReplaceFileCorruptionHandler(new Function1() { // from class: ru.dahl.messenger.data.repository.BlockedPeersRepository$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BlockedPeersRepository.dataStore$lambda$0((CorruptionException) obj);
            }
        }), null, null, new Function0() { // from class: ru.dahl.messenger.data.repository.BlockedPeersRepository$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BlockedPeersRepository.dataStore$lambda$1(this.f$0);
            }
        }, 12, null);
        this.dataStore = dataStoreCreate$default;
        final Flow flowM891catch = FlowKt.m891catch(dataStoreCreate$default.getData(), new BlockedPeersRepository$blockedPeers$1(null));
        this.blockedPeers = FlowKt.stateIn(new Flow() { // from class: ru.dahl.messenger.data.repository.BlockedPeersRepository$special$$inlined$map$1

            /* JADX INFO: renamed from: ru.dahl.messenger.data.repository.BlockedPeersRepository$special$$inlined$map$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: Emitters.kt */
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                /* JADX INFO: renamed from: ru.dahl.messenger.data.repository.BlockedPeersRepository$special$$inlined$map$1$2$1, reason: invalid class name */
                @DebugMetadata(c = "ru.dahl.messenger.data.repository.BlockedPeersRepository$special$$inlined$map$1$2", f = "BlockedPeersRepository.kt", l = {50}, m = "emit")
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.$this_unsafeFlow = flowCollector;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) throws java.lang.Throwable {
                    /*
                        r4 = this;
                        boolean r0 = r6 instanceof ru.dahl.messenger.data.repository.BlockedPeersRepository$special$$inlined$map$1.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r6
                        ru.dahl.messenger.data.repository.BlockedPeersRepository$special$$inlined$map$1$2$1 r0 = (ru.dahl.messenger.data.repository.BlockedPeersRepository$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        ru.dahl.messenger.data.repository.BlockedPeersRepository$special$$inlined$map$1$2$1 r0 = new ru.dahl.messenger.data.repository.BlockedPeersRepository$special$$inlined$map$1$2$1
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.result
                        java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.throwOnFailure(r6)
                        goto L50
                    L29:
                        java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                        java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                        r5.<init>(r6)
                        throw r5
                    L31:
                        kotlin.ResultKt.throwOnFailure(r6)
                        kotlinx.coroutines.flow.FlowCollector r6 = r4.$this_unsafeFlow
                        ru.dahl.messenger.data.entity.BlockedPeers r5 = (ru.dahl.messenger.data.entity.BlockedPeers) r5
                        java.util.List r5 = r5.getIdList()
                        java.lang.String r2 = "getIdList(...)"
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r2)
                        java.lang.Iterable r5 = (java.lang.Iterable) r5
                        java.util.Set r5 = kotlin.collections.CollectionsKt.toSet(r5)
                        r0.label = r3
                        java.lang.Object r5 = r6.emit(r5, r0)
                        if (r5 != r1) goto L50
                        return r1
                    L50:
                        kotlin.Unit r5 = kotlin.Unit.INSTANCE
                        return r5
                    */
                    throw new UnsupportedOperationException("Method not decompiled: ru.dahl.messenger.data.repository.BlockedPeersRepository$special$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector flowCollector, Continuation continuation) {
                Object objCollect = flowM891catch.collect(new AnonymousClass2(flowCollector), continuation);
                return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
            }
        }, CoroutineScope, SharingStarted.Companion.getEagerly(), null);
    }

    /* JADX INFO: compiled from: BlockedPeersRepository.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final BlockedPeersRepository getInstance(long j) {
            Object objPutIfAbsent;
            ConcurrentHashMap concurrentHashMap = BlockedPeersRepository.instances;
            Long lValueOf = Long.valueOf(j);
            Object blockedPeersRepository = concurrentHashMap.get(lValueOf);
            if (blockedPeersRepository == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(lValueOf, (blockedPeersRepository = new BlockedPeersRepository(j, DahlInitializer.INSTANCE.getBridge())))) != null) {
                blockedPeersRepository = objPutIfAbsent;
            }
            Intrinsics.checkNotNullExpressionValue(blockedPeersRepository, "getOrPut(...)");
            return (BlockedPeersRepository) blockedPeersRepository;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final File dataStore$lambda$1(BlockedPeersRepository blockedPeersRepository) {
        return new File(blockedPeersRepository.bridge.getApplicationContext().getFilesDir(), "datastore/blocked_peers_" + blockedPeersRepository.selfId + ".pb");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BlockedPeers dataStore$lambda$0(CorruptionException it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Napier.w$default(Napier.INSTANCE, "DataStore corrupted, replacing with default", null, null, 6, null);
        BlockedPeers defaultInstance = BlockedPeers.getDefaultInstance();
        Intrinsics.checkNotNullExpressionValue(defaultInstance, "getDefaultInstance(...)");
        return defaultInstance;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object isBlocked(long r5, kotlin.coroutines.Continuation<? super java.lang.Boolean> r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof ru.dahl.messenger.data.repository.BlockedPeersRepository.C08111
            if (r0 == 0) goto L13
            r0 = r7
            ru.dahl.messenger.data.repository.BlockedPeersRepository$isBlocked$1 r0 = (ru.dahl.messenger.data.repository.BlockedPeersRepository.C08111) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            ru.dahl.messenger.data.repository.BlockedPeersRepository$isBlocked$1 r0 = new ru.dahl.messenger.data.repository.BlockedPeersRepository$isBlocked$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            long r5 = r0.J$0
            kotlin.ResultKt.throwOnFailure(r7)
            goto L5e
        L2b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L33:
            kotlin.ResultKt.throwOnFailure(r7)
            kotlinx.coroutines.flow.StateFlow r7 = r4.blockedPeers
            java.lang.Object r7 = r7.getValue()
            java.util.Set r7 = (java.util.Set) r7
            if (r7 == 0) goto L4d
            java.lang.Long r5 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r5)
            boolean r5 = r7.contains(r5)
            java.lang.Boolean r5 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r5)
            return r5
        L4d:
            kotlinx.coroutines.flow.StateFlow r7 = r4.blockedPeers
            kotlinx.coroutines.flow.Flow r7 = kotlinx.coroutines.flow.FlowKt.filterNotNull(r7)
            r0.J$0 = r5
            r0.label = r3
            java.lang.Object r7 = kotlinx.coroutines.flow.FlowKt.first(r7, r0)
            if (r7 != r1) goto L5e
            return r1
        L5e:
            java.util.Set r7 = (java.util.Set) r7
            java.lang.Long r5 = kotlin.coroutines.jvm.internal.Boxing.boxLong(r5)
            boolean r5 = r7.contains(r5)
            java.lang.Boolean r5 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.dahl.messenger.data.repository.BlockedPeersRepository.isBlocked(long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: ru.dahl.messenger.data.repository.BlockedPeersRepository$update$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BlockedPeersRepository.kt */
    @DebugMetadata(c = "ru.dahl.messenger.data.repository.BlockedPeersRepository$update$1", f = "BlockedPeersRepository.kt", l = {90}, m = "invokeSuspend")
    static final class C08141 extends SuspendLambda implements Function2 {
        int label;

        C08141(Continuation<? super C08141> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BlockedPeersRepository.this.new C08141(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C08141) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (!BlockedPeersRepository.this.loading.get()) {
                    Flow data = BlockedPeersRepository.this.dataStore.getData();
                    this.label = 1;
                    obj = FlowKt.firstOrNull(data, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    return Unit.INSTANCE;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            BlockedPeers blockedPeers = (BlockedPeers) obj;
            if (!Instant.now().isBefore(Instant.ofEpochMilli(blockedPeers != null ? blockedPeers.getDate() : 0L).b(1L, ChronoUnit.DAYS))) {
                BlockedPeersRepository.this.loading.set(true);
                BlockedPeersRepository.loadBlockedPeers$default(BlockedPeersRepository.this, null, false, 3, null);
                return Unit.INSTANCE;
            }
            return Unit.INSTANCE;
        }
    }

    public final void update() {
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C08141(null), 3, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void loadBlockedPeers$default(BlockedPeersRepository blockedPeersRepository, List list, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            list = CollectionsKt.emptyList();
        }
        if ((i & 2) != 0) {
            z = false;
        }
        blockedPeersRepository.loadBlockedPeers(list, z);
    }

    private final void loadBlockedPeers(final List<Long> list, final boolean z) {
        this.bridge.loadBlockedPeers(this.selfId, list.size(), 100, new Function1() { // from class: ru.dahl.messenger.data.repository.BlockedPeersRepository$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BlockedPeersRepository.loadBlockedPeers$lambda$4(this.f$0, list, (List) obj);
            }
        }, new Function0() { // from class: ru.dahl.messenger.data.repository.BlockedPeersRepository$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BlockedPeersRepository.loadBlockedPeers$lambda$5(z, this, list);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit loadBlockedPeers$lambda$4(BlockedPeersRepository blockedPeersRepository, List list, List ids) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        if (ids.size() >= 100) {
            blockedPeersRepository.loadBlockedPeers(CollectionsKt.plus((Collection) list, (Iterable) ids), false);
        } else {
            blockedPeersRepository.loading.set(false);
            blockedPeersRepository.save(CollectionsKt.plus((Collection) list, (Iterable) ids));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit loadBlockedPeers$lambda$5(boolean z, BlockedPeersRepository blockedPeersRepository, List list) {
        if (!z) {
            blockedPeersRepository.loadBlockedPeers(list, true);
        } else {
            blockedPeersRepository.loading.set(false);
            Napier.w$default(Napier.INSTANCE, "Error, loadBlockedPeers.", null, null, 6, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: ru.dahl.messenger.data.repository.BlockedPeersRepository$save$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BlockedPeersRepository.kt */
    @DebugMetadata(c = "ru.dahl.messenger.data.repository.BlockedPeersRepository$save$1", f = "BlockedPeersRepository.kt", l = {128}, m = "invokeSuspend")
    static final class C08131 extends SuspendLambda implements Function2 {
        final /* synthetic */ List<Long> $peers;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08131(List<Long> list, Continuation<? super C08131> continuation) {
            super(2, continuation);
            this.$peers = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BlockedPeersRepository.this.new C08131(this.$peers, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C08131) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    DataStore dataStore = BlockedPeersRepository.this.dataStore;
                    C00581 c00581 = new C00581(this.$peers, null);
                    this.label = 1;
                    if (dataStore.updateData(c00581, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
            } catch (Throwable th) {
                Napier.w$default(Napier.INSTANCE, "Saving blocked peers error.", th, null, 4, null);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: ru.dahl.messenger.data.repository.BlockedPeersRepository$save$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: BlockedPeersRepository.kt */
        @DebugMetadata(c = "ru.dahl.messenger.data.repository.BlockedPeersRepository$save$1$1", f = "BlockedPeersRepository.kt", l = {}, m = "invokeSuspend")
        static final class C00581 extends SuspendLambda implements Function2 {
            final /* synthetic */ List<Long> $peers;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00581(List<Long> list, Continuation<? super C00581> continuation) {
                super(2, continuation);
                this.$peers = list;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00581(this.$peers, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(BlockedPeers blockedPeers, Continuation<? super BlockedPeers> continuation) {
                return ((C00581) create(blockedPeers, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Throwable {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                GeneratedMessageLite generatedMessageLiteM806build = BlockedPeers.newBuilder().addAllId(this.$peers).setDate(Instant.now().toEpochMilli()).m806build();
                Intrinsics.checkNotNullExpressionValue(generatedMessageLiteM806build, "build(...)");
                return generatedMessageLiteM806build;
            }
        }
    }

    private final void save(List<Long> list) {
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C08131(list, null), 3, null);
    }

    /* JADX INFO: renamed from: ru.dahl.messenger.data.repository.BlockedPeersRepository$addBlockedPeers$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BlockedPeersRepository.kt */
    @DebugMetadata(c = "ru.dahl.messenger.data.repository.BlockedPeersRepository$addBlockedPeers$1", f = "BlockedPeersRepository.kt", l = {143}, m = "invokeSuspend")
    static final class C08101 extends SuspendLambda implements Function2 {
        final /* synthetic */ List<Long> $ids;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08101(List<Long> list, Continuation<? super C08101> continuation) {
            super(2, continuation);
            this.$ids = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BlockedPeersRepository.this.new C08101(this.$ids, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C08101) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    DataStore dataStore = BlockedPeersRepository.this.dataStore;
                    C00561 c00561 = new C00561(this.$ids, null);
                    this.label = 1;
                    if (dataStore.updateData(c00561, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
            } catch (Throwable th) {
                Napier.w$default(Napier.INSTANCE, "Adding blocked peer error.", th, null, 4, null);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: ru.dahl.messenger.data.repository.BlockedPeersRepository$addBlockedPeers$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: BlockedPeersRepository.kt */
        @DebugMetadata(c = "ru.dahl.messenger.data.repository.BlockedPeersRepository$addBlockedPeers$1$1", f = "BlockedPeersRepository.kt", l = {}, m = "invokeSuspend")
        static final class C00561 extends SuspendLambda implements Function2 {
            final /* synthetic */ List<Long> $ids;
            /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00561(List<Long> list, Continuation<? super C00561> continuation) {
                super(2, continuation);
                this.$ids = list;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C00561 c00561 = new C00561(this.$ids, continuation);
                c00561.L$0 = obj;
                return c00561;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(BlockedPeers blockedPeers, Continuation<? super BlockedPeers> continuation) {
                return ((C00561) create(blockedPeers, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Throwable {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                BlockedPeers blockedPeers = (BlockedPeers) this.L$0;
                List<Long> idList = blockedPeers.getIdList();
                Intrinsics.checkNotNullExpressionValue(idList, "getIdList(...)");
                Set mutableSet = CollectionsKt.toMutableSet(idList);
                mutableSet.addAll(this.$ids);
                GeneratedMessageLite generatedMessageLiteM806build = ((BlockedPeers.Builder) blockedPeers.toBuilder()).clearId().addAllId(mutableSet).m806build();
                Intrinsics.checkNotNullExpressionValue(generatedMessageLiteM806build, "build(...)");
                return generatedMessageLiteM806build;
            }
        }
    }

    public final void addBlockedPeers(List<Long> ids) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C08101(ids, null), 3, null);
    }

    /* JADX INFO: renamed from: ru.dahl.messenger.data.repository.BlockedPeersRepository$addBlockedPeer$1, reason: invalid class name */
    /* JADX INFO: compiled from: BlockedPeersRepository.kt */
    @DebugMetadata(c = "ru.dahl.messenger.data.repository.BlockedPeersRepository$addBlockedPeer$1", f = "BlockedPeersRepository.kt", l = {161}, m = "invokeSuspend")
    static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ long $id;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(long j, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$id = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BlockedPeersRepository.this.new AnonymousClass1(this.$id, continuation);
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
                    DataStore dataStore = BlockedPeersRepository.this.dataStore;
                    C00551 c00551 = new C00551(this.$id, null);
                    this.label = 1;
                    if (dataStore.updateData(c00551, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
            } catch (Throwable th) {
                Napier.w$default(Napier.INSTANCE, "Adding blocked peer error.", th, null, 4, null);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: ru.dahl.messenger.data.repository.BlockedPeersRepository$addBlockedPeer$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: BlockedPeersRepository.kt */
        @DebugMetadata(c = "ru.dahl.messenger.data.repository.BlockedPeersRepository$addBlockedPeer$1$1", f = "BlockedPeersRepository.kt", l = {}, m = "invokeSuspend")
        static final class C00551 extends SuspendLambda implements Function2 {
            final /* synthetic */ long $id;
            /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00551(long j, Continuation<? super C00551> continuation) {
                super(2, continuation);
                this.$id = j;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C00551 c00551 = new C00551(this.$id, continuation);
                c00551.L$0 = obj;
                return c00551;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(BlockedPeers blockedPeers, Continuation<? super BlockedPeers> continuation) {
                return ((C00551) create(blockedPeers, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Throwable {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                GeneratedMessageLite generatedMessageLiteM806build = ((BlockedPeers.Builder) ((BlockedPeers) this.L$0).toBuilder()).addId(this.$id).m806build();
                Intrinsics.checkNotNullExpressionValue(generatedMessageLiteM806build, "build(...)");
                return generatedMessageLiteM806build;
            }
        }
    }

    public final void addBlockedPeer(long j) {
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new AnonymousClass1(j, null), 3, null);
    }

    /* JADX INFO: renamed from: ru.dahl.messenger.data.repository.BlockedPeersRepository$removeBlockedPeer$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BlockedPeersRepository.kt */
    @DebugMetadata(c = "ru.dahl.messenger.data.repository.BlockedPeersRepository$removeBlockedPeer$1", f = "BlockedPeersRepository.kt", l = {176}, m = "invokeSuspend")
    static final class C08121 extends SuspendLambda implements Function2 {
        final /* synthetic */ long $id;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08121(long j, Continuation<? super C08121> continuation) {
            super(2, continuation);
            this.$id = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BlockedPeersRepository.this.new C08121(this.$id, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C08121) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    DataStore dataStore = BlockedPeersRepository.this.dataStore;
                    C00571 c00571 = new C00571(this.$id, null);
                    this.label = 1;
                    if (dataStore.updateData(c00571, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
            } catch (Throwable th) {
                Napier.w$default(Napier.INSTANCE, "Removing blocked peer error.", th, null, 4, null);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: ru.dahl.messenger.data.repository.BlockedPeersRepository$removeBlockedPeer$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: BlockedPeersRepository.kt */
        @DebugMetadata(c = "ru.dahl.messenger.data.repository.BlockedPeersRepository$removeBlockedPeer$1$1", f = "BlockedPeersRepository.kt", l = {}, m = "invokeSuspend")
        static final class C00571 extends SuspendLambda implements Function2 {
            final /* synthetic */ long $id;
            /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00571(long j, Continuation<? super C00571> continuation) {
                super(2, continuation);
                this.$id = j;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C00571 c00571 = new C00571(this.$id, continuation);
                c00571.L$0 = obj;
                return c00571;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(BlockedPeers blockedPeers, Continuation<? super BlockedPeers> continuation) {
                return ((C00571) create(blockedPeers, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Throwable {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                BlockedPeers blockedPeers = (BlockedPeers) this.L$0;
                List<Long> idList = blockedPeers.getIdList();
                Intrinsics.checkNotNullExpressionValue(idList, "getIdList(...)");
                long j = this.$id;
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : idList) {
                    Long l = (Long) obj2;
                    if (l == null || l.longValue() != j) {
                        arrayList.add(obj2);
                    }
                }
                GeneratedMessageLite generatedMessageLiteM806build = ((BlockedPeers.Builder) blockedPeers.toBuilder()).clearId().addAllId(arrayList).m806build();
                Intrinsics.checkNotNullExpressionValue(generatedMessageLiteM806build, "build(...)");
                return generatedMessageLiteM806build;
            }
        }
    }

    public final void removeBlockedPeer(long j) {
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new C08121(j, null), 3, null);
    }
}
