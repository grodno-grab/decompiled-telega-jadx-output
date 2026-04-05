package ru.dahl.messenger.ui.wall;

import android.annotation.SuppressLint;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.recyclerview.widget.RecyclerView;
import io.github.aakira.napier.Napier;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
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
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import me.vkryl.android.animator.FactorAnimator;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.DialogObject;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.MessagesController;
import org.telegram.messenger.MessagesStorage;
import org.telegram.messenger.NotificationCenter;
import org.telegram.messenger.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBar;
import org.telegram.ui.ActionBar.ActionBarMenuItem;
import org.telegram.ui.ActionBar.BackDrawable;
import org.telegram.ui.Cells.ChatLoadingCell;
import org.telegram.ui.Cells.ChatMessageCell;
import org.telegram.ui.Cells.ChatUnreadCell;
import org.telegram.ui.ChatActivity;
import org.telegram.ui.Components.AlertsCreator;
import org.telegram.ui.Components.BulletinFactory;
import org.telegram.ui.Components.ChatAvatarContainer;
import org.telegram.ui.Components.RecyclerListView;
import org.telegram.ui.DialogsActivity;
import ru.dahl.messenger.bridge.IDahlDialog;
import ru.dahl.messenger.bridge.IDahlMessage;
import ru.dahl.messenger.settings.WallSettingsActivity;
import ru.dahl.messenger.ui.mvvm.LifecycleEvent;
import ru.dahl.messenger.utils.Tracker;
import ru.dahl.messenger.wall.data.repository.WallRepository;
import ru.dahl.messenger.wall.ui.NewData;
import ru.dahl.messenger.wall.ui.WallState;
import ru.dahl.messenger.wall.ui.WallViewModel;

/* JADX INFO: compiled from: WallFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class WallFragment extends ChatActivity {
    public static final Companion Companion = new Companion(null);
    public static final int MENU_ITEM_OTHER_OPTIONS = 100001;
    public static final int MENU_ITEM_SETTINGS = 100002;
    private int lastScrollPosition;
    private final MutableSharedFlow lifecycleEvents;
    private final CoroutineScope lifecycleScope;
    private WallState listState;
    private WallViewModel viewModel;

    @Override // org.telegram.ui.DialogsActivity.DialogsActivityDelegate
    public /* bridge */ /* synthetic */ boolean canSelectStories() {
        return super.canSelectStories();
    }

    @Override // org.telegram.ui.DialogsActivity.DialogsActivityDelegate
    public /* bridge */ /* synthetic */ boolean didSelectStories(DialogsActivity dialogsActivity) {
        return super.didSelectStories(dialogsActivity);
    }

    @Override // org.telegram.ui.Components.ChatActivityInterface
    public /* bridge */ /* synthetic */ boolean isRightFragment() {
        return super.isRightFragment();
    }

    @Override // org.telegram.ui.ChatActivity
    protected boolean isShowBottomOverlayChat() {
        return false;
    }

    @Override // org.telegram.ui.ChatActivity
    protected boolean isShowBottomView() {
        return false;
    }

    @Override // org.telegram.ui.ChatActivity
    protected boolean isSkeletonVisible() {
        return false;
    }

    @Override // me.vkryl.android.animator.FactorAnimator.Target
    public /* bridge */ /* synthetic */ void onFactorChangeFinished(int i, float f, FactorAnimator factorAnimator) {
        super.onFactorChangeFinished(i, f, factorAnimator);
    }

    @Override // org.telegram.ui.Components.ChatAttachAlertDocumentLayout.DocumentSelectActivityDelegate
    public /* bridge */ /* synthetic */ void startMusicSelectActivity() {
        super.startMusicSelectActivity();
    }

    public WallFragment() {
        Bundle bundle = new Bundle();
        bundle.putInt("chatMode", 99);
        super(bundle);
        this.lifecycleScope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default(null, 1, null).plus(Dispatchers.getMain().getImmediate()));
        this.lifecycleEvents = SharedFlowKt.MutableSharedFlow$default(1, 0, null, 6, null);
        this.listState = WallState.Companion.getEmpty();
        this.lastScrollPosition = -1;
    }

    /* JADX INFO: compiled from: WallFragment.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    @Override // org.telegram.ui.ChatActivity, org.telegram.ui.ActionBar.BaseFragment
    public boolean onFragmentCreate() {
        super.onFragmentCreate();
        Tracker.trackEvent(Tracker.EVENT_OPEN_WALL);
        BuildersKt__Builders_commonKt.launch$default(this.lifecycleScope, null, null, new C08291(null), 3, null);
        return true;
    }

    /* JADX INFO: renamed from: ru.dahl.messenger.ui.wall.WallFragment$onFragmentCreate$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WallFragment.kt */
    @DebugMetadata(c = "ru.dahl.messenger.ui.wall.WallFragment$onFragmentCreate$1", f = "WallFragment.kt", l = {74}, m = "invokeSuspend")
    static final class C08291 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        C08291(Continuation<? super C08291> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C08291 c08291 = WallFragment.this.new C08291(continuation);
            c08291.L$0 = obj;
            return c08291;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C08291) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                final MutableSharedFlow mutableSharedFlow = WallFragment.this.lifecycleEvents;
                Flow flow = new Flow() { // from class: ru.dahl.messenger.ui.wall.WallFragment$onFragmentCreate$1$invokeSuspend$$inlined$filter$1

                    /* JADX INFO: renamed from: ru.dahl.messenger.ui.wall.WallFragment$onFragmentCreate$1$invokeSuspend$$inlined$filter$1$2, reason: invalid class name */
                    /* JADX INFO: compiled from: Emitters.kt */
                    public static final class AnonymousClass2<T> implements FlowCollector {
                        final /* synthetic */ FlowCollector $this_unsafeFlow;

                        /* JADX INFO: renamed from: ru.dahl.messenger.ui.wall.WallFragment$onFragmentCreate$1$invokeSuspend$$inlined$filter$1$2$1, reason: invalid class name */
                        @DebugMetadata(c = "ru.dahl.messenger.ui.wall.WallFragment$onFragmentCreate$1$invokeSuspend$$inlined$filter$1$2", f = "WallFragment.kt", l = {50}, m = "emit")
                        public static final class AnonymousClass1 extends ContinuationImpl {
                            Object L$0;
                            Object L$1;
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
                        public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) throws java.lang.Throwable {
                            /*
                                r5 = this;
                                boolean r0 = r7 instanceof ru.dahl.messenger.ui.wall.WallFragment$onFragmentCreate$1$invokeSuspend$$inlined$filter$1.AnonymousClass2.AnonymousClass1
                                if (r0 == 0) goto L13
                                r0 = r7
                                ru.dahl.messenger.ui.wall.WallFragment$onFragmentCreate$1$invokeSuspend$$inlined$filter$1$2$1 r0 = (ru.dahl.messenger.ui.wall.WallFragment$onFragmentCreate$1$invokeSuspend$$inlined$filter$1.AnonymousClass2.AnonymousClass1) r0
                                int r1 = r0.label
                                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                                r3 = r1 & r2
                                if (r3 == 0) goto L13
                                int r1 = r1 - r2
                                r0.label = r1
                                goto L18
                            L13:
                                ru.dahl.messenger.ui.wall.WallFragment$onFragmentCreate$1$invokeSuspend$$inlined$filter$1$2$1 r0 = new ru.dahl.messenger.ui.wall.WallFragment$onFragmentCreate$1$invokeSuspend$$inlined$filter$1$2$1
                                r0.<init>(r7)
                            L18:
                                java.lang.Object r7 = r0.result
                                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                                int r2 = r0.label
                                r3 = 1
                                if (r2 == 0) goto L31
                                if (r2 != r3) goto L29
                                kotlin.ResultKt.throwOnFailure(r7)
                                goto L46
                            L29:
                                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                                r6.<init>(r7)
                                throw r6
                            L31:
                                kotlin.ResultKt.throwOnFailure(r7)
                                kotlinx.coroutines.flow.FlowCollector r7 = r5.$this_unsafeFlow
                                r2 = r6
                                ru.dahl.messenger.ui.mvvm.LifecycleEvent r2 = (ru.dahl.messenger.ui.mvvm.LifecycleEvent) r2
                                ru.dahl.messenger.ui.mvvm.LifecycleEvent r4 = ru.dahl.messenger.ui.mvvm.LifecycleEvent.RESUME
                                if (r2 != r4) goto L46
                                r0.label = r3
                                java.lang.Object r6 = r7.emit(r6, r0)
                                if (r6 != r1) goto L46
                                return r1
                            L46:
                                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                                return r6
                            */
                            throw new UnsupportedOperationException("Method not decompiled: ru.dahl.messenger.ui.wall.WallFragment$onFragmentCreate$1$invokeSuspend$$inlined$filter$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                        }
                    }

                    @Override // kotlinx.coroutines.flow.Flow
                    public Object collect(FlowCollector flowCollector, Continuation continuation) {
                        Object objCollect = mutableSharedFlow.collect(new AnonymousClass2(flowCollector), continuation);
                        return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                    }
                };
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(coroutineScope, WallFragment.this);
                this.label = 1;
                if (flow.collect(anonymousClass2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: ru.dahl.messenger.ui.wall.WallFragment$onFragmentCreate$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: WallFragment.kt */
        static final class AnonymousClass2<T> implements FlowCollector {
            final /* synthetic */ CoroutineScope $$this$launch;
            final /* synthetic */ WallFragment this$0;

            AnonymousClass2(CoroutineScope coroutineScope, WallFragment wallFragment) {
                this.$$this$launch = coroutineScope;
                this.this$0 = wallFragment;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return emit((LifecycleEvent) obj, (Continuation<? super Unit>) continuation);
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(ru.dahl.messenger.ui.mvvm.LifecycleEvent r12, kotlin.coroutines.Continuation<? super kotlin.Unit> r13) throws java.lang.Throwable {
                /*
                    r11 = this;
                    boolean r12 = r13 instanceof ru.dahl.messenger.ui.wall.WallFragment$onFragmentCreate$1$2$emit$1
                    if (r12 == 0) goto L13
                    r12 = r13
                    ru.dahl.messenger.ui.wall.WallFragment$onFragmentCreate$1$2$emit$1 r12 = (ru.dahl.messenger.ui.wall.WallFragment$onFragmentCreate$1$2$emit$1) r12
                    int r0 = r12.label
                    r1 = -2147483648(0xffffffff80000000, float:-0.0)
                    r2 = r0 & r1
                    if (r2 == 0) goto L13
                    int r0 = r0 - r1
                    r12.label = r0
                    goto L18
                L13:
                    ru.dahl.messenger.ui.wall.WallFragment$onFragmentCreate$1$2$emit$1 r12 = new ru.dahl.messenger.ui.wall.WallFragment$onFragmentCreate$1$2$emit$1
                    r12.<init>(r11, r13)
                L18:
                    java.lang.Object r13 = r12.result
                    java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                    int r1 = r12.label
                    r2 = 2
                    r3 = 1
                    r4 = 0
                    if (r1 == 0) goto L3d
                    if (r1 == r3) goto L35
                    if (r1 != r2) goto L2d
                    kotlin.ResultKt.throwOnFailure(r13)
                    goto L72
                L2d:
                    java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                    java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
                    r12.<init>(r13)
                    throw r12
                L35:
                    java.lang.Object r1 = r12.L$0
                    kotlinx.coroutines.Job r1 = (kotlinx.coroutines.Job) r1
                    kotlin.ResultKt.throwOnFailure(r13)
                    goto L67
                L3d:
                    kotlin.ResultKt.throwOnFailure(r13)
                    kotlinx.coroutines.CoroutineScope r5 = r11.$$this$launch
                    ru.dahl.messenger.ui.wall.WallFragment$onFragmentCreate$1$2$job$1 r8 = new ru.dahl.messenger.ui.wall.WallFragment$onFragmentCreate$1$2$job$1
                    ru.dahl.messenger.ui.wall.WallFragment r13 = r11.this$0
                    r8.<init>(r13, r4)
                    r9 = 3
                    r10 = 0
                    r6 = 0
                    r7 = 0
                    kotlinx.coroutines.Job r1 = kotlinx.coroutines.BuildersKt.launch$default(r5, r6, r7, r8, r9, r10)
                    ru.dahl.messenger.ui.wall.WallFragment r13 = r11.this$0
                    kotlinx.coroutines.flow.MutableSharedFlow r13 = ru.dahl.messenger.ui.wall.WallFragment.access$getLifecycleEvents$p(r13)
                    ru.dahl.messenger.ui.wall.WallFragment$onFragmentCreate$1$2$1 r5 = new ru.dahl.messenger.ui.wall.WallFragment$onFragmentCreate$1$2$1
                    r5.<init>(r4)
                    r12.L$0 = r1
                    r12.label = r3
                    java.lang.Object r13 = kotlinx.coroutines.flow.FlowKt.first(r13, r5, r12)
                    if (r13 != r0) goto L67
                    return r0
                L67:
                    r12.L$0 = r4
                    r12.label = r2
                    java.lang.Object r12 = kotlinx.coroutines.JobKt.cancelAndJoin(r1, r12)
                    if (r12 != r0) goto L72
                    return r0
                L72:
                    kotlin.Unit r12 = kotlin.Unit.INSTANCE
                    return r12
                */
                throw new UnsupportedOperationException("Method not decompiled: ru.dahl.messenger.ui.wall.WallFragment.C08291.AnonymousClass2.emit(ru.dahl.messenger.ui.mvvm.LifecycleEvent, kotlin.coroutines.Continuation):java.lang.Object");
            }

            /* JADX INFO: renamed from: ru.dahl.messenger.ui.wall.WallFragment$onFragmentCreate$1$2$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: WallFragment.kt */
            @DebugMetadata(c = "ru.dahl.messenger.ui.wall.WallFragment$onFragmentCreate$1$2$1", f = "WallFragment.kt", l = {}, m = "invokeSuspend")
            static final class C00601 extends SuspendLambda implements Function2 {
                /* synthetic */ Object L$0;
                int label;

                C00601(Continuation<? super C00601> continuation) {
                    super(2, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C00601 c00601 = new C00601(continuation);
                    c00601.L$0 = obj;
                    return c00601;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(LifecycleEvent lifecycleEvent, Continuation<? super Boolean> continuation) {
                    return ((C00601) create(lifecycleEvent, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) throws Throwable {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return Boxing.boxBoolean(((LifecycleEvent) this.L$0) == LifecycleEvent.PAUSE);
                }
            }
        }
    }

    @Override // org.telegram.ui.ChatActivity, org.telegram.ui.ActionBar.BaseFragment
    public void onFragmentDestroy() {
        super.onFragmentDestroy();
        CoroutineScopeKt.cancel$default(this.lifecycleScope, null, 1, null);
    }

    @Override // org.telegram.ui.ChatActivity, org.telegram.ui.ActionBar.BaseFragment
    public View createView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCreateView = super.createView(context);
        this.chatAdapter = createAdapter();
        getChatListView().setEmptyView(null);
        getChatListView().setAdapter(this.chatAdapter);
        this.chatActivityEnterView.setVisibility(8);
        this.actionBar.setBackButtonDrawable(new BackDrawable(false));
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setTitle(LocaleController.getString(R.string.Wall));
        this.actionBar.menu.clearItems();
        ActionBarMenuItem actionBarMenuItemAddItem = this.actionBar.createMenu().addItem(MENU_ITEM_OTHER_OPTIONS, R.drawable.ic_ab_other, null);
        actionBarMenuItemAddItem.setContentDescription(LocaleController.getString(R.string.AccDescrMoreOptions));
        actionBarMenuItemAddItem.lazilyAddSubItem(MENU_ITEM_SETTINGS, R.drawable.msg_settings, LocaleController.getString(R.string.WallSettings));
        ActionBar actionBar = this.actionBar;
        final ActionBar.ActionBarMenuOnItemClick actionBarMenuOnItemClick = actionBar.actionBarMenuOnItemClick;
        actionBar.setActionBarMenuOnItemClick(new ActionBar.ActionBarMenuOnItemClick() { // from class: ru.dahl.messenger.ui.wall.WallFragment.createView.2
            @Override // org.telegram.ui.ActionBar.ActionBar.ActionBarMenuOnItemClick
            public void onItemClick(int i) {
                if (i == 100002) {
                    WallFragment.this.presentFragment(new WallSettingsActivity());
                    return;
                }
                ActionBar.ActionBarMenuOnItemClick actionBarMenuOnItemClick2 = actionBarMenuOnItemClick;
                if (actionBarMenuOnItemClick2 != null) {
                    actionBarMenuOnItemClick2.onItemClick(i);
                }
            }
        });
        RecyclerListView chatListView = getChatListView();
        if (chatListView != null) {
            chatListView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: ru.dahl.messenger.ui.wall.WallFragment.createView.3
                /* JADX WARN: Removed duplicated region for block: B:10:0x002f  */
                /* JADX WARN: Removed duplicated region for block: B:6:0x001a  */
                @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public void onScrolled(androidx.recyclerview.widget.RecyclerView r2, int r3, int r4) {
                    /*
                        r1 = this;
                        java.lang.String r3 = "recyclerView"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r3)
                        ru.dahl.messenger.ui.wall.WallFragment r3 = ru.dahl.messenger.ui.wall.WallFragment.this
                        boolean r3 = ru.dahl.messenger.ui.wall.WallFragment.access$isTelegaWallNextPageLoading$p$s1163838042(r3)
                        if (r3 == 0) goto L1a
                        ru.dahl.messenger.ui.wall.WallFragment r3 = ru.dahl.messenger.ui.wall.WallFragment.this
                        org.telegram.ui.ChatActivity$ChatActivityAdapter r3 = ru.dahl.messenger.ui.wall.WallFragment.access$getChatAdapter$p$s1163838042(r3)
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
                        int r3 = r3.loadingDownRow
                        if (r3 < 0) goto L2f
                    L1a:
                        ru.dahl.messenger.ui.wall.WallFragment r3 = ru.dahl.messenger.ui.wall.WallFragment.this
                        boolean r3 = ru.dahl.messenger.ui.wall.WallFragment.access$isTelegaWallPrevPageLoading$p$s1163838042(r3)
                        if (r3 == 0) goto L3a
                        ru.dahl.messenger.ui.wall.WallFragment r3 = ru.dahl.messenger.ui.wall.WallFragment.this
                        org.telegram.ui.ChatActivity$ChatActivityAdapter r3 = ru.dahl.messenger.ui.wall.WallFragment.access$getChatAdapter$p$s1163838042(r3)
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
                        int r3 = r3.loadingUpRow
                        if (r3 >= 0) goto L3a
                    L2f:
                        ru.dahl.messenger.ui.wall.WallFragment r3 = ru.dahl.messenger.ui.wall.WallFragment.this
                        org.telegram.ui.ChatActivity$ChatActivityAdapter r3 = ru.dahl.messenger.ui.wall.WallFragment.access$getChatAdapter$p$s1163838042(r3)
                        if (r3 == 0) goto L3a
                        r3.updateRowsSafe()
                    L3a:
                        androidx.recyclerview.widget.RecyclerView$LayoutManager r2 = r2.getLayoutManager()
                        boolean r3 = r2 instanceof androidx.recyclerview.widget.GridLayoutManagerFixed
                        r4 = 0
                        if (r3 == 0) goto L46
                        androidx.recyclerview.widget.GridLayoutManagerFixed r2 = (androidx.recyclerview.widget.GridLayoutManagerFixed) r2
                        goto L47
                    L46:
                        r2 = r4
                    L47:
                        if (r2 == 0) goto L51
                        int r2 = r2.findLastVisibleItemPosition()
                        java.lang.Integer r4 = java.lang.Integer.valueOf(r2)
                    L51:
                        if (r4 == 0) goto La6
                        int r2 = r4.intValue()
                        r3 = -1
                        if (r2 == r3) goto La6
                        ru.dahl.messenger.ui.wall.WallFragment r2 = ru.dahl.messenger.ui.wall.WallFragment.this
                        int r2 = ru.dahl.messenger.ui.wall.WallFragment.access$getLastScrollPosition$p(r2)
                        int r0 = r4.intValue()
                        if (r2 == r0) goto La6
                        ru.dahl.messenger.ui.wall.WallFragment r2 = ru.dahl.messenger.ui.wall.WallFragment.this
                        int r2 = ru.dahl.messenger.ui.wall.WallFragment.access$getLastScrollPosition$p(r2)
                        if (r2 == r3) goto L9d
                        ru.dahl.messenger.ui.wall.WallFragment r2 = ru.dahl.messenger.ui.wall.WallFragment.this
                        org.telegram.ui.ChatActivity$ChatActivityAdapter r2 = ru.dahl.messenger.ui.wall.WallFragment.access$getChatAdapter$p$s1163838042(r2)
                        if (r2 == 0) goto L9d
                        java.util.ArrayList r2 = r2.getMessages()
                        if (r2 == 0) goto L9d
                        int r3 = r4.intValue()
                        java.lang.Object r2 = kotlin.collections.CollectionsKt.getOrNull(r2, r3)
                        org.telegram.messenger.MessageObject r2 = (org.telegram.messenger.MessageObject) r2
                        if (r2 == 0) goto L9d
                        ru.dahl.messenger.ui.wall.WallFragment r3 = ru.dahl.messenger.ui.wall.WallFragment.this
                        int r0 = r2.getDate()
                        if (r0 == 0) goto L9d
                        ru.dahl.messenger.wall.ui.WallViewModel r3 = ru.dahl.messenger.ui.wall.WallFragment.access$getViewModel$p(r3)
                        if (r3 == 0) goto L9d
                        org.telegram.tgnet.TLRPC$Message r2 = r2.messageOwner
                        int r2 = r2.date
                        r3.saveDate(r2)
                    L9d:
                        ru.dahl.messenger.ui.wall.WallFragment r2 = ru.dahl.messenger.ui.wall.WallFragment.this
                        int r3 = r4.intValue()
                        ru.dahl.messenger.ui.wall.WallFragment.access$setLastScrollPosition$p(r2, r3)
                    La6:
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: ru.dahl.messenger.ui.wall.WallFragment.AnonymousClass3.onScrolled(androidx.recyclerview.widget.RecyclerView, int, int):void");
                }
            });
        }
        ComponentCallbacks2 parentActivity = getParentActivity();
        Intrinsics.checkNotNull(parentActivity, "null cannot be cast to non-null type androidx.lifecycle.ViewModelStoreOwner");
        WallViewModel wallViewModel = (WallViewModel) new ViewModelProvider((ViewModelStoreOwner) parentActivity).get(WallViewModel.class);
        wallViewModel.reload();
        this.viewModel = wallViewModel;
        Intrinsics.checkNotNull(viewCreateView);
        return viewCreateView;
    }

    @Override // org.telegram.ui.ChatActivity, org.telegram.ui.ActionBar.BaseFragment
    public void onResume() {
        super.onResume();
        ChatAvatarContainer chatAvatarContainer = this.avatarContainer;
        if (chatAvatarContainer != null) {
            chatAvatarContainer.setVisibility(4);
        }
        this.chatActivityEnterView.setVisibility(8);
        BuildersKt__Builders_commonKt.launch$default(this.lifecycleScope, null, null, new C08311(null), 3, null);
        WallViewModel wallViewModel = this.viewModel;
        if (wallViewModel != null) {
            wallViewModel.onResume();
        }
    }

    /* JADX INFO: renamed from: ru.dahl.messenger.ui.wall.WallFragment$onResume$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WallFragment.kt */
    @DebugMetadata(c = "ru.dahl.messenger.ui.wall.WallFragment$onResume$1", f = "WallFragment.kt", l = {162}, m = "invokeSuspend")
    static final class C08311 extends SuspendLambda implements Function2 {
        int label;

        C08311(Continuation<? super C08311> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WallFragment.this.new C08311(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C08311) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MutableSharedFlow mutableSharedFlow = WallFragment.this.lifecycleEvents;
                LifecycleEvent lifecycleEvent = LifecycleEvent.RESUME;
                this.label = 1;
                if (mutableSharedFlow.emit(lifecycleEvent, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: ru.dahl.messenger.ui.wall.WallFragment$onPause$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: WallFragment.kt */
    @DebugMetadata(c = "ru.dahl.messenger.ui.wall.WallFragment$onPause$1", f = "WallFragment.kt", l = {170}, m = "invokeSuspend")
    static final class C08301 extends SuspendLambda implements Function2 {
        int label;

        C08301(Continuation<? super C08301> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WallFragment.this.new C08301(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C08301) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MutableSharedFlow mutableSharedFlow = WallFragment.this.lifecycleEvents;
                LifecycleEvent lifecycleEvent = LifecycleEvent.PAUSE;
                this.label = 1;
                if (mutableSharedFlow.emit(lifecycleEvent, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    @Override // org.telegram.ui.ChatActivity, org.telegram.ui.ActionBar.BaseFragment
    public void onPause() {
        super.onPause();
        BuildersKt__Builders_commonKt.launch$default(this.lifecycleScope, null, null, new C08301(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"NotifyDataSetChanged"})
    public final void renderState(WallState wallState) {
        RecyclerListView chatListView;
        RecyclerListView chatListView2;
        this.listState = wallState;
        this.isTelegaWallNextPageLoading = wallState.getAppending();
        this.isTelegaWallPrevPageLoading = wallState.getPrepending();
        if (wallState.getReloading() || Intrinsics.areEqual(wallState, WallState.Companion.getEmpty())) {
            clearChatData(false);
            showPageDownButton(false);
            RecyclerListView chatListView3 = getChatListView();
            if (chatListView3 != null) {
                chatListView3.setVisibility(4);
            }
        } else {
            RecyclerListView chatListView4 = getChatListView();
            if (chatListView4 != null) {
                chatListView4.setVisibility(0);
            }
        }
        NewData dataIfNotHandled = wallState.getAppend().getDataIfNotHandled();
        if (dataIfNotHandled != null) {
            try {
                if (!dataIfNotHandled.getMessages().isEmpty()) {
                    List<IDahlMessage> messages = dataIfNotHandled.getMessages();
                    Intrinsics.checkNotNull(messages, "null cannot be cast to non-null type kotlin.collections.List<org.telegram.messenger.MessageObject>");
                    processNewMessages(new ArrayList<>(messages), false);
                    if (this.unreadMessageObject == null) {
                        ArrayList<MessageObject> messages2 = this.messages;
                        Intrinsics.checkNotNullExpressionValue(messages2, "messages");
                        if (!messages2.isEmpty()) {
                            ArrayList<MessageObject> messages3 = this.messages;
                            Intrinsics.checkNotNullExpressionValue(messages3, "messages");
                            if (((MessageObject) CollectionsKt.first((List) messages3)).isUnread()) {
                                ArrayList<MessageObject> messages4 = this.messages;
                                Intrinsics.checkNotNullExpressionValue(messages4, "messages");
                                if (!((MessageObject) CollectionsKt.last((List) messages4)).isUnread()) {
                                    int size = this.messages.size() - 1;
                                    int i = 0;
                                    while (i < size) {
                                        MessageObject messageObject = this.messages.get(i);
                                        i++;
                                        MessageObject messageObject2 = this.messages.get(i);
                                        if (messageObject2.isUnread() || (messageObject.hasValidGroupIdFast() && messageObject.getGroupId() == messageObject2.getGroupId())) {
                                        }
                                        TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                        tL_message.message = "";
                                        tL_message.id = 0;
                                        MessageObject messageObject3 = new MessageObject(this.currentAccount, tL_message, false, false);
                                        messageObject3.type = 6;
                                        messageObject3.contentType = 2;
                                        int i2 = ChatActivity.lastStableId;
                                        ChatActivity.lastStableId = i2 + 1;
                                        messageObject3.stableId = i2;
                                        this.messages.add(i, messageObject3);
                                        ChatActivity.ChatActivityAdapter chatActivityAdapter = this.chatAdapter;
                                        if (chatActivityAdapter != null) {
                                            chatActivityAdapter.notifyItemInserted(i);
                                        }
                                        this.unreadMessageObject = messageObject3;
                                    }
                                }
                            }
                        }
                    }
                    if (dataIfNotHandled.getClearOld() && (chatListView = getChatListView()) != null) {
                        chatListView.scrollToPosition(this.chatAdapter.getItemCount() - 1);
                    }
                    showPageDownButton(true);
                    Unit unit = Unit.INSTANCE;
                } else {
                    ChatActivity.ChatActivityAdapter chatActivityAdapter2 = this.chatAdapter;
                    if (chatActivityAdapter2 != null) {
                        chatActivityAdapter2.updateRowsSafe();
                        Unit unit2 = Unit.INSTANCE;
                    }
                }
            } catch (Exception e) {
                Napier.w$default(Napier.INSTANCE, "Wall append messages error", e, null, 4, null);
                Unit unit3 = Unit.INSTANCE;
            }
        }
        NewData dataIfNotHandled2 = wallState.getPrepend().getDataIfNotHandled();
        if (dataIfNotHandled2 != null && !dataIfNotHandled2.getMessages().isEmpty()) {
            processPrependMessages(dataIfNotHandled2.getMessages());
        }
        if (wallState.getJumBottom().getDataIfNotHandled() != null && (chatListView2 = getChatListView()) != null) {
            chatListView2.scrollToPosition(0);
        }
        FrameLayout frameLayout = this.emptyViewContainer;
        if (frameLayout != null) {
            frameLayout.setVisibility(Intrinsics.areEqual(wallState, WallState.Companion.getEmpty()) ? 0 : 8);
        }
        RecyclerListView chatListView5 = getChatListView();
        if (chatListView5 != null) {
            chatListView5.setEmptyView(Intrinsics.areEqual(wallState, WallState.Companion.getEmpty()) ? this.emptyViewContainer : null);
        }
        setUnreadCount(wallState.getUnreadCount());
        setLoading(wallState.getReloading());
    }

    @Override // org.telegram.ui.ChatActivity
    public void markWallMessagesRead(int i) {
        WallViewModel wallViewModel = this.viewModel;
        if (wallViewModel != null) {
            wallViewModel.markRead(i);
        }
    }

    @Override // org.telegram.ui.ChatActivity
    public void onPageDownClicked() {
        WallViewModel wallViewModel = this.viewModel;
        if (wallViewModel != null) {
            wallViewModel.jumpToBottom();
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [ru.dahl.messenger.ui.wall.WallFragment$createAdapter$1] */
    private final AnonymousClass1 createAdapter() {
        return new ChatActivity.ChatActivityAdapter(getParentActivity()) { // from class: ru.dahl.messenger.ui.wall.WallFragment.createAdapter.1
            @Override // org.telegram.ui.ChatActivity.ChatActivityAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
            public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
                Intrinsics.checkNotNullParameter(parent, "parent");
                RecyclerView.ViewHolder viewHolderOnCreateViewHolder = super.onCreateViewHolder(parent, i);
                Intrinsics.checkNotNullExpressionValue(viewHolderOnCreateViewHolder, "onCreateViewHolder(...)");
                View view = viewHolderOnCreateViewHolder.itemView;
                ChatMessageCell chatMessageCell = view instanceof ChatMessageCell ? (ChatMessageCell) view : null;
                if (chatMessageCell != null) {
                    chatMessageCell.setDelegate(new WallFragment$createAdapter$1$onCreateViewHolder$1$1(WallFragment.this));
                }
                return viewHolderOnCreateViewHolder;
            }

            @Override // org.telegram.ui.ChatActivity.ChatActivityAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
            public void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
                WallViewModel wallViewModel;
                WallViewModel wallViewModel2;
                Intrinsics.checkNotNullParameter(holder, "holder");
                super.onBindViewHolder(holder, i);
                View view = holder.itemView;
                ChatLoadingCell chatLoadingCell = view instanceof ChatLoadingCell ? (ChatLoadingCell) view : null;
                if (chatLoadingCell != null) {
                    chatLoadingCell.setProgressVisible(true);
                }
                View view2 = holder.itemView;
                ChatUnreadCell chatUnreadCell = view2 instanceof ChatUnreadCell ? (ChatUnreadCell) view2 : null;
                if (chatUnreadCell != null) {
                    chatUnreadCell.setText(LocaleController.getString(R.string.TelegaNew));
                }
                if (i >= getMessages().size() - 5 && (wallViewModel2 = WallFragment.this.viewModel) != null) {
                    wallViewModel2.prepend();
                }
                if (i > 10 || (wallViewModel = WallFragment.this.viewModel) == null) {
                    return;
                }
                WallViewModel.append$default(wallViewModel, false, 1, null);
            }
        };
    }

    private final void processPrependMessages(List<? extends IDahlMessage> list) {
        int i = this.lastLoadIndex + 1;
        this.lastLoadIndex = i;
        this.waitingForLoad.add(Integer.valueOf(i));
        Long lValueOf = Long.valueOf(getDialogId());
        Integer numValueOf = Integer.valueOf(list.size());
        Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.List<org.telegram.messenger.MessageObject>");
        didReceivedNotification(NotificationCenter.messagesDidLoad, this.currentAccount, Arrays.copyOf(new Serializable[]{lValueOf, numValueOf, new ArrayList(list), Boolean.TRUE, 0, 0, 0, 0, 0, Boolean.FALSE, Integer.valueOf(this.classGuid), Integer.valueOf(this.lastLoadIndex), 0, 0, 99}, 15));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void leaveChannelPressed(final TLRPC.Chat chat) {
        AlertsCreator.createClearOrDeleteDialogAlert(this, false, chat, null, false, false, false, new MessagesStorage.BooleanCallback() { // from class: ru.dahl.messenger.ui.wall.WallFragment$$ExternalSyntheticLambda0
            @Override // org.telegram.messenger.MessagesStorage.BooleanCallback
            public final void run(boolean z) {
                WallFragment.leaveChannelPressed$lambda$7(this.f$0, chat, z);
            }
        }, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void leaveChannelPressed$lambda$7(WallFragment wallFragment, TLRPC.Chat chat, boolean z) {
        WallViewModel wallViewModel = wallFragment.viewModel;
        if (wallViewModel != null) {
            wallViewModel.leaveChannel(chat.id);
        }
    }

    @Override // org.telegram.ui.ChatActivity
    protected void excludeChannel(TLRPC.Chat chat) {
        Intrinsics.checkNotNullParameter(chat, "chat");
        WallViewModel wallViewModel = this.viewModel;
        if (wallViewModel != null) {
            wallViewModel.excludeChannel(chat.id);
        }
        BulletinFactory.of(this).createSimpleBulletin(ContextCompat.getDrawable(getContext(), R.drawable.close_fill_24), LocaleController.getString(R.string.ChannelExcluded), AndroidUtilities.replaceTags(LocaleController.getString(R.string.ChannelExcludedInfo))).setOnClickListener(new View.OnClickListener() { // from class: ru.dahl.messenger.ui.wall.WallFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WallFragment.excludeChannel$lambda$8(this.f$0, view);
            }
        }).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void excludeChannel$lambda$8(WallFragment wallFragment, View view) {
        wallFragment.presentFragment(new WallSettingsActivity());
    }

    @Override // org.telegram.ui.ChatActivity, org.telegram.messenger.NotificationCenter.NotificationCenterDelegate
    public void didReceivedNotification(int i, int i2, Object... args) {
        WallViewModel wallViewModel;
        Intrinsics.checkNotNullParameter(args, "args");
        if (i == NotificationCenter.updateInterfaces) {
            onUnreadCounterChanged(args);
        } else if (i == NotificationCenter.didUpdateReactions) {
            onReactionsUpdated(args);
        } else if (i == NotificationCenter.didUpdateMessagesViews) {
            updateMessagesViews(args);
        } else if (i == NotificationCenter.didReceiveNewMessages) {
            Object obj = args[0];
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Long");
            if (DialogObject.isChannel(getMessagesController().getDialog(((Long) obj).longValue())) && (wallViewModel = this.viewModel) != null) {
                wallViewModel.loadNewMessages();
            }
        }
        super.didReceivedNotification(i, i2, Arrays.copyOf(args, args.length));
    }

    private final void onUnreadCounterChanged(Object[] objArr) {
        WallViewModel wallViewModel;
        Object obj = objArr[0];
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
        if (((Integer) obj).intValue() == MessagesController.UPDATE_MASK_READ_DIALOG_MESSAGE && (wallViewModel = this.viewModel) != null) {
            wallViewModel.onUnreadCounterChanged();
        }
    }

    private final void onReactionsUpdated(Object[] objArr) {
        Object obj = objArr[0];
        Long l = obj instanceof Long ? (Long) obj : null;
        if (l != null) {
            long jLongValue = l.longValue();
            Object obj2 = objArr[1];
            Integer num = obj2 instanceof Integer ? (Integer) obj2 : null;
            if (num != null) {
                int iIntValue = num.intValue();
                Object obj3 = objArr[2];
                TLRPC.TL_messageReactions tL_messageReactions = obj3 instanceof TLRPC.TL_messageReactions ? (TLRPC.TL_messageReactions) obj3 : null;
                if (tL_messageReactions == null) {
                    return;
                }
                WallViewModel wallViewModel = this.viewModel;
                IDahlMessage message = wallViewModel != null ? wallViewModel.getMessage(jLongValue, iIntValue) : null;
                MessageObject messageObject = message instanceof MessageObject ? (MessageObject) message : null;
                if (messageObject == null) {
                    return;
                }
                MessageObject.updateReactions(messageObject.messageOwner, tL_messageReactions);
                messageObject.forceUpdate = true;
                messageObject.reactionsChanged = true;
                updateMessageAnimated(messageObject, true);
            }
        }
    }

    private final void updateMessagesViews(Object[] objArr) {
        if (getDialogId() != 0) {
            return;
        }
        Iterator<T> it = WallRepository.Companion.currentInstance().getWallChannels().iterator();
        while (it.hasNext()) {
            setDialogId(((IDahlDialog) it.next()).getId());
            didReceivedNotification(NotificationCenter.didUpdateMessagesViews, 0, Arrays.copyOf(objArr, objArr.length));
        }
        setDialogId(0L);
    }
}
