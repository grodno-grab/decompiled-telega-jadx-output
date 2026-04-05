package ru.dahl.messenger.wall.ui;

import android.content.SharedPreferences;
import androidx.collection.LongSparseArray;
import androidx.collection.SparseArrayCompat;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import j$.time.Instant;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowKt;
import ru.dahl.messenger.bridge.IDahlDialog;
import ru.dahl.messenger.bridge.IDahlMessage;
import ru.dahl.messenger.bridge.ITelegramBridge;
import ru.dahl.messenger.data.entity.MessageId;
import ru.dahl.messenger.ui.mvvm.BaseViewModel;
import ru.dahl.messenger.utils.Tracker;
import ru.dahl.messenger.wall.data.entity.Post;
import ru.dahl.messenger.wall.data.repository.WallRepository;
import ru.dahl.messenger.wall.ui.WallViewModel;

/* JADX INFO: compiled from: WallViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class WallViewModel extends BaseViewModel<WallState> implements SharedPreferences.OnSharedPreferenceChangeListener {
    public static final Companion Companion = new Companion(null);
    private static final int LOAD_FORWARD = 1;
    private static final int LOAD_FROM_UNREAD = 2;
    private List<Post> appendCache;
    private Job appendJob;
    private LongSparseArray backwardCacheEndReached;
    private final ITelegramBridge bridge;
    private Job changesJob;
    private LongSparseArray channelsMessages;
    private final int classGuid;
    private LongSparseArray forwardCacheEndReached;
    private int loadIndex;
    private int maxDate;
    private LongSparseArray maxReadIndices;
    private final LongSparseArray messages;
    private final WallViewModel$messagesComparator$1 messagesComparator;
    private LongSparseArray messagesIds;
    private boolean needReload;
    private final int pageSize;
    private List<Post> prependCache;
    private Job prependJob;
    private final LongSparseArray prependMessages;
    private Job reloadJob;
    private final Map<Integer, Integer> waitingForLoad;

    public static final ViewModelProvider.Factory factory(int i, ITelegramBridge iTelegramBridge) {
        return Companion.factory(i, iTelegramBridge);
    }

    public final int getClassGuid() {
        return this.classGuid;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r2v14, types: [ru.dahl.messenger.wall.ui.WallViewModel$messagesComparator$1] */
    public WallViewModel(int i, ITelegramBridge bridge) {
        super(WallState.Companion.getEmpty());
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        this.classGuid = i;
        this.bridge = bridge;
        this.waitingForLoad = new LinkedHashMap();
        this.messages = new LongSparseArray();
        this.prependMessages = new LongSparseArray();
        this.channelsMessages = new LongSparseArray();
        this.forwardCacheEndReached = new LongSparseArray();
        this.backwardCacheEndReached = new LongSparseArray();
        this.messagesIds = new LongSparseArray();
        this.maxReadIndices = new LongSparseArray();
        this.prependCache = CollectionsKt.emptyList();
        this.appendCache = CollectionsKt.emptyList();
        int devicePerformanceClass = bridge.getDevicePerformanceClass();
        this.pageSize = devicePerformanceClass != 1 ? devicePerformanceClass != 2 ? 30 : 50 : 40;
        observeChannels();
        this.messagesComparator = new Comparator<IDahlMessage>() { // from class: ru.dahl.messenger.wall.ui.WallViewModel$messagesComparator$1
            @Override // java.util.Comparator
            public int compare(IDahlMessage o1, IDahlMessage o2) {
                Intrinsics.checkNotNullParameter(o1, "o1");
                Intrinsics.checkNotNullParameter(o2, "o2");
                int iCompare = Intrinsics.compare(o1.getDate(), o2.getDate());
                if (iCompare != 0) {
                    return iCompare;
                }
                int iCompare2 = Intrinsics.compare(o1.getGroupId(), o2.getGroupId());
                return iCompare2 != 0 ? iCompare2 : Intrinsics.compare(o1.getId(), o2.getId());
            }
        };
    }

    /* JADX INFO: compiled from: WallViewModel.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ViewModelProvider.Factory factory(final int i, final ITelegramBridge bridge) {
            Intrinsics.checkNotNullParameter(bridge, "bridge");
            return new ViewModelProvider.Factory() { // from class: ru.dahl.messenger.wall.ui.WallViewModel$Companion$factory$1
                @Override // androidx.lifecycle.ViewModelProvider.Factory
                public /* bridge */ /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
                    return super.create(cls, creationExtras);
                }

                @Override // androidx.lifecycle.ViewModelProvider.Factory
                public /* bridge */ /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
                    return super.create(kClass, creationExtras);
                }

                @Override // androidx.lifecycle.ViewModelProvider.Factory
                public <T extends ViewModel> T create(Class<T> modelClass) {
                    Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                    return new WallViewModel(i, bridge);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final WallRepository getWallRepository() {
        return WallRepository.Companion.currentInstance();
    }

    public final void onChangeAccountOrLogout() {
        this.needReload = true;
        reset();
        observeChannels();
    }

    public final void observeChannels() {
        Job job = this.changesJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, null, 1, null);
        }
        if (this.bridge.getCurrentUserId() != 0) {
            this.changesJob = FlowKt.launchIn(FlowKt.onEach(getWallRepository().getChannelsChanged(), new C08431(null)), ViewModelKt.getViewModelScope(this));
        }
    }

    /* JADX INFO: renamed from: ru.dahl.messenger.wall.ui.WallViewModel$observeChannels$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WallViewModel.kt */
    @DebugMetadata(c = "ru.dahl.messenger.wall.ui.WallViewModel$observeChannels$1", f = "WallViewModel.kt", l = {}, m = "invokeSuspend")
    static final class C08431 extends SuspendLambda implements Function2 {
        int label;

        C08431(Continuation<? super C08431> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WallViewModel.this.new C08431(continuation);
        }

        public final Object invoke(long j, Continuation<? super Unit> continuation) {
            return ((C08431) create(Long.valueOf(j), continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return invoke(((Number) obj).longValue(), (Continuation<? super Unit>) obj2);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                WallViewModel.this.needReload = true;
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final void onResume() {
        if (this.needReload) {
            reload();
            this.needReload = false;
        }
    }

    public final void leaveChannel(long j) {
        getWallRepository().leaveChannel(j);
        reload();
    }

    public final void excludeChannel(long j) {
        getWallRepository().excludeChannel(j);
        reload();
    }

    private final void reset() {
        Job job = this.reloadJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, null, 1, null);
        }
        Job job2 = this.prependJob;
        if (job2 != null) {
            Job.DefaultImpls.cancel$default(job2, null, 1, null);
        }
        Job job3 = this.appendJob;
        if (job3 != null) {
            Job.DefaultImpls.cancel$default(job3, null, 1, null);
        }
        this.messages.clear();
        this.prependMessages.clear();
        this.channelsMessages.clear();
        this.forwardCacheEndReached.clear();
        this.backwardCacheEndReached.clear();
        this.messagesIds.clear();
        this.maxReadIndices.clear();
        this.waitingForLoad.clear();
        this.maxDate = 0;
        this.prependCache = CollectionsKt.emptyList();
        this.appendCache = CollectionsKt.emptyList();
        this.loadIndex++;
        final Ref$IntRef ref$IntRef = new Ref$IntRef();
        Iterator<IDahlDialog> it = getWallRepository().getUnreadWallChannels().iterator();
        while (it.hasNext()) {
            ref$IntRef.element += it.next().getUnreadCount();
        }
        updateState(new Function1() { // from class: ru.dahl.messenger.wall.ui.WallViewModel$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WallViewModel.reset$lambda$0(ref$IntRef, (WallState) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WallState reset$lambda$0(Ref$IntRef ref$IntRef, WallState updateState) {
        Intrinsics.checkNotNullParameter(updateState, "$this$updateState");
        return WallState.copy$default(WallState.Companion.getLoading(), ref$IntRef.element, false, false, null, false, null, null, 126, null);
    }

    /* JADX INFO: renamed from: ru.dahl.messenger.wall.ui.WallViewModel$reload$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WallViewModel.kt */
    @DebugMetadata(c = "ru.dahl.messenger.wall.ui.WallViewModel$reload$1", f = "WallViewModel.kt", l = {151}, m = "invokeSuspend")
    static final class C08461 extends SuspendLambda implements Function2 {
        int label;

        C08461(Continuation<? super C08461> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WallViewModel.this.new C08461(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C08461) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                WallRepository wallRepository = WallViewModel.this.getWallRepository();
                this.label = 1;
                obj = wallRepository.getPosts(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Pair pair = (Pair) obj;
            List list = (List) pair.component1();
            List list2 = (List) pair.component2();
            if (list.isEmpty() && list2.isEmpty()) {
                WallViewModel.this.firstLoad();
                return Unit.INSTANCE;
            }
            WallViewModel.this.prependCache = CollectionsKt.asReversed(list);
            WallViewModel.this.appendCache = list2;
            WallViewModel.this.updateState(new Function1() { // from class: ru.dahl.messenger.wall.ui.WallViewModel$reload$1$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return WallViewModel.C08461.invokeSuspend$lambda$0((WallState) obj2);
                }
            });
            if (!WallViewModel.this.appendCache.isEmpty()) {
                WallViewModel.this.append(true);
            } else {
                WallViewModel.this.prepend();
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final WallState invokeSuspend$lambda$0(WallState wallState) {
            return WallState.copy$default(wallState, 0, false, false, null, false, null, null, 125, null);
        }
    }

    public final void reload() {
        reset();
        this.reloadJob = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C08461(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void firstLoad() {
        reset();
        this.loadIndex++;
        final Ref$IntRef ref$IntRef = new Ref$IntRef();
        List<IDahlDialog> unreadWallChannels = getWallRepository().getUnreadWallChannels();
        for (IDahlDialog iDahlDialog : unreadWallChannels) {
            ref$IntRef.element += iDahlDialog.getUnreadCount();
            this.bridge.loadMessages(iDahlDialog.getId(), this.pageSize, iDahlDialog.getReadInboxMaxId(), true, 0, this.classGuid, this.loadIndex, 2);
        }
        this.waitingForLoad.put(Integer.valueOf(this.loadIndex), Integer.valueOf(unreadWallChannels.size()));
        if (!unreadWallChannels.isEmpty()) {
            updateState(new Function1() { // from class: ru.dahl.messenger.wall.ui.WallViewModel$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return WallViewModel.firstLoad$lambda$1(ref$IntRef, (WallState) obj);
                }
            });
        } else {
            updateState(new Function1() { // from class: ru.dahl.messenger.wall.ui.WallViewModel$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return WallViewModel.firstLoad$lambda$2((WallState) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WallState firstLoad$lambda$1(Ref$IntRef ref$IntRef, WallState updateState) {
        Intrinsics.checkNotNullParameter(updateState, "$this$updateState");
        return WallState.copy$default(WallState.Companion.getLoading(), ref$IntRef.element, false, false, null, false, null, null, 126, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WallState firstLoad$lambda$2(WallState updateState) {
        Intrinsics.checkNotNullParameter(updateState, "$this$updateState");
        return WallState.Companion.getEmpty();
    }

    public final void prepend() {
        if (((WallState) getState().getValue()).getReloading() || ((WallState) getState().getValue()).getPrepending() || this.prependCache.isEmpty()) {
            return;
        }
        this.prependJob = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C08441(null), 3, null);
    }

    /* JADX INFO: renamed from: ru.dahl.messenger.wall.ui.WallViewModel$prepend$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WallViewModel.kt */
    @DebugMetadata(c = "ru.dahl.messenger.wall.ui.WallViewModel$prepend$1", f = "WallViewModel.kt", l = {208}, m = "invokeSuspend")
    static final class C08441 extends SuspendLambda implements Function2 {
        int label;

        C08441(Continuation<? super C08441> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WallViewModel.this.new C08441(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C08441) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                List<Post> listTake = CollectionsKt.take(WallViewModel.this.prependCache, WallViewModel.this.pageSize);
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listTake, 10));
                for (Post post : listTake) {
                    arrayList.add(new MessageId(post.getChannelId(), post.getPostId()));
                }
                WallViewModel wallViewModel = WallViewModel.this;
                wallViewModel.prependCache = CollectionsKt.drop(wallViewModel.prependCache, WallViewModel.this.pageSize);
                WallViewModel.this.updateState(new Function1() { // from class: ru.dahl.messenger.wall.ui.WallViewModel$prepend$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return WallViewModel.C08441.invokeSuspend$lambda$1((WallState) obj2);
                    }
                });
                ITelegramBridge iTelegramBridge = WallViewModel.this.bridge;
                this.label = 1;
                obj = iTelegramBridge.getMessages(arrayList, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            final List mutableList = CollectionsKt.toMutableList((Collection) CollectionsKt.sortedWith((Iterable) obj, WallViewModel.this.messagesComparator));
            if (WallViewModel.this.maxDate == 0) {
                WallViewModel wallViewModel2 = WallViewModel.this;
                IDahlMessage iDahlMessage = (IDahlMessage) CollectionsKt.lastOrNull(mutableList);
                wallViewModel2.maxDate = iDahlMessage != null ? iDahlMessage.getDate() : 0;
            }
            WallViewModel.this.process(mutableList);
            WallViewModel.this.updateState(new Function1() { // from class: ru.dahl.messenger.wall.ui.WallViewModel$prepend$1$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return WallViewModel.C08441.invokeSuspend$lambda$2(mutableList, (WallState) obj2);
                }
            });
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final WallState invokeSuspend$lambda$1(WallState wallState) {
            return WallState.copy$default(wallState, 0, false, false, null, true, null, null, 111, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final WallState invokeSuspend$lambda$2(List list, WallState wallState) {
            return WallState.copy$default(wallState, 0, false, false, null, false, new Event(new NewData(false, CollectionsKt.asReversedMutable(list), 1, null), false, 2, null), null, 79, null);
        }
    }

    public static /* synthetic */ void append$default(WallViewModel wallViewModel, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        wallViewModel.append(z);
    }

    public final void append(boolean z) {
        if (((WallState) getState().getValue()).getCanAppend()) {
            if (!this.appendCache.isEmpty()) {
                this.appendJob = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass1(z, null), 3, null);
                return;
            }
            List<IDahlDialog> unreadWallChannels = getWallRepository().getUnreadWallChannels();
            if (unreadWallChannels.isEmpty() && ((WallState) getState().getValue()).getUnreadCount() > 0) {
                onUnreadCounterChanged();
                return;
            }
            this.messages.clear();
            this.loadIndex++;
            int i = 0;
            for (IDahlDialog iDahlDialog : unreadWallChannels) {
                TreeSet treeSet = (TreeSet) this.messagesIds.get(iDahlDialog.getId());
                if (treeSet == null || true != treeSet.contains(Integer.valueOf(iDahlDialog.getTopMessageId()))) {
                    i++;
                    this.bridge.loadMessages(iDahlDialog.getId(), this.pageSize, iDahlDialog.getReadInboxMaxId(), !(((Boolean) this.forwardCacheEndReached.get(iDahlDialog.getId())) != null ? r6.booleanValue() : false), this.maxDate, this.classGuid, this.loadIndex, 1);
                }
            }
            this.waitingForLoad.put(Integer.valueOf(this.loadIndex), Integer.valueOf(i));
            if (i > 0) {
                updateState(new Function1() { // from class: ru.dahl.messenger.wall.ui.WallViewModel$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return WallViewModel.append$lambda$3((WallState) obj);
                    }
                });
            } else {
                updateState(new Function1() { // from class: ru.dahl.messenger.wall.ui.WallViewModel$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return WallViewModel.append$lambda$4((WallState) obj);
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: ru.dahl.messenger.wall.ui.WallViewModel$append$1, reason: invalid class name */
    /* JADX INFO: compiled from: WallViewModel.kt */
    @DebugMetadata(c = "ru.dahl.messenger.wall.ui.WallViewModel$append$1", f = "WallViewModel.kt", l = {237, 239}, m = "invokeSuspend")
    static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ boolean $first;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(boolean z, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$first = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WallViewModel.this.new AnonymousClass1(this.$first, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                List<Post> listTake = CollectionsKt.take(WallViewModel.this.appendCache, WallViewModel.this.pageSize);
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listTake, 10));
                for (Post post : listTake) {
                    arrayList.add(new MessageId(post.getChannelId(), post.getPostId()));
                }
                WallViewModel wallViewModel = WallViewModel.this;
                wallViewModel.appendCache = CollectionsKt.drop(wallViewModel.appendCache, WallViewModel.this.pageSize);
                WallViewModel.this.updateState(new Function1() { // from class: ru.dahl.messenger.wall.ui.WallViewModel$append$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return WallViewModel.AnonymousClass1.invokeSuspend$lambda$1((WallState) obj2);
                    }
                });
                ITelegramBridge iTelegramBridge = WallViewModel.this.bridge;
                this.label = 1;
                obj = iTelegramBridge.getMessages(arrayList, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    WallViewModel.this.firstLoad();
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
            }
            final List listSortedWith = CollectionsKt.sortedWith((Iterable) obj, WallViewModel.this.messagesComparator);
            if (this.$first && listSortedWith.isEmpty()) {
                WallRepository wallRepository = WallViewModel.this.getWallRepository();
                List<Post> listEmptyList = CollectionsKt.emptyList();
                this.label = 2;
                if (wallRepository.savePosts(listEmptyList, true, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                WallViewModel.this.firstLoad();
                return Unit.INSTANCE;
            }
            WallViewModel wallViewModel2 = WallViewModel.this;
            IDahlMessage iDahlMessage = (IDahlMessage) CollectionsKt.lastOrNull(listSortedWith);
            wallViewModel2.maxDate = iDahlMessage != null ? iDahlMessage.getDate() : 0;
            WallViewModel.this.process(listSortedWith);
            WallViewModel wallViewModel3 = WallViewModel.this;
            final boolean z = this.$first;
            wallViewModel3.updateState(new Function1() { // from class: ru.dahl.messenger.wall.ui.WallViewModel$append$1$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return WallViewModel.AnonymousClass1.invokeSuspend$lambda$2(z, listSortedWith, (WallState) obj2);
                }
            });
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final WallState invokeSuspend$lambda$1(WallState wallState) {
            return WallState.copy$default(wallState, 0, false, true, null, false, null, null, 123, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final WallState invokeSuspend$lambda$2(boolean z, List list, WallState wallState) {
            return WallState.copy$default(wallState, 0, false, false, new Event(new NewData(z, list), false, 2, null), false, null, null, 115, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WallState append$lambda$3(WallState updateState) {
        Intrinsics.checkNotNullParameter(updateState, "$this$updateState");
        return WallState.copy$default(updateState, 0, false, true, null, false, null, null, 123, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WallState append$lambda$4(WallState updateState) {
        Intrinsics.checkNotNullParameter(updateState, "$this$updateState");
        return WallState.copy$default(updateState, 0, false, false, null, false, null, null, 127, null);
    }

    /* JADX INFO: renamed from: ru.dahl.messenger.wall.ui.WallViewModel$loadNewMessages$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WallViewModel.kt */
    @DebugMetadata(c = "ru.dahl.messenger.wall.ui.WallViewModel$loadNewMessages$1", f = "WallViewModel.kt", l = {300}, m = "invokeSuspend")
    static final class C08421 extends SuspendLambda implements Function2 {
        int label;

        C08421(Continuation<? super C08421> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WallViewModel.this.new C08421(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C08421) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DelayKt.delay(500L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            WallViewModel.this.append(false);
            return Unit.INSTANCE;
        }
    }

    public final void loadNewMessages() {
        if (this.appendCache.isEmpty() && ((WallState) getState().getValue()).getUnreadCount() == 0) {
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C08421(null), 3, null);
        }
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public void onSharedPreferenceChanged(SharedPreferences p0, String str) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        if (str == null || StringsKt.isBlank(str)) {
            return;
        }
        if (Intrinsics.areEqual(str, WallRepository.KEY_ARCHIVED_CHANNELS) || Intrinsics.areEqual(str, WallRepository.KEY_EXCLUDED_CHANNELS)) {
            this.needReload = true;
        }
    }

    public final void onUnreadCounterChanged() {
        final int unreadCount = getWallRepository().getUnreadCount();
        if (((WallState) getState().getValue()).getUnreadCount() > 0 && unreadCount == 0) {
            Tracker.trackEvent(Tracker.EVENT_ALL_READ_WALL);
        }
        updateState(new Function1() { // from class: ru.dahl.messenger.wall.ui.WallViewModel$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WallViewModel.onUnreadCounterChanged$lambda$5(unreadCount, (WallState) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WallState onUnreadCounterChanged$lambda$5(int i, WallState updateState) {
        Intrinsics.checkNotNullParameter(updateState, "$this$updateState");
        return WallState.copy$default(updateState, i, false, false, null, false, null, null, 126, null);
    }

    public final IDahlMessage getMessage(long j, int i) {
        SparseArrayCompat sparseArrayCompat = (SparseArrayCompat) this.channelsMessages.get(j);
        if (sparseArrayCompat == null) {
            return null;
        }
        return (IDahlMessage) sparseArrayCompat.get(i);
    }

    public final void onMessagesLoaded(Object[] args) {
        Intrinsics.checkNotNullParameter(args, "args");
        Object obj = args[10];
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
        if (((Integer) obj).intValue() != this.classGuid) {
            return;
        }
        Object obj2 = args[0];
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Long");
        long jLongValue = ((Long) obj2).longValue();
        Object obj3 = args[1];
        Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) obj3).intValue();
        Object obj4 = args[2];
        Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.collections.List<ru.dahl.messenger.bridge.IDahlMessage>");
        List list = (List) obj4;
        Object obj5 = args[3];
        Intrinsics.checkNotNull(obj5, "null cannot be cast to non-null type kotlin.Boolean");
        boolean zBooleanValue = ((Boolean) obj5).booleanValue();
        Object obj6 = args[8];
        Intrinsics.checkNotNull(obj6, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue2 = ((Integer) obj6).intValue();
        Object obj7 = args[11];
        Intrinsics.checkNotNull(obj7, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue3 = ((Integer) obj7).intValue();
        if (iIntValue3 < 0) {
            iIntValue3 = -iIntValue3;
        }
        if (this.waitingForLoad.containsKey(Integer.valueOf(iIntValue3))) {
            if (iIntValue2 != 2 && zBooleanValue && list.size() < iIntValue) {
                this.forwardCacheEndReached.put(jLongValue, Boolean.TRUE);
            }
            this.messages.append(jLongValue, list);
            Integer num = this.waitingForLoad.get(Integer.valueOf(iIntValue3));
            int size = this.messages.size();
            if (num != null && num.intValue() == size) {
                processMessages(this.messages, iIntValue2);
                this.waitingForLoad.remove(Integer.valueOf(iIntValue3));
            }
        }
    }

    /* JADX INFO: renamed from: ru.dahl.messenger.wall.ui.WallViewModel$processMessages$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WallViewModel.kt */
    @DebugMetadata(c = "ru.dahl.messenger.wall.ui.WallViewModel$processMessages$1", f = "WallViewModel.kt", l = {362, 397}, m = "invokeSuspend")
    static final class C08451 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $loadType;
        final /* synthetic */ LongSparseArray $messages;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C08451(LongSparseArray longSparseArray, int i, Continuation<? super C08451> continuation) {
            super(2, continuation);
            this.$messages = longSparseArray;
            this.$loadType = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WallViewModel.this.new C08451(this.$messages, this.$loadType, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C08451) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            final List list;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ArrayList arrayList = new ArrayList(WallViewModel.this.getWallRepository().getWallChannels());
                CoroutineDispatcher coroutineDispatcher = Dispatchers.getDefault();
                WallViewModel$processMessages$1$msgs$1 wallViewModel$processMessages$1$msgs$1 = new WallViewModel$processMessages$1$msgs$1(arrayList, this.$messages, WallViewModel.this, null);
                this.label = 1;
                obj = BuildersKt.withContext(coroutineDispatcher, wallViewModel$processMessages$1$msgs$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    list = (List) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    WallViewModel.this.maxDate = ((IDahlMessage) CollectionsKt.last(list)).getDate();
                    WallViewModel.this.process(list);
                    WallViewModel wallViewModel = WallViewModel.this;
                    final int i2 = this.$loadType;
                    wallViewModel.updateState(new Function1() { // from class: ru.dahl.messenger.wall.ui.WallViewModel$processMessages$1$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return WallViewModel.C08451.invokeSuspend$lambda$1(i2, list, (WallState) obj2);
                        }
                    });
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
            }
            List list2 = (List) obj;
            if (!list2.isEmpty()) {
                WallRepository wallRepository = WallViewModel.this.getWallRepository();
                List<IDahlMessage> list3 = list2;
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
                for (IDahlMessage iDahlMessage : list3) {
                    arrayList2.add((Post) Post.newBuilder().setChannelId(iDahlMessage.getDialogId()).setPostId(iDahlMessage.getId()).setDate(iDahlMessage.getDate()).m806build());
                }
                this.L$0 = list2;
                this.label = 2;
                if (WallRepository.savePosts$default(wallRepository, arrayList2, false, this, 2, null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                list = list2;
                WallViewModel.this.maxDate = ((IDahlMessage) CollectionsKt.last(list)).getDate();
                WallViewModel.this.process(list);
                WallViewModel wallViewModel2 = WallViewModel.this;
                final int i22 = this.$loadType;
                wallViewModel2.updateState(new Function1() { // from class: ru.dahl.messenger.wall.ui.WallViewModel$processMessages$1$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return WallViewModel.C08451.invokeSuspend$lambda$1(i22, list, (WallState) obj2);
                    }
                });
                return Unit.INSTANCE;
            }
            WallViewModel.this.getWallRepository().markRead();
            WallViewModel.this.updateState(new Function1() { // from class: ru.dahl.messenger.wall.ui.WallViewModel$processMessages$1$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return WallViewModel.C08451.invokeSuspend$lambda$2((WallState) obj2);
                }
            });
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final WallState invokeSuspend$lambda$1(int i, List list, WallState wallState) {
            return WallState.copy$default(wallState, 0, false, false, new Event(new NewData(i == 2, list), false, 2, null), false, null, null, 113, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final WallState invokeSuspend$lambda$2(WallState wallState) {
            return WallState.copy$default(wallState, 0, false, false, null, false, null, null, 121, null);
        }
    }

    private final void processMessages(LongSparseArray longSparseArray, int i) {
        this.appendJob = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C08451(longSparseArray, i, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void process(List<? extends IDahlMessage> list) {
        for (IDahlMessage iDahlMessage : list) {
            iDahlMessage.setWallMessage(true);
            if (!iDahlMessage.hasValidGroupIdFast()) {
                iDahlMessage.setForceAvatar(true);
                iDahlMessage.resetLayout();
            }
            SparseArrayCompat sparseArrayCompat = (SparseArrayCompat) this.channelsMessages.get(iDahlMessage.getDialogId(), new SparseArrayCompat());
            sparseArrayCompat.put(iDahlMessage.getId(), iDahlMessage);
            this.channelsMessages.put(iDahlMessage.getDialogId(), sparseArrayCompat);
            TreeSet treeSet = (TreeSet) this.messagesIds.get(iDahlMessage.getDialogId(), new TreeSet());
            treeSet.add(Integer.valueOf(iDahlMessage.getId()));
            this.messagesIds.put(iDahlMessage.getDialogId(), treeSet);
        }
    }

    public final void jumpToBottom() {
        if (this.appendCache.isEmpty()) {
            updateState(new Function1() { // from class: ru.dahl.messenger.wall.ui.WallViewModel$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return WallViewModel.jumpToBottom$lambda$9((WallState) obj);
                }
            });
            markRead(this.maxDate);
            return;
        }
        long date = ((Post) CollectionsKt.lastOrNull(this.appendCache)) != null ? r0.getDate() : Instant.now().getEpochSecond();
        getWallRepository().setLastDate(date);
        markRead((int) date);
        reload();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WallState jumpToBottom$lambda$9(WallState updateState) {
        Intrinsics.checkNotNullParameter(updateState, "$this$updateState");
        return WallState.copy$default(updateState, 0, false, false, null, false, null, new Event(Unit.INSTANCE, false, 2, null), 63, null);
    }

    public final void saveDate(int i) {
        getWallRepository().setLastDate(i);
    }

    public final void markRead(int i) {
        if (i <= 0) {
            return;
        }
        int size = this.channelsMessages.size();
        for (int i2 = 0; i2 < size; i2++) {
            long jKeyAt = this.channelsMessages.keyAt(i2);
            SparseArrayCompat sparseArrayCompat = (SparseArrayCompat) this.channelsMessages.valueAt(i2);
            Integer num = (Integer) this.maxReadIndices.get(jKeyAt);
            int iIntValue = num != null ? num.intValue() : 0;
            int size2 = sparseArrayCompat.size();
            IDahlMessage iDahlMessage = null;
            int i3 = 0;
            while (iIntValue < size2) {
                IDahlMessage iDahlMessage2 = (IDahlMessage) sparseArrayCompat.valueAt(iIntValue);
                if (iDahlMessage2.getDate() > i) {
                    break;
                }
                if (iDahlMessage2.isUnread()) {
                    iDahlMessage2.setIsRead();
                    i3++;
                }
                this.maxReadIndices.put(jKeyAt, Integer.valueOf(iIntValue));
                iIntValue++;
                iDahlMessage = iDahlMessage2;
            }
            if (i3 > 0 && iDahlMessage != null) {
                this.bridge.markDialogAsRead(jKeyAt, iDahlMessage.getId(), iDahlMessage.getDate(), i3);
            }
        }
    }
}
