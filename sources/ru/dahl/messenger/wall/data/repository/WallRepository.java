package ru.dahl.messenger.wall.data.repository;

import androidx.datastore.core.CorruptionException;
import androidx.datastore.core.DataStore;
import androidx.datastore.core.DataStoreFactory;
import androidx.datastore.core.handlers.ReplaceFileCorruptionHandler;
import com.google.protobuf.GeneratedMessageLite;
import io.github.aakira.napier.Napier;
import j$.time.Instant;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import ru.dahl.messenger.DahlInitializer;
import ru.dahl.messenger.bridge.IDahlDialog;
import ru.dahl.messenger.bridge.ITelegramBridge;
import ru.dahl.messenger.utils.Tracker;
import ru.dahl.messenger.wall.data.entity.Post;
import ru.dahl.messenger.wall.data.entity.PostsList;
import ru.dahl.messenger.wall.data.serializer.PostsListSerializer;

/* JADX INFO: compiled from: WallRepository.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class WallRepository {
    public static final String KEY_ARCHIVED_CHANNELS = "wall_show_archived_channels";
    public static final String KEY_EXCLUDED_CHANNELS = "wall_excluded_channels";
    private static final String KEY_POSITION_TIME = "wall_position_time";
    public static final String KEY_SHOW_IN_CHATS = "wall_show_in_chats";
    private static final int MAX_SIZE = 10000;
    public static final int STABLE_ID = 99999;
    private final MutableSharedFlow _channelsChanged;
    private final ITelegramBridge bridge;
    private final SharedFlow channelsChanged;
    private final DataStore dataStore;
    private final long userId;
    public static final Companion Companion = new Companion(null);
    private static final ConcurrentHashMap<Long, WallRepository> instances = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: ru.dahl.messenger.wall.data.repository.WallRepository$getPosts$1, reason: invalid class name */
    /* JADX INFO: compiled from: WallRepository.kt */
    @DebugMetadata(c = "ru.dahl.messenger.wall.data.repository.WallRepository", f = "WallRepository.kt", l = {160, 163, 179}, m = "getPosts")
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WallRepository.this.getPosts(this);
        }
    }

    /* JADX INFO: renamed from: ru.dahl.messenger.wall.data.repository.WallRepository$savePosts$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WallRepository.kt */
    @DebugMetadata(c = "ru.dahl.messenger.wall.data.repository.WallRepository", f = "WallRepository.kt", l = {141}, m = "savePosts")
    static final class C08401 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C08401(Continuation<? super C08401> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WallRepository.this.savePosts(null, false, this);
        }
    }

    public static final WallRepository currentInstance() {
        return Companion.currentInstance();
    }

    public static final WallRepository getInstance(long j) {
        return Companion.getInstance(j);
    }

    public WallRepository(ITelegramBridge bridge, long j) {
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        this.bridge = bridge;
        this.userId = j;
        MutableSharedFlow mutableSharedFlowMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(1, 0, null, 6, null);
        this._channelsChanged = mutableSharedFlowMutableSharedFlow$default;
        String str = (String) bridge.getSetting(KEY_EXCLUDED_CHANNELS, "");
        if (!StringsKt.isBlank(str)) {
            bridge.applySettingsChange(KEY_EXCLUDED_CHANNELS, str, false);
        }
        this.dataStore = DataStoreFactory.create$default(DataStoreFactory.INSTANCE, PostsListSerializer.INSTANCE, new ReplaceFileCorruptionHandler(new Function1() { // from class: ru.dahl.messenger.wall.data.repository.WallRepository$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WallRepository._init_$lambda$0((CorruptionException) obj);
            }
        }), null, null, new Function0() { // from class: ru.dahl.messenger.wall.data.repository.WallRepository$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return WallRepository._init_$lambda$1(this.f$0);
            }
        }, 12, null);
        this.channelsChanged = FlowKt.asSharedFlow(mutableSharedFlowMutableSharedFlow$default);
    }

    /* JADX INFO: compiled from: WallRepository.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final WallRepository currentInstance() {
            return getInstance(DahlInitializer.INSTANCE.getBridge().getCurrentUserId());
        }

        public final WallRepository getInstance(long j) {
            Object objPutIfAbsent;
            ConcurrentHashMap concurrentHashMap = WallRepository.instances;
            Long lValueOf = Long.valueOf(j);
            Object wallRepository = concurrentHashMap.get(lValueOf);
            if (wallRepository == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(lValueOf, (wallRepository = new WallRepository(DahlInitializer.INSTANCE.getBridge(), j)))) != null) {
                wallRepository = objPutIfAbsent;
            }
            Intrinsics.checkNotNullExpressionValue(wallRepository, "getOrPut(...)");
            return (WallRepository) wallRepository;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final File _init_$lambda$1(WallRepository wallRepository) {
        return new File(wallRepository.bridge.getApplicationContext().getFilesDir(), "datastore/wall_posts_" + wallRepository.userId + ".pb");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PostsList _init_$lambda$0(CorruptionException it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Napier.w$default(Napier.INSTANCE, "DataStore corrupted, replacing with default", null, null, 6, null);
        PostsList defaultInstance = PostsList.getDefaultInstance();
        Intrinsics.checkNotNullExpressionValue(defaultInstance, "getDefaultInstance(...)");
        return defaultInstance;
    }

    public final SharedFlow getChannelsChanged() {
        return this.channelsChanged;
    }

    public final List<IDahlDialog> getWallChannels() {
        List<IDahlDialog> channels = this.bridge.getChannels();
        boolean archivedChannels = getArchivedChannels();
        List<Long> excludedChannels = getExcludedChannels();
        if (archivedChannels && excludedChannels.isEmpty()) {
            return channels;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : channels) {
            IDahlDialog iDahlDialog = (IDahlDialog) obj;
            if (iDahlDialog.getFolderId() != 1 || archivedChannels) {
                if (!excludedChannels.contains(Long.valueOf(iDahlDialog.getId()))) {
                    arrayList.add(obj);
                }
            }
        }
        return arrayList;
    }

    public final List<IDahlDialog> getUnreadWallChannels() {
        boolean archivedChannels = getArchivedChannels();
        List<Long> excludedChannels = getExcludedChannels();
        List<IDahlDialog> channels = this.bridge.getChannels();
        ArrayList arrayList = new ArrayList();
        for (Object obj : channels) {
            IDahlDialog iDahlDialog = (IDahlDialog) obj;
            if (iDahlDialog.getUnreadCount() > 0 && (iDahlDialog.getFolderId() != 1 || archivedChannels)) {
                if (!excludedChannels.contains(Long.valueOf(iDahlDialog.getId()))) {
                    arrayList.add(obj);
                }
            }
        }
        return arrayList;
    }

    public final boolean getArchivedChannels() {
        return ((Boolean) this.bridge.getSetting(KEY_ARCHIVED_CHANNELS, Boolean.TRUE)).booleanValue();
    }

    public final void setArchivedChannels(boolean z) {
        ITelegramBridge.DefaultImpls.applySettingsChange$default(this.bridge, KEY_ARCHIVED_CHANNELS, Boolean.valueOf(z), false, 4, null);
        this._channelsChanged.tryEmit(Long.valueOf(Instant.now().toEpochMilli()));
    }

    public final boolean getShowInChats() {
        return ((Boolean) this.bridge.getSetting(KEY_SHOW_IN_CHATS, Boolean.TRUE)).booleanValue() && this.bridge.getFeatureManager().isWallEnabled();
    }

    public final void setShowInChats(boolean z) {
        Tracker.trackEvent(z ? Tracker.EVENT_ENABLE_CHATS_WALL : Tracker.EVENT_DISABLE_CHATS_WALL);
        ITelegramBridge.DefaultImpls.applySettingsChange$default(this.bridge, KEY_SHOW_IN_CHATS, Boolean.valueOf(z), false, 4, null);
    }

    public final List<Long> getExcludedChannels() {
        List listSplit$default = StringsKt.split$default((CharSequence) this.bridge.getSetting(KEY_EXCLUDED_CHANNELS, ""), new String[]{";"}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList();
        Iterator it = listSplit$default.iterator();
        while (it.hasNext()) {
            Long longOrNull = StringsKt.toLongOrNull((String) it.next());
            if (longOrNull != null) {
                arrayList.add(longOrNull);
            }
        }
        return arrayList;
    }

    public final void setExcludedChannels(List<Long> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        ITelegramBridge.DefaultImpls.applySettingsChange$default(this.bridge, KEY_EXCLUDED_CHANNELS, CollectionsKt.joinToString$default(value, ";", null, null, 0, null, null, 62, null), false, 4, null);
        this._channelsChanged.tryEmit(Long.valueOf(Instant.now().toEpochMilli()));
    }

    public final int getUnreadCount() {
        Iterator<T> it = getUnreadWallChannels().iterator();
        int unreadCount = 0;
        while (it.hasNext()) {
            unreadCount += ((IDahlDialog) it.next()).getUnreadCount();
        }
        return unreadCount;
    }

    public final void excludeChannel(long j) {
        setExcludedChannels(CollectionsKt.plus(getExcludedChannels(), Long.valueOf(-j)));
    }

    public final void leaveChannel(long j) {
        this.bridge.leaveChat(j);
    }

    public final long getLastDate() {
        return ((Number) this.bridge.getSetting(KEY_POSITION_TIME, 0L)).longValue();
    }

    public final void setLastDate(long j) {
        this.bridge.applySettingsChange(KEY_POSITION_TIME, Long.valueOf(j), false);
    }

    public static /* synthetic */ Object savePosts$default(WallRepository wallRepository, List list, boolean z, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return wallRepository.savePosts(list, z, continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object savePosts(java.util.List<ru.dahl.messenger.wall.data.entity.Post> r7, boolean r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) throws java.lang.Throwable {
        /*
            r6 = this;
            boolean r0 = r9 instanceof ru.dahl.messenger.wall.data.repository.WallRepository.C08401
            if (r0 == 0) goto L13
            r0 = r9
            ru.dahl.messenger.wall.data.repository.WallRepository$savePosts$1 r0 = (ru.dahl.messenger.wall.data.repository.WallRepository.C08401) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            ru.dahl.messenger.wall.data.repository.WallRepository$savePosts$1 r0 = new ru.dahl.messenger.wall.data.repository.WallRepository$savePosts$1
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Exception -> L29
            goto L52
        L29:
            r7 = move-exception
            r2 = r7
            goto L48
        L2c:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L34:
            kotlin.ResultKt.throwOnFailure(r9)
            androidx.datastore.core.DataStore r9 = r6.dataStore     // Catch: java.lang.Exception -> L29
            ru.dahl.messenger.wall.data.repository.WallRepository$savePosts$2 r2 = new ru.dahl.messenger.wall.data.repository.WallRepository$savePosts$2     // Catch: java.lang.Exception -> L29
            r4 = 0
            r2.<init>(r8, r7, r4)     // Catch: java.lang.Exception -> L29
            r0.label = r3     // Catch: java.lang.Exception -> L29
            java.lang.Object r7 = r9.updateData(r2, r0)     // Catch: java.lang.Exception -> L29
            if (r7 != r1) goto L52
            return r1
        L48:
            io.github.aakira.napier.Napier r0 = io.github.aakira.napier.Napier.INSTANCE
            r4 = 4
            r5 = 0
            java.lang.String r1 = "Save posts error"
            r3 = 0
            io.github.aakira.napier.Napier.w$default(r0, r1, r2, r3, r4, r5)
        L52:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.dahl.messenger.wall.data.repository.WallRepository.savePosts(java.util.List, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: ru.dahl.messenger.wall.data.repository.WallRepository$savePosts$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WallRepository.kt */
    @DebugMetadata(c = "ru.dahl.messenger.wall.data.repository.WallRepository$savePosts$2", f = "WallRepository.kt", l = {}, m = "invokeSuspend")
    static final class C08412 extends SuspendLambda implements Function2 {
        final /* synthetic */ List<Post> $posts;
        final /* synthetic */ boolean $replace;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08412(boolean z, List<Post> list, Continuation<? super C08412> continuation) {
            super(2, continuation);
            this.$replace = z;
            this.$posts = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C08412 c08412 = new C08412(this.$replace, this.$posts, continuation);
            c08412.L$0 = obj;
            return c08412;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(PostsList postsList, Continuation<? super PostsList> continuation) {
            return ((C08412) create(postsList, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            List<Post> listDistinct;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            PostsList postsList = (PostsList) this.L$0;
            if (this.$replace) {
                listDistinct = this.$posts;
            } else {
                List<Post> postList = postsList.getPostList();
                Intrinsics.checkNotNullExpressionValue(postList, "getPostList(...)");
                listDistinct = CollectionsKt.distinct(CollectionsKt.plus((Collection) postList, (Iterable) this.$posts));
            }
            if (listDistinct.size() > 10000) {
                listDistinct = CollectionsKt.takeLast(listDistinct, 10000);
            }
            GeneratedMessageLite generatedMessageLiteM806build = PostsList.newBuilder().addAllPost(listDistinct).m806build();
            Intrinsics.checkNotNullExpressionValue(generatedMessageLiteM806build, "build(...)");
            return generatedMessageLiteM806build;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00ed A[Catch: Exception -> 0x003c, TryCatch #0 {Exception -> 0x003c, blocks: (B:14:0x0037, B:42:0x0109, B:21:0x0058, B:35:0x00da, B:37:0x00ed, B:24:0x006a, B:31:0x008f, B:27:0x0073), top: B:46:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getPosts(kotlin.coroutines.Continuation<? super kotlin.Pair> r18) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 293
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.dahl.messenger.wall.data.repository.WallRepository.getPosts(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: ru.dahl.messenger.wall.data.repository.WallRepository$getPosts$2, reason: invalid class name */
    /* JADX INFO: compiled from: WallRepository.kt */
    @DebugMetadata(c = "ru.dahl.messenger.wall.data.repository.WallRepository$getPosts$2", f = "WallRepository.kt", l = {}, m = "invokeSuspend")
    static final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ ArrayList<Post> $append;
        final /* synthetic */ Ref$ObjectRef $posts;
        final /* synthetic */ ArrayList<Post> $prepend;
        int label;
        final /* synthetic */ WallRepository this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Ref$ObjectRef ref$ObjectRef, WallRepository wallRepository, ArrayList<Post> arrayList, ArrayList<Post> arrayList2, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$posts = ref$ObjectRef;
            this.this$0 = wallRepository;
            this.$append = arrayList;
            this.$prepend = arrayList2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$posts, this.this$0, this.$append, this.$prepend, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Ref$ObjectRef ref$ObjectRef = this.$posts;
            Object element = ref$ObjectRef.element;
            Intrinsics.checkNotNullExpressionValue(element, "element");
            ref$ObjectRef.element = CollectionsKt.sortedWith((Iterable) element, new Comparator() { // from class: ru.dahl.messenger.wall.data.repository.WallRepository$getPosts$2$invokeSuspend$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return ComparisonsKt.compareValues(Integer.valueOf(((Post) t).getDate()), Integer.valueOf(((Post) t2).getDate()));
                }
            });
            int lastDate = (int) this.this$0.getLastDate();
            List<IDahlDialog> wallChannels = this.this$0.getWallChannels();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(wallChannels, 10));
            Iterator<T> it = wallChannels.iterator();
            while (it.hasNext()) {
                arrayList.add(Boxing.boxLong(((IDahlDialog) it.next()).getId()));
            }
            Set set = CollectionsKt.toSet(arrayList);
            for (Post post : (List) this.$posts.element) {
                if (set.contains(Boxing.boxLong(post.getChannelId()))) {
                    if (post.getDate() > lastDate) {
                        this.$append.add(post);
                    } else {
                        this.$prepend.add(post);
                    }
                }
            }
            return Unit.INSTANCE;
        }
    }

    public final void markRead() {
        for (IDahlDialog iDahlDialog : getUnreadWallChannels()) {
            this.bridge.markDialogAsRead(iDahlDialog.getId(), iDahlDialog.getTopMessageId(), 0, 0);
        }
    }
}
