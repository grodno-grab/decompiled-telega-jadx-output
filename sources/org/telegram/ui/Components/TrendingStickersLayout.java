package org.telegram.ui.Components;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.LongSparseArray;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.MediaDataController;
import org.telegram.messenger.MessageObject;
import org.telegram.messenger.NotificationCenter;
import org.telegram.messenger.R;
import org.telegram.messenger.UserConfig;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AdjustPanLayoutHelper;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.ActionBar.ThemeDescription;
import org.telegram.ui.Adapters.StickersSearchAdapter;
import org.telegram.ui.Cells.EmptyCell;
import org.telegram.ui.Cells.FeaturedStickerSetCell2;
import org.telegram.ui.Cells.FeaturedStickerSetInfoCell;
import org.telegram.ui.Cells.GraySectionCell;
import org.telegram.ui.Cells.StickerEmojiCell;
import org.telegram.ui.Components.RecyclerListView;
import org.telegram.ui.Components.StickersAlert;

/* JADX INFO: loaded from: classes6.dex */
public class TrendingStickersLayout extends FrameLayout implements NotificationCenter.NotificationCenterDelegate {
    private final TrendingStickersAdapter adapter;
    private final int currentAccount;
    private final Delegate delegate;
    ValueAnimator glueToTopAnimator;
    private boolean gluedToTop;
    private long hash;
    private float highlightProgress;
    private boolean ignoreLayout;
    private final LongSparseArray installingStickerSets;
    private final GridLayoutManager layoutManager;
    private final RecyclerListView listView;
    private boolean loaded;
    private boolean motionEventCatchedByListView;
    private RecyclerView.OnScrollListener onScrollListener;
    Paint paint;
    private BaseFragment parentFragment;
    private final TLRPC.StickerSetCovered[] primaryInstallingStickerSets;
    private final LongSparseArray removingStickerSets;
    private final Theme.ResourcesProvider resourcesProvider;
    private boolean scrollFromAnimator;
    private TLRPC.StickerSetCovered scrollToSet;
    private final StickersSearchAdapter searchAdapter;
    private final FrameLayout searchLayout;
    private final SearchField searchView;
    private final View shadowView;
    private boolean shadowVisible;
    private int topOffset;
    private boolean wasLayout;

    public static abstract class Delegate {
        private String[] lastSearchKeyboardLanguage = new String[0];

        public boolean canSchedule() {
            return false;
        }

        public boolean canSendSticker() {
            return false;
        }

        public boolean isInScheduleMode() {
            return false;
        }

        public boolean onListViewInterceptTouchEvent(RecyclerListView recyclerListView, MotionEvent motionEvent) {
            return false;
        }

        public boolean onListViewTouchEvent(RecyclerListView recyclerListView, RecyclerListView.OnItemClickListener onItemClickListener, MotionEvent motionEvent) {
            return false;
        }

        public void onStickerSelected(TLRPC.Document document, Object obj, boolean z, boolean z2, int i) {
        }

        public abstract void onStickerSetAdd(TLRPC.StickerSetCovered stickerSetCovered, boolean z);

        public abstract void onStickerSetRemove(TLRPC.StickerSetCovered stickerSetCovered);

        public String[] getLastSearchKeyboardLanguage() {
            return this.lastSearchKeyboardLanguage;
        }

        public void setLastSearchKeyboardLanguage(String[] strArr) {
            this.lastSearchKeyboardLanguage = strArr;
        }
    }

    public TrendingStickersLayout(Context context, Delegate delegate) {
        this(context, delegate, new TLRPC.StickerSetCovered[10], new LongSparseArray(), new LongSparseArray(), null, null);
    }

    public TrendingStickersLayout(Context context, final Delegate delegate, TLRPC.StickerSetCovered[] stickerSetCoveredArr, LongSparseArray longSparseArray, LongSparseArray longSparseArray2, TLRPC.StickerSetCovered stickerSetCovered, Theme.ResourcesProvider resourcesProvider) {
        super(context);
        int i = UserConfig.selectedAccount;
        this.currentAccount = i;
        this.highlightProgress = 1.0f;
        this.paint = new Paint();
        this.delegate = delegate;
        this.primaryInstallingStickerSets = stickerSetCoveredArr;
        this.installingStickerSets = longSparseArray;
        this.removingStickerSets = longSparseArray2;
        this.scrollToSet = stickerSetCovered;
        this.resourcesProvider = resourcesProvider;
        TrendingStickersAdapter trendingStickersAdapter = new TrendingStickersAdapter(context);
        this.adapter = trendingStickersAdapter;
        this.searchAdapter = new StickersSearchAdapter(context, new StickersSearchAdapter.Delegate() { // from class: org.telegram.ui.Components.TrendingStickersLayout.1
            @Override // org.telegram.ui.Adapters.StickersSearchAdapter.Delegate
            public void onSearchStart() {
                TrendingStickersLayout.this.searchView.getProgressDrawable().startAnimation();
            }

            @Override // org.telegram.ui.Adapters.StickersSearchAdapter.Delegate
            public void onSearchStop() {
                TrendingStickersLayout.this.searchView.getProgressDrawable().stopAnimation();
            }

            /* JADX WARN: Removed duplicated region for block: B:6:0x001c  */
            @Override // org.telegram.ui.Adapters.StickersSearchAdapter.Delegate
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void setAdapterVisible(boolean r4) {
                /*
                    r3 = this;
                    if (r4 == 0) goto L1c
                    org.telegram.ui.Components.TrendingStickersLayout r0 = org.telegram.ui.Components.TrendingStickersLayout.this
                    org.telegram.ui.Components.RecyclerListView r0 = org.telegram.ui.Components.TrendingStickersLayout.m9915$$Nest$fgetlistView(r0)
                    androidx.recyclerview.widget.RecyclerView$Adapter r0 = r0.getAdapter()
                    org.telegram.ui.Components.TrendingStickersLayout r1 = org.telegram.ui.Components.TrendingStickersLayout.this
                    org.telegram.ui.Adapters.StickersSearchAdapter r2 = org.telegram.ui.Components.TrendingStickersLayout.m9922$$Nest$fgetsearchAdapter(r1)
                    if (r0 == r2) goto L1c
                    org.telegram.ui.Components.RecyclerListView r4 = org.telegram.ui.Components.TrendingStickersLayout.m9915$$Nest$fgetlistView(r1)
                    r4.setAdapter(r2)
                    goto L37
                L1c:
                    if (r4 != 0) goto L68
                    org.telegram.ui.Components.TrendingStickersLayout r4 = org.telegram.ui.Components.TrendingStickersLayout.this
                    org.telegram.ui.Components.RecyclerListView r4 = org.telegram.ui.Components.TrendingStickersLayout.m9915$$Nest$fgetlistView(r4)
                    androidx.recyclerview.widget.RecyclerView$Adapter r4 = r4.getAdapter()
                    org.telegram.ui.Components.TrendingStickersLayout r0 = org.telegram.ui.Components.TrendingStickersLayout.this
                    org.telegram.ui.Components.TrendingStickersLayout$TrendingStickersAdapter r1 = org.telegram.ui.Components.TrendingStickersLayout.m9908$$Nest$fgetadapter(r0)
                    if (r4 == r1) goto L68
                    org.telegram.ui.Components.RecyclerListView r4 = org.telegram.ui.Components.TrendingStickersLayout.m9915$$Nest$fgetlistView(r0)
                    r4.setAdapter(r1)
                L37:
                    org.telegram.ui.Components.TrendingStickersLayout r4 = org.telegram.ui.Components.TrendingStickersLayout.this
                    org.telegram.ui.Components.RecyclerListView r4 = org.telegram.ui.Components.TrendingStickersLayout.m9915$$Nest$fgetlistView(r4)
                    androidx.recyclerview.widget.RecyclerView$Adapter r4 = r4.getAdapter()
                    int r4 = r4.getItemCount()
                    if (r4 <= 0) goto L68
                    org.telegram.ui.Components.TrendingStickersLayout r4 = org.telegram.ui.Components.TrendingStickersLayout.this
                    androidx.recyclerview.widget.GridLayoutManager r0 = org.telegram.ui.Components.TrendingStickersLayout.m9914$$Nest$fgetlayoutManager(r4)
                    org.telegram.ui.Components.RecyclerListView r4 = org.telegram.ui.Components.TrendingStickersLayout.m9915$$Nest$fgetlistView(r4)
                    int r4 = r4.getPaddingTop()
                    int r4 = -r4
                    r1 = 1114112000(0x42680000, float:58.0)
                    int r1 = org.telegram.messenger.AndroidUtilities.dp(r1)
                    int r4 = r4 + r1
                    org.telegram.ui.Components.TrendingStickersLayout r1 = org.telegram.ui.Components.TrendingStickersLayout.this
                    int r1 = org.telegram.ui.Components.TrendingStickersLayout.m9924$$Nest$fgettopOffset(r1)
                    int r4 = r4 + r1
                    r1 = 0
                    r0.scrollToPositionWithOffset(r1, r4, r1)
                L68:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.TrendingStickersLayout.AnonymousClass1.setAdapterVisible(boolean):void");
            }

            @Override // org.telegram.ui.Adapters.StickersSearchAdapter.Delegate
            public void onStickerSetAdd(TLRPC.StickerSetCovered stickerSetCovered2, boolean z) {
                delegate.onStickerSetAdd(stickerSetCovered2, z);
            }

            @Override // org.telegram.ui.Adapters.StickersSearchAdapter.Delegate
            public void onStickerSetRemove(TLRPC.StickerSetCovered stickerSetCovered2) {
                delegate.onStickerSetRemove(stickerSetCovered2);
            }

            @Override // org.telegram.ui.Adapters.StickersSearchAdapter.Delegate
            public int getStickersPerRow() {
                return TrendingStickersLayout.this.adapter.stickersPerRow;
            }

            @Override // org.telegram.ui.Adapters.StickersSearchAdapter.Delegate
            public String[] getLastSearchKeyboardLanguage() {
                return delegate.getLastSearchKeyboardLanguage();
            }

            @Override // org.telegram.ui.Adapters.StickersSearchAdapter.Delegate
            public void setLastSearchKeyboardLanguage(String[] strArr) {
                delegate.setLastSearchKeyboardLanguage(strArr);
            }
        }, stickerSetCoveredArr, longSparseArray, longSparseArray2, resourcesProvider);
        FrameLayout frameLayout = new FrameLayout(context);
        this.searchLayout = frameLayout;
        frameLayout.setBackgroundColor(getThemedColor(Theme.key_dialogBackground));
        SearchField searchField = new SearchField(context, true, resourcesProvider) { // from class: org.telegram.ui.Components.TrendingStickersLayout.2
            @Override // org.telegram.ui.Components.SearchField
            public void onTextChange(String str) {
                TrendingStickersLayout.this.searchAdapter.search(str);
            }
        };
        this.searchView = searchField;
        searchField.setHint(LocaleController.getString(R.string.SearchTrendingStickersHint));
        frameLayout.addView(searchField, LayoutHelper.createFrame(-1, -1, 48));
        RecyclerListView recyclerListView = new RecyclerListView(context) { // from class: org.telegram.ui.Components.TrendingStickersLayout.3
            @Override // org.telegram.ui.Components.RecyclerListView, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
            public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
                return super.onInterceptTouchEvent(motionEvent) || delegate.onListViewInterceptTouchEvent(this, motionEvent);
            }

            @Override // org.telegram.ui.Components.RecyclerListView, android.view.ViewGroup, android.view.View
            public boolean dispatchTouchEvent(MotionEvent motionEvent) {
                TrendingStickersLayout.this.motionEventCatchedByListView = true;
                return super.dispatchTouchEvent(motionEvent);
            }

            @Override // org.telegram.ui.Components.RecyclerListView, androidx.recyclerview.widget.RecyclerView, android.view.View
            public boolean onTouchEvent(MotionEvent motionEvent) {
                if (TrendingStickersLayout.this.glueToTopAnimator != null) {
                    return false;
                }
                return super.onTouchEvent(motionEvent);
            }

            @Override // org.telegram.ui.Components.RecyclerListView, androidx.recyclerview.widget.RecyclerView, android.view.View, android.view.ViewParent
            public void requestLayout() {
                if (TrendingStickersLayout.this.ignoreLayout) {
                    return;
                }
                super.requestLayout();
            }

            @Override // org.telegram.ui.Components.RecyclerListView
            protected boolean allowSelectChildAtPosition(float f, float f2) {
                return f2 >= ((float) (TrendingStickersLayout.this.topOffset + AndroidUtilities.dp(58.0f)));
            }
        };
        this.listView = recyclerListView;
        final RecyclerListView.OnItemClickListener onItemClickListener = new RecyclerListView.OnItemClickListener() { // from class: org.telegram.ui.Components.TrendingStickersLayout$$ExternalSyntheticLambda0
            @Override // org.telegram.ui.Components.RecyclerListView.OnItemClickListener
            public final void onItemClick(View view, int i2) {
                this.f$0.lambda$new$0(view, i2);
            }
        };
        recyclerListView.setOnTouchListener(new View.OnTouchListener() { // from class: org.telegram.ui.Components.TrendingStickersLayout$$ExternalSyntheticLambda1
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return this.f$0.lambda$new$1(delegate, onItemClickListener, view, motionEvent);
            }
        });
        recyclerListView.setOverScrollMode(2);
        recyclerListView.setClipToPadding(false);
        recyclerListView.setItemAnimator(null);
        recyclerListView.setLayoutAnimation(null);
        FillLastGridLayoutManager fillLastGridLayoutManager = new FillLastGridLayoutManager(context, 5, AndroidUtilities.dp(58.0f), recyclerListView) { // from class: org.telegram.ui.Components.TrendingStickersLayout.4
            @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public boolean supportsPredictiveItemAnimations() {
                return false;
            }

            @Override // androidx.recyclerview.widget.LinearLayoutManager
            protected boolean isLayoutRTL() {
                return LocaleController.isRTL;
            }

            @Override // org.telegram.ui.Components.FillLastGridLayoutManager
            protected boolean shouldCalcLastItemHeight() {
                return TrendingStickersLayout.this.listView.getAdapter() == TrendingStickersLayout.this.searchAdapter;
            }

            @Override // androidx.recyclerview.widget.GridLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public int scrollVerticallyBy(int i2, RecyclerView.Recycler recycler, RecyclerView.State state) {
                int i3;
                View viewFindViewByPosition;
                TrendingStickersLayout trendingStickersLayout = TrendingStickersLayout.this;
                if (trendingStickersLayout.scrollFromAnimator) {
                    return super.scrollVerticallyBy(i2, recycler, state);
                }
                int i4 = 0;
                if (trendingStickersLayout.glueToTopAnimator != null) {
                    return 0;
                }
                if (trendingStickersLayout.gluedToTop) {
                    while (true) {
                        i3 = 1;
                        if (i4 >= getChildCount()) {
                            break;
                        }
                        int childAdapterPosition = TrendingStickersLayout.this.listView.getChildAdapterPosition(getChildAt(i4));
                        if (childAdapterPosition < 1) {
                            i3 = childAdapterPosition;
                            break;
                        }
                        i4++;
                    }
                    if (i3 == 0 && (viewFindViewByPosition = TrendingStickersLayout.this.layoutManager.findViewByPosition(i3)) != null && viewFindViewByPosition.getTop() - i2 > AndroidUtilities.dp(58.0f)) {
                        i2 = viewFindViewByPosition.getTop() - AndroidUtilities.dp(58.0f);
                    }
                }
                return super.scrollVerticallyBy(i2, recycler, state);
            }
        };
        this.layoutManager = fillLastGridLayoutManager;
        recyclerListView.setLayoutManager(fillLastGridLayoutManager);
        fillLastGridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: org.telegram.ui.Components.TrendingStickersLayout.5
            @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
            public int getSpanSize(int i2) {
                RecyclerView.Adapter adapter = TrendingStickersLayout.this.listView.getAdapter();
                TrendingStickersLayout trendingStickersLayout = TrendingStickersLayout.this;
                TrendingStickersAdapter trendingStickersAdapter2 = trendingStickersLayout.adapter;
                if (adapter == trendingStickersAdapter2) {
                    if ((trendingStickersAdapter2.cache.get(i2) instanceof Integer) || i2 >= TrendingStickersLayout.this.adapter.totalItems) {
                        return TrendingStickersLayout.this.adapter.stickersPerRow;
                    }
                    return 1;
                }
                return trendingStickersLayout.searchAdapter.getSpanSize(i2);
            }
        });
        recyclerListView.setOnScrollListener(new RecyclerView.OnScrollListener() { // from class: org.telegram.ui.Components.TrendingStickersLayout.6
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView, int i2, int i3) {
                TrendingStickersLayout trendingStickersLayout = TrendingStickersLayout.this;
                RecyclerView.OnScrollListener onScrollListener = trendingStickersLayout.onScrollListener;
                if (onScrollListener != null) {
                    onScrollListener.onScrolled(trendingStickersLayout.listView, i2, i3);
                }
                if (i3 > 0) {
                    RecyclerView.Adapter adapter = TrendingStickersLayout.this.listView.getAdapter();
                    TrendingStickersLayout trendingStickersLayout2 = TrendingStickersLayout.this;
                    TrendingStickersAdapter trendingStickersAdapter2 = trendingStickersLayout2.adapter;
                    if (adapter != trendingStickersAdapter2 || !trendingStickersLayout2.loaded || trendingStickersAdapter2.loadingMore || trendingStickersAdapter2.endReached) {
                        return;
                    }
                    if (trendingStickersLayout2.layoutManager.findLastVisibleItemPosition() >= (TrendingStickersLayout.this.adapter.getItemCount() - ((trendingStickersAdapter2.stickersPerRow + 1) * 10)) - 1) {
                        TrendingStickersLayout.this.adapter.loadMoreStickerSets();
                    }
                }
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrollStateChanged(RecyclerView recyclerView, int i2) {
                RecyclerView.OnScrollListener onScrollListener = TrendingStickersLayout.this.onScrollListener;
                if (onScrollListener != null) {
                    onScrollListener.onScrollStateChanged(recyclerView, i2);
                }
            }
        });
        recyclerListView.setAdapter(trendingStickersAdapter);
        recyclerListView.setOnItemClickListener(onItemClickListener);
        addView(recyclerListView, LayoutHelper.createFrame(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 0.0f));
        View view = new View(context);
        this.shadowView = view;
        view.setBackgroundColor(getThemedColor(Theme.key_dialogShadowLine));
        view.setAlpha(0.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, AndroidUtilities.getShadowHeight());
        layoutParams.topMargin = AndroidUtilities.dp(58.0f);
        addView(view, layoutParams);
        addView(frameLayout, LayoutHelper.createFrame(-1, 58, 51));
        updateColors();
        NotificationCenter notificationCenter = NotificationCenter.getInstance(i);
        notificationCenter.addObserver(this, NotificationCenter.stickersDidLoad);
        notificationCenter.addObserver(this, NotificationCenter.featuredStickersDidLoad);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(View view, int i) {
        TLRPC.StickerSetCovered setForPosition;
        RecyclerView.Adapter adapter = this.listView.getAdapter();
        StickersSearchAdapter stickersSearchAdapter = this.searchAdapter;
        if (adapter == stickersSearchAdapter) {
            setForPosition = stickersSearchAdapter.getSetForPosition(i);
        } else {
            TrendingStickersAdapter trendingStickersAdapter = this.adapter;
            setForPosition = i < trendingStickersAdapter.totalItems ? (TLRPC.StickerSetCovered) trendingStickersAdapter.positionsToSets.get(i) : null;
        }
        if (setForPosition != null) {
            showStickerSet(setForPosition.set);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$new$1(Delegate delegate, RecyclerListView.OnItemClickListener onItemClickListener, View view, MotionEvent motionEvent) {
        return delegate.onListViewTouchEvent(this.listView, onItemClickListener, motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        Integer num;
        super.onLayout(z, i, i2, i3, i4);
        if (this.wasLayout) {
            return;
        }
        this.wasLayout = true;
        this.adapter.refreshStickerSets();
        TLRPC.StickerSetCovered stickerSetCovered = this.scrollToSet;
        if (stickerSetCovered == null || (num = (Integer) this.adapter.setsToPosition.get(stickerSetCovered)) == null) {
            return;
        }
        this.layoutManager.scrollToPositionWithOffset(num.intValue(), (-this.listView.getPaddingTop()) + AndroidUtilities.dp(58.0f));
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        int y;
        int y2;
        float f = this.highlightProgress;
        if (f != 0.0f && this.scrollToSet != null) {
            float f2 = f - 0.0053333333f;
            this.highlightProgress = f2;
            if (f2 < 0.0f) {
                this.highlightProgress = 0.0f;
            } else {
                invalidate();
            }
            Integer num = (Integer) this.adapter.setsToPosition.get(this.scrollToSet);
            if (num != null) {
                View viewFindViewByPosition = this.layoutManager.findViewByPosition(num.intValue());
                if (viewFindViewByPosition != null) {
                    y = (int) viewFindViewByPosition.getY();
                    y2 = ((int) viewFindViewByPosition.getY()) + viewFindViewByPosition.getMeasuredHeight();
                } else {
                    y = -1;
                    y2 = -1;
                }
                View viewFindViewByPosition2 = this.layoutManager.findViewByPosition(num.intValue() + 1);
                if (viewFindViewByPosition2 != null) {
                    if (viewFindViewByPosition == null) {
                        y = (int) viewFindViewByPosition2.getY();
                    }
                    y2 = ((int) viewFindViewByPosition2.getY()) + viewFindViewByPosition2.getMeasuredHeight();
                }
                if (viewFindViewByPosition != null || viewFindViewByPosition2 != null) {
                    this.paint.setColor(Theme.getColor(Theme.key_featuredStickers_addButton));
                    float f3 = this.highlightProgress;
                    this.paint.setAlpha((int) ((f3 < 0.06f ? f3 / 0.06f : 1.0f) * 25.5f));
                    canvas.drawRect(0.0f, y, getMeasuredWidth(), y2, this.paint);
                }
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        updateLastItemInAdapter();
        this.wasLayout = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        this.motionEventCatchedByListView = false;
        boolean zDispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        if (!this.motionEventCatchedByListView) {
            MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
            this.listView.dispatchTouchEvent(motionEventObtain);
            motionEventObtain.recycle();
        }
        return zDispatchTouchEvent;
    }

    private void showStickerSet(TLRPC.StickerSet stickerSet) {
        showStickerSet(stickerSet, null);
    }

    public void showStickerSet(TLRPC.StickerSet stickerSet, TLRPC.InputStickerSet inputStickerSet) {
        if (stickerSet != null) {
            inputStickerSet = new TLRPC.TL_inputStickerSetID();
            inputStickerSet.access_hash = stickerSet.access_hash;
            inputStickerSet.id = stickerSet.id;
        }
        if (inputStickerSet != null) {
            showStickerSet(inputStickerSet);
        }
    }

    private void showStickerSet(final TLRPC.InputStickerSet inputStickerSet) {
        StickersAlert stickersAlert = new StickersAlert(getContext(), this.parentFragment, inputStickerSet, null, this.delegate.canSendSticker() ? new StickersAlert.StickersAlertDelegate() { // from class: org.telegram.ui.Components.TrendingStickersLayout.7
            @Override // org.telegram.ui.Components.StickersAlert.StickersAlertDelegate
            /* JADX INFO: renamed from: onStickerSelected */
            public void lambda$onStickerSelected$75(TLRPC.Document document, String str, Object obj, MessageObject.SendAnimationData sendAnimationData, boolean z, boolean z2, int i, int i2) {
                TrendingStickersLayout.this.delegate.onStickerSelected(document, obj, z, z2, i);
            }

            @Override // org.telegram.ui.Components.StickersAlert.StickersAlertDelegate
            public boolean canSchedule() {
                return TrendingStickersLayout.this.delegate.canSchedule();
            }

            @Override // org.telegram.ui.Components.StickersAlert.StickersAlertDelegate
            public boolean isInScheduleMode() {
                return TrendingStickersLayout.this.delegate.isInScheduleMode();
            }
        } : null, this.resourcesProvider, false);
        stickersAlert.setShowTooltipWhenToggle(false);
        stickersAlert.setInstallDelegate(new StickersAlert.StickersAlertInstallDelegate() { // from class: org.telegram.ui.Components.TrendingStickersLayout.8
            @Override // org.telegram.ui.Components.StickersAlert.StickersAlertInstallDelegate
            public void onStickerSetUninstalled() {
            }

            @Override // org.telegram.ui.Components.StickersAlert.StickersAlertInstallDelegate
            public void onStickerSetInstalled() {
                RecyclerView.Adapter adapter = TrendingStickersLayout.this.listView.getAdapter();
                TrendingStickersLayout trendingStickersLayout = TrendingStickersLayout.this;
                if (adapter == trendingStickersLayout.adapter) {
                    for (int i = 0; i < TrendingStickersLayout.this.adapter.sets.size(); i++) {
                        TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) TrendingStickersLayout.this.adapter.sets.get(i);
                        if (stickerSetCovered.set.id == inputStickerSet.id) {
                            TrendingStickersLayout.this.adapter.installStickerSet(stickerSetCovered, null);
                            return;
                        }
                    }
                    return;
                }
                trendingStickersLayout.searchAdapter.installStickerSet(inputStickerSet);
            }
        });
        this.parentFragment.showDialog(stickersAlert);
    }

    public void recycle() {
        NotificationCenter notificationCenter = NotificationCenter.getInstance(this.currentAccount);
        notificationCenter.removeObserver(this, NotificationCenter.stickersDidLoad);
        notificationCenter.removeObserver(this, NotificationCenter.featuredStickersDidLoad);
    }

    @Override // org.telegram.messenger.NotificationCenter.NotificationCenterDelegate
    public void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == NotificationCenter.stickersDidLoad) {
            if (((Integer) objArr[0]).intValue() == 0) {
                if (this.loaded) {
                    updateVisibleTrendingSets();
                    return;
                } else {
                    this.adapter.refreshStickerSets();
                    return;
                }
            }
            return;
        }
        if (i == NotificationCenter.featuredStickersDidLoad) {
            if (this.hash != MediaDataController.getInstance(this.currentAccount).getFeaturedStickersHashWithoutUnread(false)) {
                this.loaded = false;
            }
            if (this.loaded) {
                updateVisibleTrendingSets();
            } else {
                this.adapter.refreshStickerSets();
            }
        }
    }

    public void setOnScrollListener(RecyclerView.OnScrollListener onScrollListener) {
        this.onScrollListener = onScrollListener;
    }

    public void setParentFragment(BaseFragment baseFragment) {
        this.parentFragment = baseFragment;
    }

    public void setContentViewPaddingTop(int i) {
        int iDp = i + AndroidUtilities.dp(58.0f);
        if (this.listView.getPaddingTop() != iDp) {
            this.ignoreLayout = true;
            this.listView.setPadding(0, iDp, 0, 0);
            this.ignoreLayout = false;
        }
    }

    private void updateLastItemInAdapter() {
        this.listView.getAdapter().notifyItemChanged(r0.getItemCount() - 1);
    }

    public int getContentTopOffset() {
        return this.topOffset;
    }

    public boolean update() {
        if (this.listView.getChildCount() <= 0) {
            int paddingTop = this.listView.getPaddingTop();
            this.topOffset = paddingTop;
            this.listView.setTopGlowOffset(paddingTop);
            this.searchLayout.setTranslationY(this.topOffset);
            this.shadowView.setTranslationY(this.topOffset);
            setShadowVisible(false);
            return true;
        }
        View childAt = this.listView.getChildAt(0);
        for (int i = 1; i < this.listView.getChildCount(); i++) {
            View childAt2 = this.listView.getChildAt(i);
            if (childAt2.getTop() < childAt.getTop()) {
                childAt = childAt2;
            }
        }
        RecyclerListView.Holder holder = (RecyclerListView.Holder) this.listView.findContainingViewHolder(childAt);
        int top = childAt.getTop() - AndroidUtilities.dp(58.0f);
        int i2 = (top <= 0 || holder == null || holder.getAdapterPosition() != 0) ? 0 : top;
        setShadowVisible(top < 0);
        if (this.topOffset == i2) {
            return false;
        }
        this.topOffset = i2;
        this.listView.setTopGlowOffset(i2 + AndroidUtilities.dp(58.0f));
        this.searchLayout.setTranslationY(this.topOffset);
        this.shadowView.setTranslationY(this.topOffset);
        return true;
    }

    private void updateVisibleTrendingSets() {
        RecyclerView.Adapter adapter = this.listView.getAdapter();
        if (adapter != null) {
            adapter.notifyItemRangeChanged(0, adapter.getItemCount(), 0);
        }
    }

    private void setShadowVisible(boolean z) {
        if (this.shadowVisible != z) {
            this.shadowVisible = z;
            this.shadowView.animate().alpha(z ? 1.0f : 0.0f).setDuration(200L).start();
        }
    }

    public void updateColors() {
        RecyclerView.Adapter adapter = this.listView.getAdapter();
        TrendingStickersAdapter trendingStickersAdapter = this.adapter;
        if (adapter == trendingStickersAdapter) {
            trendingStickersAdapter.updateColors(this.listView);
        } else {
            this.searchAdapter.updateColors(this.listView);
        }
    }

    public void getThemeDescriptions(List list, ThemeDescription.ThemeDescriptionDelegate themeDescriptionDelegate) {
        this.searchView.getThemeDescriptions(list);
        this.adapter.getThemeDescriptions(list, this.listView, themeDescriptionDelegate);
        this.searchAdapter.getThemeDescriptions(list, this.listView, themeDescriptionDelegate);
        list.add(new ThemeDescription(this.shadowView, ThemeDescription.FLAG_BACKGROUND, null, null, null, null, Theme.key_dialogShadowLine));
        list.add(new ThemeDescription(this.searchLayout, ThemeDescription.FLAG_BACKGROUND, null, null, null, null, Theme.key_dialogBackground));
    }

    public void glueToTop(boolean z) {
        this.gluedToTop = z;
        if (z) {
            if (getContentTopOffset() <= 0 || this.glueToTopAnimator != null) {
                return;
            }
            final int contentTopOffset = getContentTopOffset();
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.glueToTopAnimator = valueAnimatorOfFloat;
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: org.telegram.ui.Components.TrendingStickersLayout.9
                int dy = 0;

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator) {
                    int iFloatValue = (int) (contentTopOffset * ((Float) valueAnimator.getAnimatedValue()).floatValue());
                    TrendingStickersLayout trendingStickersLayout = TrendingStickersLayout.this;
                    trendingStickersLayout.scrollFromAnimator = true;
                    trendingStickersLayout.listView.scrollBy(0, iFloatValue - this.dy);
                    TrendingStickersLayout.this.scrollFromAnimator = false;
                    this.dy = iFloatValue;
                }
            });
            this.glueToTopAnimator.addListener(new AnimatorListenerAdapter() { // from class: org.telegram.ui.Components.TrendingStickersLayout.10
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    TrendingStickersLayout.this.glueToTopAnimator = null;
                }
            });
            this.glueToTopAnimator.setDuration(250L);
            this.glueToTopAnimator.setInterpolator(AdjustPanLayoutHelper.keyboardInterpolator);
            this.glueToTopAnimator.start();
            return;
        }
        ValueAnimator valueAnimator = this.glueToTopAnimator;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.glueToTopAnimator.cancel();
            this.glueToTopAnimator = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    class TrendingStickersAdapter extends RecyclerListView.SelectionAdapter {
        private final Context context;
        private boolean endReached;
        private boolean loadingMore;
        private int totalItems;
        private final SparseArray cache = new SparseArray();
        private final ArrayList sets = new ArrayList();
        private final SparseArray positionsToSets = new SparseArray();
        private final HashMap setsToPosition = new HashMap();
        private final ArrayList otherPacks = new ArrayList();
        private int stickersPerRow = 5;

        public TrendingStickersAdapter(Context context) {
            this.context = context;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.totalItems + 1;
        }

        @Override // org.telegram.ui.Components.RecyclerListView.SelectionAdapter
        public boolean isEnabled(RecyclerView.ViewHolder viewHolder) {
            return viewHolder.getItemViewType() == 5;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemViewType(int i) {
            if (i == getItemCount() - 1) {
                return 3;
            }
            Object obj = this.cache.get(i);
            if (obj == null) {
                return 1;
            }
            if (obj instanceof TLRPC.Document) {
                return 0;
            }
            return obj.equals(-1) ? 4 : 2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onCreateViewHolder$0(View view) {
            FeaturedStickerSetInfoCell featuredStickerSetInfoCell = (FeaturedStickerSetInfoCell) view.getParent();
            TLRPC.StickerSetCovered stickerSet = featuredStickerSetInfoCell.getStickerSet();
            if (TrendingStickersLayout.this.installingStickerSets.indexOfKey(stickerSet.set.id) >= 0 || TrendingStickersLayout.this.removingStickerSets.indexOfKey(stickerSet.set.id) >= 0) {
                return;
            }
            if (featuredStickerSetInfoCell.isInstalled()) {
                TrendingStickersLayout.this.removingStickerSets.put(stickerSet.set.id, stickerSet);
                TrendingStickersLayout.this.delegate.onStickerSetRemove(stickerSet);
            } else {
                installStickerSet(stickerSet, featuredStickerSetInfoCell);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
            View view;
            View emptyCell;
            if (i == 0) {
                StickerEmojiCell stickerEmojiCell = new StickerEmojiCell(this, this.context, false, TrendingStickersLayout.this.resourcesProvider) { // from class: org.telegram.ui.Components.TrendingStickersLayout.TrendingStickersAdapter.1
                    @Override // android.widget.FrameLayout, android.view.View
                    public void onMeasure(int i2, int i3) {
                        super.onMeasure(i2, View.MeasureSpec.makeMeasureSpec(AndroidUtilities.dp(82.0f), TLObject.FLAG_30));
                    }
                };
                stickerEmojiCell.getImageView().setLayerNum(3);
                view = stickerEmojiCell;
            } else {
                if (i == 1) {
                    emptyCell = new EmptyCell(this.context);
                } else if (i == 2) {
                    FeaturedStickerSetInfoCell featuredStickerSetInfoCell = new FeaturedStickerSetInfoCell(this.context, 17, true, true, TrendingStickersLayout.this.resourcesProvider);
                    featuredStickerSetInfoCell.setAddOnClickListener(new View.OnClickListener() { // from class: org.telegram.ui.Components.TrendingStickersLayout$TrendingStickersAdapter$$ExternalSyntheticLambda1
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            this.f$0.lambda$onCreateViewHolder$0(view2);
                        }
                    });
                    emptyCell = featuredStickerSetInfoCell;
                } else if (i == 3) {
                    emptyCell = new View(this.context);
                } else if (i == 4) {
                    emptyCell = new GraySectionCell(this.context, TrendingStickersLayout.this.resourcesProvider);
                } else if (i != 5) {
                    emptyCell = null;
                } else {
                    FeaturedStickerSetCell2 featuredStickerSetCell2 = new FeaturedStickerSetCell2(this.context, TrendingStickersLayout.this.resourcesProvider);
                    featuredStickerSetCell2.setAddOnClickListener(new View.OnClickListener() { // from class: org.telegram.ui.Components.TrendingStickersLayout$TrendingStickersAdapter$$ExternalSyntheticLambda0
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            this.f$0.lambda$onCreateViewHolder$1(view2);
                        }
                    });
                    featuredStickerSetCell2.getImageView().setLayerNum(3);
                    view = featuredStickerSetCell2;
                }
                return new RecyclerListView.Holder(emptyCell);
            }
            emptyCell = view;
            return new RecyclerListView.Holder(emptyCell);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onCreateViewHolder$1(View view) {
            FeaturedStickerSetCell2 featuredStickerSetCell2 = (FeaturedStickerSetCell2) view.getParent();
            TLRPC.StickerSetCovered stickerSet = featuredStickerSetCell2.getStickerSet();
            if (TrendingStickersLayout.this.installingStickerSets.indexOfKey(stickerSet.set.id) >= 0 || TrendingStickersLayout.this.removingStickerSets.indexOfKey(stickerSet.set.id) >= 0) {
                return;
            }
            if (featuredStickerSetCell2.isInstalled()) {
                TrendingStickersLayout.this.removingStickerSets.put(stickerSet.set.id, stickerSet);
                TrendingStickersLayout.this.delegate.onStickerSetRemove(stickerSet);
            } else {
                installStickerSet(stickerSet, featuredStickerSetCell2);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
            int itemViewType = viewHolder.getItemViewType();
            if (itemViewType == 0) {
                ((StickerEmojiCell) viewHolder.itemView).setSticker((TLRPC.Document) this.cache.get(i), this.positionsToSets.get(i), false);
            } else {
                if (itemViewType == 1) {
                    ((EmptyCell) viewHolder.itemView).setHeight(AndroidUtilities.dp(82.0f));
                    return;
                }
                if (itemViewType != 2) {
                    if (itemViewType == 4) {
                        ((GraySectionCell) viewHolder.itemView).setText(LocaleController.getString(R.string.OtherStickers));
                        return;
                    } else if (itemViewType != 5) {
                        return;
                    }
                }
                bindStickerSetCell(viewHolder.itemView, i, false);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i, List list) {
            if (list.contains(0)) {
                int itemViewType = viewHolder.getItemViewType();
                if (itemViewType == 2 || itemViewType == 5) {
                    bindStickerSetCell(viewHolder.itemView, i, true);
                    return;
                }
                return;
            }
            super.onBindViewHolder(viewHolder, i, list);
        }

        /* JADX WARN: Removed duplicated region for block: B:56:0x0136  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private void bindStickerSetCell(android.view.View r12, int r13, boolean r14) {
            /*
                Method dump skipped, instruction units count: 315
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.TrendingStickersLayout.TrendingStickersAdapter.bindStickerSetCell(android.view.View, int, boolean):void");
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0051, code lost:
        
            r1 = 0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0052, code lost:
        
            r2 = r6.this$0.primaryInstallingStickerSets;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x005a, code lost:
        
            if (r1 >= r2.length) goto L49;
         */
        /* JADX WARN: Code restructure failed: missing block: B:20:0x005e, code lost:
        
            if (r2[r1] != null) goto L22;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0060, code lost:
        
            r2[r1] = r7;
            r1 = true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x0064, code lost:
        
            r1 = r1 + 1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x0067, code lost:
        
            r1 = false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x0068, code lost:
        
            if (r1 != false) goto L32;
         */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x006a, code lost:
        
            if (r8 == null) goto L32;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x006e, code lost:
        
            if ((r8 instanceof org.telegram.ui.Cells.FeaturedStickerSetCell2) == false) goto L29;
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x0070, code lost:
        
            ((org.telegram.ui.Cells.FeaturedStickerSetCell2) r8).setDrawProgress(true, true);
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x0079, code lost:
        
            if ((r8 instanceof org.telegram.ui.Cells.FeaturedStickerSetInfoCell) == false) goto L32;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x007b, code lost:
        
            ((org.telegram.ui.Cells.FeaturedStickerSetInfoCell) r8).setAddDrawProgress(true, true);
         */
        /* JADX WARN: Code restructure failed: missing block: B:32:0x0081, code lost:
        
            r6.this$0.installingStickerSets.put(r7.set.id, r7);
         */
        /* JADX WARN: Code restructure failed: missing block: B:33:0x008e, code lost:
        
            if (r8 == null) goto L35;
         */
        /* JADX WARN: Code restructure failed: missing block: B:34:0x0090, code lost:
        
            r6.this$0.delegate.onStickerSetAdd(r7, r1);
         */
        /* JADX WARN: Code restructure failed: missing block: B:35:0x009a, code lost:
        
            r8 = r6.positionsToSets.size();
            r1 = 0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:36:0x00a1, code lost:
        
            if (r1 >= r8) goto L51;
         */
        /* JADX WARN: Code restructure failed: missing block: B:37:0x00a3, code lost:
        
            r2 = (org.telegram.tgnet.TLRPC.StickerSetCovered) r6.positionsToSets.get(r1);
         */
        /* JADX WARN: Code restructure failed: missing block: B:38:0x00ab, code lost:
        
            if (r2 == null) goto L53;
         */
        /* JADX WARN: Code restructure failed: missing block: B:40:0x00b7, code lost:
        
            if (r2.set.id != r7.set.id) goto L54;
         */
        /* JADX WARN: Code restructure failed: missing block: B:41:0x00b9, code lost:
        
            notifyItemChanged(r1, 0);
         */
        /* JADX WARN: Code restructure failed: missing block: B:42:0x00c1, code lost:
        
            r1 = r1 + 1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:43:0x00c4, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:55:?, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:56:?, code lost:
        
            return;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void installStickerSet(org.telegram.tgnet.TLRPC.StickerSetCovered r7, android.view.View r8) {
            /*
                r6 = this;
                r0 = 0
                r1 = r0
            L2:
                org.telegram.ui.Components.TrendingStickersLayout r2 = org.telegram.ui.Components.TrendingStickersLayout.this
                org.telegram.tgnet.TLRPC$StickerSetCovered[] r3 = org.telegram.ui.Components.TrendingStickersLayout.m9918$$Nest$fgetprimaryInstallingStickerSets(r2)
                int r4 = r3.length
                if (r1 >= r4) goto L51
                r3 = r3[r1]
                if (r3 == 0) goto L4e
                int r2 = org.telegram.ui.Components.TrendingStickersLayout.m9909$$Nest$fgetcurrentAccount(r2)
                org.telegram.messenger.MediaDataController r2 = org.telegram.messenger.MediaDataController.getInstance(r2)
                org.telegram.ui.Components.TrendingStickersLayout r3 = org.telegram.ui.Components.TrendingStickersLayout.this
                org.telegram.tgnet.TLRPC$StickerSetCovered[] r3 = org.telegram.ui.Components.TrendingStickersLayout.m9918$$Nest$fgetprimaryInstallingStickerSets(r3)
                r3 = r3[r1]
                org.telegram.tgnet.TLRPC$StickerSet r3 = r3.set
                long r3 = r3.id
                org.telegram.tgnet.TLRPC$TL_messages_stickerSet r2 = r2.getStickerSetById(r3)
                if (r2 == 0) goto L39
                org.telegram.tgnet.TLRPC$StickerSet r2 = r2.set
                boolean r2 = r2.archived
                if (r2 != 0) goto L39
                org.telegram.ui.Components.TrendingStickersLayout r2 = org.telegram.ui.Components.TrendingStickersLayout.this
                org.telegram.tgnet.TLRPC$StickerSetCovered[] r2 = org.telegram.ui.Components.TrendingStickersLayout.m9918$$Nest$fgetprimaryInstallingStickerSets(r2)
                r3 = 0
                r2[r1] = r3
                goto L51
            L39:
                org.telegram.ui.Components.TrendingStickersLayout r2 = org.telegram.ui.Components.TrendingStickersLayout.this
                org.telegram.tgnet.TLRPC$StickerSetCovered[] r2 = org.telegram.ui.Components.TrendingStickersLayout.m9918$$Nest$fgetprimaryInstallingStickerSets(r2)
                r2 = r2[r1]
                org.telegram.tgnet.TLRPC$StickerSet r2 = r2.set
                long r2 = r2.id
                org.telegram.tgnet.TLRPC$StickerSet r4 = r7.set
                long r4 = r4.id
                int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                if (r2 != 0) goto L4e
                return
            L4e:
                int r1 = r1 + 1
                goto L2
            L51:
                r1 = r0
            L52:
                org.telegram.ui.Components.TrendingStickersLayout r2 = org.telegram.ui.Components.TrendingStickersLayout.this
                org.telegram.tgnet.TLRPC$StickerSetCovered[] r2 = org.telegram.ui.Components.TrendingStickersLayout.m9918$$Nest$fgetprimaryInstallingStickerSets(r2)
                int r3 = r2.length
                r4 = 1
                if (r1 >= r3) goto L67
                r3 = r2[r1]
                if (r3 != 0) goto L64
                r2[r1] = r7
                r1 = r4
                goto L68
            L64:
                int r1 = r1 + 1
                goto L52
            L67:
                r1 = r0
            L68:
                if (r1 != 0) goto L81
                if (r8 == 0) goto L81
                boolean r2 = r8 instanceof org.telegram.ui.Cells.FeaturedStickerSetCell2
                if (r2 == 0) goto L77
                r2 = r8
                org.telegram.ui.Cells.FeaturedStickerSetCell2 r2 = (org.telegram.ui.Cells.FeaturedStickerSetCell2) r2
                r2.setDrawProgress(r4, r4)
                goto L81
            L77:
                boolean r2 = r8 instanceof org.telegram.ui.Cells.FeaturedStickerSetInfoCell
                if (r2 == 0) goto L81
                r2 = r8
                org.telegram.ui.Cells.FeaturedStickerSetInfoCell r2 = (org.telegram.ui.Cells.FeaturedStickerSetInfoCell) r2
                r2.setAddDrawProgress(r4, r4)
            L81:
                org.telegram.ui.Components.TrendingStickersLayout r2 = org.telegram.ui.Components.TrendingStickersLayout.this
                android.util.LongSparseArray r2 = org.telegram.ui.Components.TrendingStickersLayout.m9913$$Nest$fgetinstallingStickerSets(r2)
                org.telegram.tgnet.TLRPC$StickerSet r3 = r7.set
                long r3 = r3.id
                r2.put(r3, r7)
                if (r8 == 0) goto L9a
                org.telegram.ui.Components.TrendingStickersLayout r8 = org.telegram.ui.Components.TrendingStickersLayout.this
                org.telegram.ui.Components.TrendingStickersLayout$Delegate r8 = org.telegram.ui.Components.TrendingStickersLayout.m9910$$Nest$fgetdelegate(r8)
                r8.onStickerSetAdd(r7, r1)
                goto Lc4
            L9a:
                android.util.SparseArray r8 = r6.positionsToSets
                int r8 = r8.size()
                r1 = r0
            La1:
                if (r1 >= r8) goto Lc4
                android.util.SparseArray r2 = r6.positionsToSets
                java.lang.Object r2 = r2.get(r1)
                org.telegram.tgnet.TLRPC$StickerSetCovered r2 = (org.telegram.tgnet.TLRPC.StickerSetCovered) r2
                if (r2 == 0) goto Lc1
                org.telegram.tgnet.TLRPC$StickerSet r2 = r2.set
                long r2 = r2.id
                org.telegram.tgnet.TLRPC$StickerSet r4 = r7.set
                long r4 = r4.id
                int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                if (r2 != 0) goto Lc1
                java.lang.Integer r7 = java.lang.Integer.valueOf(r0)
                r6.notifyItemChanged(r1, r7)
                goto Lc4
            Lc1:
                int r1 = r1 + 1
                goto La1
            Lc4:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: org.telegram.ui.Components.TrendingStickersLayout.TrendingStickersAdapter.installStickerSet(org.telegram.tgnet.TLRPC$StickerSetCovered, android.view.View):void");
        }

        public void refreshStickerSets() {
            int i;
            int measuredWidth = TrendingStickersLayout.this.getMeasuredWidth();
            if (measuredWidth != 0) {
                this.stickersPerRow = Math.max(5, measuredWidth / AndroidUtilities.dp(72.0f));
                int spanCount = TrendingStickersLayout.this.layoutManager.getSpanCount();
                int i2 = this.stickersPerRow;
                if (spanCount != i2) {
                    TrendingStickersLayout.this.layoutManager.setSpanCount(i2);
                    TrendingStickersLayout.this.loaded = false;
                }
            }
            if (TrendingStickersLayout.this.loaded) {
                return;
            }
            this.cache.clear();
            this.positionsToSets.clear();
            this.setsToPosition.clear();
            this.sets.clear();
            this.totalItems = 0;
            MediaDataController mediaDataController = MediaDataController.getInstance(TrendingStickersLayout.this.currentAccount);
            ArrayList arrayList = new ArrayList(mediaDataController.getFeaturedStickerSets());
            int size = arrayList.size();
            arrayList.addAll(this.otherPacks);
            int i3 = 0;
            int i4 = 0;
            while (true) {
                int iCeil = 1;
                if (i3 >= arrayList.size()) {
                    break;
                }
                TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList.get(i3);
                if (!stickerSetCovered.covers.isEmpty() || stickerSetCovered.cover != null) {
                    if (i3 == size) {
                        SparseArray sparseArray = this.cache;
                        int i5 = this.totalItems;
                        this.totalItems = i5 + 1;
                        sparseArray.put(i5, -1);
                    }
                    this.sets.add(stickerSetCovered);
                    this.positionsToSets.put(this.totalItems, stickerSetCovered);
                    this.setsToPosition.put(stickerSetCovered, Integer.valueOf(this.totalItems));
                    SparseArray sparseArray2 = this.cache;
                    int i6 = this.totalItems;
                    this.totalItems = i6 + 1;
                    int i7 = i4 + 1;
                    sparseArray2.put(i6, Integer.valueOf(i4));
                    if (!stickerSetCovered.covers.isEmpty()) {
                        iCeil = (int) Math.ceil(stickerSetCovered.covers.size() / this.stickersPerRow);
                        for (int i8 = 0; i8 < stickerSetCovered.covers.size(); i8++) {
                            this.cache.put(this.totalItems + i8, stickerSetCovered.covers.get(i8));
                        }
                    } else {
                        this.cache.put(this.totalItems, stickerSetCovered.cover);
                    }
                    int i9 = 0;
                    while (true) {
                        i = this.stickersPerRow * iCeil;
                        if (i9 >= i) {
                            break;
                        }
                        this.positionsToSets.put(this.totalItems + i9, stickerSetCovered);
                        i9++;
                    }
                    this.totalItems += i;
                    i4 = i7;
                }
                i3++;
            }
            if (this.totalItems != 0) {
                TrendingStickersLayout trendingStickersLayout = TrendingStickersLayout.this;
                trendingStickersLayout.loaded = true;
                trendingStickersLayout.hash = mediaDataController.getFeaturedStickersHashWithoutUnread(false);
            }
            notifyDataSetChanged();
        }

        public void loadMoreStickerSets() {
            if (!TrendingStickersLayout.this.loaded || this.loadingMore || this.endReached) {
                return;
            }
            this.loadingMore = true;
            TLRPC.TL_messages_getOldFeaturedStickers tL_messages_getOldFeaturedStickers = new TLRPC.TL_messages_getOldFeaturedStickers();
            tL_messages_getOldFeaturedStickers.offset = this.otherPacks.size();
            tL_messages_getOldFeaturedStickers.limit = 40;
            ConnectionsManager.getInstance(TrendingStickersLayout.this.currentAccount).sendRequest(tL_messages_getOldFeaturedStickers, new RequestDelegate() { // from class: org.telegram.ui.Components.TrendingStickersLayout$TrendingStickersAdapter$$ExternalSyntheticLambda2
                @Override // org.telegram.tgnet.RequestDelegate
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    this.f$0.lambda$loadMoreStickerSets$3(tLObject, tL_error);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$loadMoreStickerSets$3(final TLObject tLObject, final TLRPC.TL_error tL_error) {
            AndroidUtilities.runOnUIThread(new Runnable() { // from class: org.telegram.ui.Components.TrendingStickersLayout$TrendingStickersAdapter$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$loadMoreStickerSets$2(tL_error, tLObject);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$loadMoreStickerSets$2(TLRPC.TL_error tL_error, TLObject tLObject) {
            int iCeil;
            int i;
            this.loadingMore = false;
            if (tL_error == null && (tLObject instanceof TLRPC.TL_messages_featuredStickers)) {
                ArrayList arrayList = ((TLRPC.TL_messages_featuredStickers) tLObject).sets;
                if (arrayList.size() < 40) {
                    this.endReached = true;
                }
                if (arrayList.isEmpty()) {
                    return;
                }
                if (this.otherPacks.isEmpty()) {
                    SparseArray sparseArray = this.cache;
                    int i2 = this.totalItems;
                    this.totalItems = i2 + 1;
                    sparseArray.put(i2, -1);
                }
                this.otherPacks.addAll(arrayList);
                int size = this.sets.size();
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList.get(i3);
                    if (!stickerSetCovered.covers.isEmpty() || stickerSetCovered.cover != null) {
                        this.sets.add(stickerSetCovered);
                        this.positionsToSets.put(this.totalItems, stickerSetCovered);
                        SparseArray sparseArray2 = this.cache;
                        int i4 = this.totalItems;
                        this.totalItems = i4 + 1;
                        int i5 = size + 1;
                        sparseArray2.put(i4, Integer.valueOf(size));
                        if (!stickerSetCovered.covers.isEmpty()) {
                            iCeil = (int) Math.ceil(stickerSetCovered.covers.size() / this.stickersPerRow);
                            for (int i6 = 0; i6 < stickerSetCovered.covers.size(); i6++) {
                                this.cache.put(this.totalItems + i6, stickerSetCovered.covers.get(i6));
                            }
                        } else {
                            this.cache.put(this.totalItems, stickerSetCovered.cover);
                            iCeil = 1;
                        }
                        int i7 = 0;
                        while (true) {
                            i = this.stickersPerRow * iCeil;
                            if (i7 >= i) {
                                break;
                            }
                            this.positionsToSets.put(this.totalItems + i7, stickerSetCovered);
                            i7++;
                        }
                        this.totalItems += i;
                        size = i5;
                    }
                }
                notifyDataSetChanged();
                return;
            }
            this.endReached = true;
        }

        public void updateColors(RecyclerListView recyclerListView) {
            int childCount = recyclerListView.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = recyclerListView.getChildAt(i);
                if (childAt instanceof FeaturedStickerSetInfoCell) {
                    ((FeaturedStickerSetInfoCell) childAt).updateColors();
                } else if (childAt instanceof FeaturedStickerSetCell2) {
                    ((FeaturedStickerSetCell2) childAt).updateColors();
                }
            }
        }

        public void getThemeDescriptions(List list, RecyclerListView recyclerListView, ThemeDescription.ThemeDescriptionDelegate themeDescriptionDelegate) {
            FeaturedStickerSetInfoCell.createThemeDescriptions(list, recyclerListView, themeDescriptionDelegate);
            FeaturedStickerSetCell2.createThemeDescriptions(list, recyclerListView, themeDescriptionDelegate);
            GraySectionCell.createThemeDescriptions(list, recyclerListView);
        }
    }

    private int getThemedColor(int i) {
        return Theme.getColor(i, this.resourcesProvider);
    }
}
