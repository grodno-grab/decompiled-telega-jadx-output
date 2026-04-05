package ru.dahl.messenger.ui.components;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.graphics.ColorUtils;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.BottomSheet;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.LayoutHelper;
import ru.dahl.messenger.data.entity.CustomColors;
import ru.dahl.messenger.data.entity.GroupedPromo;
import ru.dahl.messenger.data.entity.Position;
import ru.dahl.messenger.data.entity.PromoData;
import ru.dahl.messenger.data.entity.UserControls;
import ru.dahl.messenger.promo.PromoRepository;
import ru.dahl.messenger.ui.components.FullscreenBottomSheet;

/* JADX INFO: compiled from: FullscreenBottomSheet.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class FullscreenBottomSheet extends BottomSheet {
    private final Activity activity;
    private Drawable back;
    private ImageView closeButton;
    private FrameLayout containerViewLayout;
    private final GroupedPromo groupedPromo;
    private final BaseFragment parentFragment;
    private TabIndicator tabLayout;
    private ViewPager2 viewPager;

    @Override // org.telegram.ui.ActionBar.BaseFragment.AttachedSheet
    public /* bridge */ /* synthetic */ void setLastVisible(boolean z) {
        super.setLastVisible(z);
    }

    public final BaseFragment getParentFragment() {
        return this.parentFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FullscreenBottomSheet(Context context, Activity activity, BaseFragment parentFragment, GroupedPromo groupedPromo) {
        PromoData promoData;
        UserControls userControls;
        super(context, true);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(parentFragment, "parentFragment");
        Intrinsics.checkNotNullParameter(groupedPromo, "groupedPromo");
        this.activity = activity;
        this.parentFragment = parentFragment;
        this.groupedPromo = groupedPromo;
        boolean z = false;
        if (!AndroidUtilities.isTablet()) {
            this.isFullscreen = true;
            this.fullWidth = true;
            this.fullHeight = true;
            this.useBackgroundTopPadding = true;
            this.occupyNavigationBar = false;
        }
        setApplyTopPadding(false);
        setApplyBottomPadding(false);
        setDimBehind(false);
        AndroidUtilities.lockOrientation(activity);
        boolean z2 = groupedPromo instanceof GroupedPromo.Single;
        if (z2) {
            boolean canDismiss = ((GroupedPromo.Single) groupedPromo).getData().getUserControls().getCanDismiss();
            setCanDismissWithBackButton(canDismiss);
            setCanDismissWithSwipe(canDismiss);
            setCanDismissWithTouchOutside(canDismiss);
        } else {
            if (!(groupedPromo instanceof GroupedPromo.Multiple)) {
                throw new NoWhenBranchMatchedException();
            }
            Pair pair = (Pair) CollectionsKt.firstOrNull((List) ((GroupedPromo.Multiple) groupedPromo).getItems());
            if (pair != null && (promoData = (PromoData) pair.getSecond()) != null && (userControls = promoData.getUserControls()) != null && userControls.getCanDismiss()) {
                z = true;
            }
            setCanDismissWithBackButton(z);
            setCanDismissWithSwipe(z);
            setCanDismissWithTouchOutside(z);
        }
        setDelegate(new BottomSheet.BottomSheetDelegateInterface() { // from class: ru.dahl.messenger.ui.components.FullscreenBottomSheet.1
            @Override // org.telegram.ui.ActionBar.BottomSheet.BottomSheetDelegateInterface
            public void onOpenAnimationEnd() {
            }

            public void onOpenAnimationStart() {
            }

            @Override // org.telegram.ui.ActionBar.BottomSheet.BottomSheetDelegateInterface
            public boolean canDismiss() {
                PromoData promoData2;
                UserControls userControls2;
                GroupedPromo groupedPromo2 = FullscreenBottomSheet.this.groupedPromo;
                if (groupedPromo2 instanceof GroupedPromo.Single) {
                    return ((GroupedPromo.Single) FullscreenBottomSheet.this.groupedPromo).getData().getUserControls().getCanDismiss();
                }
                if (groupedPromo2 instanceof GroupedPromo.Multiple) {
                    Pair pair2 = (Pair) CollectionsKt.firstOrNull((List) ((GroupedPromo.Multiple) FullscreenBottomSheet.this.groupedPromo).getItems());
                    return (pair2 == null || (promoData2 = (PromoData) pair2.getSecond()) == null || (userControls2 = promoData2.getUserControls()) == null || !userControls2.getCanDismiss()) ? false : true;
                }
                throw new NoWhenBranchMatchedException();
            }
        });
        this.useHardwareLayer = true;
        FrameLayout frameLayoutCreateMainLayout = createMainLayout();
        this.containerViewLayout = frameLayoutCreateMainLayout;
        if (groupedPromo instanceof GroupedPromo.Multiple) {
            setupViewPager((GroupedPromo.Multiple) groupedPromo);
        } else {
            if (!z2) {
                throw new NoWhenBranchMatchedException();
            }
            GroupedPromo.Single single = (GroupedPromo.Single) groupedPromo;
            setupSingleItem(single.getId(), single.getData());
        }
        ImageView imageView = this.closeButton;
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener() { // from class: ru.dahl.messenger.ui.components.FullscreenBottomSheet$$ExternalSyntheticLambda2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.dismiss();
                }
            });
        }
        setCustomView(frameLayoutCreateMainLayout);
    }

    private final FrameLayout createMainLayout() {
        this.back = this.shadowDrawable;
        FrameLayout frameLayout = new FrameLayout(getContext());
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        frameLayout.setBackground(new ColorDrawable(0));
        ViewPager2 viewPager2CreateViewPager = createViewPager();
        viewPager2CreateViewPager.setVisibility(8);
        frameLayout.addView(viewPager2CreateViewPager);
        this.viewPager = viewPager2CreateViewPager;
        TabIndicator tabIndicatorCreateTabIndicator = createTabIndicator();
        tabIndicatorCreateTabIndicator.setVisibility(8);
        frameLayout.addView(tabIndicatorCreateTabIndicator);
        this.tabLayout = tabIndicatorCreateTabIndicator;
        return frameLayout;
    }

    private final ViewPager2 createViewPager() {
        ViewPager2 viewPager2 = new ViewPager2(getContext());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 48;
        layoutParams.setMargins(0, AndroidUtilities.dp(48.0f), 0, AndroidUtilities.dp(72.0f));
        viewPager2.setLayoutParams(layoutParams);
        return viewPager2;
    }

    private final TabIndicator createTabIndicator() {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        TabIndicator tabIndicator = new TabIndicator(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 80;
        tabIndicator.setLayoutParams(layoutParams);
        tabIndicator.setPadding(0, 0, 0, AndroidUtilities.dp(10.0f));
        return tabIndicator;
    }

    private final void setupViewPager(final GroupedPromo.Multiple multiple) {
        Position.Type type;
        int themedColor;
        String background;
        PromoData promoData;
        Position position;
        ViewPager2 viewPager2 = this.viewPager;
        if (viewPager2 != null) {
            viewPager2.setVisibility(0);
        }
        TabIndicator tabIndicator = this.tabLayout;
        if (tabIndicator != null) {
            tabIndicator.setVisibility(0);
        }
        List<Pair> items = multiple.getItems();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
        for (Pair pair : items) {
            arrayList.add(TuplesKt.to(pair.getFirst(), pair.getSecond()));
        }
        Pair pair2 = (Pair) CollectionsKt.firstOrNull((List) multiple.getItems());
        if (pair2 == null || (promoData = (PromoData) pair2.getSecond()) == null || (position = promoData.getPosition()) == null || (type = position.getType()) == null) {
            type = Position.Type.FULLSCREEN;
        }
        FullscreenBottomSheetAdapter fullscreenBottomSheetAdapter = new FullscreenBottomSheetAdapter(this, arrayList, type);
        ViewPager2 viewPager22 = this.viewPager;
        if (viewPager22 != null) {
            viewPager22.setAdapter(fullscreenBottomSheetAdapter);
        }
        ViewPager2 viewPager23 = this.viewPager;
        if (viewPager23 != null) {
            viewPager23.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: ru.dahl.messenger.ui.components.FullscreenBottomSheet.setupViewPager.1
                @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
                public void onPageSelected(int i) {
                    int themedColor2;
                    String background2;
                    PromoData promoData2 = (PromoData) multiple.getItems().get(i).component2();
                    this.applyAppearanceThemeToSheet(promoData2);
                    TabIndicator tabIndicator2 = this.tabLayout;
                    if (tabIndicator2 != null) {
                        CustomColors customColors = promoData2.getAppearance().getCustomColors();
                        if (customColors == null || (background2 = customColors.getBackground()) == null) {
                            themedColor2 = this.getThemedColor(Theme.key_windowBackgroundWhite);
                        } else {
                            themedColor2 = Color.parseColor(background2);
                        }
                        tabIndicator2.setBackground(Theme.createSimpleSelectorRoundRectDrawable(0, themedColor2, ColorUtils.blendARGB(this.getThemedColor(Theme.key_windowBackgroundWhite), this.getThemedColor(Theme.key_listSelector), 1.0f)));
                    }
                }
            });
        }
        TabIndicator tabIndicator2 = this.tabLayout;
        if (tabIndicator2 != null) {
            CustomColors customColors = ((PromoData) ((Pair) CollectionsKt.first((List) multiple.getItems())).getSecond()).getAppearance().getCustomColors();
            if (customColors == null || (background = customColors.getBackground()) == null) {
                themedColor = getThemedColor(Theme.key_windowBackgroundWhite);
            } else {
                themedColor = Color.parseColor(background);
            }
            tabIndicator2.setBackground(Theme.createSimpleSelectorRoundRectDrawable(0, themedColor, ColorUtils.blendARGB(getThemedColor(Theme.key_windowBackgroundWhite), getThemedColor(Theme.key_listSelector), 1.0f)));
            tabIndicator2.setPadding(0, 0, 0, AndroidUtilities.dp(10.0f));
            tabIndicator2.inflate(this.viewPager, multiple.getItems().size());
        }
        Pair pair3 = (Pair) CollectionsKt.firstOrNull((List) multiple.getItems());
        if (pair3 != null) {
            applyAppearanceThemeToSheet((PromoData) pair3.component2());
        }
    }

    private final void setupSingleItem(final String str, final PromoData promoData) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        FullscreenBottomSheetCell fullscreenBottomSheetCell = new FullscreenBottomSheetCell(context, promoData.getPosition().getType(), this.parentFragment, new Function0() { // from class: ru.dahl.messenger.ui.components.FullscreenBottomSheet$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FullscreenBottomSheet.setupSingleItem$lambda$9(this.f$0, str, promoData);
            }
        });
        fullscreenBottomSheetCell.setLayoutParams(LayoutHelper.createFrame(-1, -1, 48));
        fullscreenBottomSheetCell.configureBanner(str, promoData, false);
        FrameLayout frameLayout = this.containerViewLayout;
        if (frameLayout != null) {
            frameLayout.addView(fullscreenBottomSheetCell, 0);
        }
        setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: ru.dahl.messenger.ui.components.FullscreenBottomSheet$$ExternalSyntheticLambda1
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                FullscreenBottomSheet.setupSingleItem$lambda$10(this.f$0, str, promoData, dialogInterface);
            }
        });
        applyAppearanceTheme(promoData);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupSingleItem$lambda$9(FullscreenBottomSheet fullscreenBottomSheet, String str, PromoData promoData) {
        fullscreenBottomSheet.dismissBanner(str, promoData.getPosition().getType());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupSingleItem$lambda$10(FullscreenBottomSheet fullscreenBottomSheet, String str, PromoData promoData, DialogInterface dialogInterface) {
        AndroidUtilities.unlockOrientation(fullscreenBottomSheet.activity);
        fullscreenBottomSheet.dismissBanner(str, promoData.getPosition().getType());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void applyAppearanceThemeToSheet(PromoData promoData) {
        int themedColor;
        String background;
        if (Intrinsics.areEqual(promoData.getAppearance().getThemeType(), "custom") && promoData.getAppearance().getCustomColors() != null) {
            CustomColors customColors = promoData.getAppearance().getCustomColors();
            if (customColors == null || (background = customColors.getBackground()) == null) {
                themedColor = getThemedColor(Theme.key_dialogBackground);
            } else {
                themedColor = Color.parseColor(background);
            }
            Drawable drawable = this.shadowDrawable;
            if (drawable != null) {
                drawable.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
                return;
            }
            return;
        }
        int themedColor2 = getThemedColor(Theme.key_dialogBackground);
        Drawable drawable2 = this.shadowDrawable;
        if (drawable2 != null) {
            drawable2.setColorFilter(new PorterDuffColorFilter(themedColor2, PorterDuff.Mode.MULTIPLY));
        }
    }

    private final void applyAppearanceTheme(PromoData promoData) {
        int themedColor;
        String background;
        CustomColors customColors = promoData.getAppearance().getCustomColors();
        if (customColors == null || (background = customColors.getBackground()) == null) {
            themedColor = getThemedColor(Theme.key_dialogBackground);
        } else {
            themedColor = Color.parseColor(background);
        }
        Drawable drawable = this.shadowDrawable;
        if (drawable != null) {
            drawable.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void dismissBanner(String str, Position.Type type) {
        PromoRepository.Companion.currentInstance().dismissPromo(str, type);
        dismiss();
    }

    /* JADX INFO: compiled from: FullscreenBottomSheet.kt */
    public final class FullscreenBottomSheetAdapter extends RecyclerView.Adapter {
        private final List<Pair> promoList;
        private final Position.Type promoType;
        final /* synthetic */ FullscreenBottomSheet this$0;

        public FullscreenBottomSheetAdapter(FullscreenBottomSheet fullscreenBottomSheet, List<Pair> promoList, Position.Type promoType) {
            Intrinsics.checkNotNullParameter(promoList, "promoList");
            Intrinsics.checkNotNullParameter(promoType, "promoType");
            this.this$0 = fullscreenBottomSheet;
            this.promoList = promoList;
            this.promoType = promoType;
        }

        public final List<Pair> getPromoList() {
            return this.promoList;
        }

        public final Position.Type getPromoType() {
            return this.promoType;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public PageViewHolder onCreateViewHolder(ViewGroup parent, int i) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            Context context = parent.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Position.Type type = this.promoType;
            BaseFragment parentFragment = this.this$0.getParentFragment();
            final FullscreenBottomSheet fullscreenBottomSheet = this.this$0;
            FullscreenBottomSheetCell fullscreenBottomSheetCell = new FullscreenBottomSheetCell(context, type, parentFragment, new Function0() { // from class: ru.dahl.messenger.ui.components.FullscreenBottomSheet$FullscreenBottomSheetAdapter$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return FullscreenBottomSheet.FullscreenBottomSheetAdapter.onCreateViewHolder$lambda$0(fullscreenBottomSheet, this);
                }
            });
            fullscreenBottomSheetCell.setLayoutParams(LayoutHelper.createFrame(-1, -1, 119));
            return new PageViewHolder(this, fullscreenBottomSheetCell);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit onCreateViewHolder$lambda$0(FullscreenBottomSheet fullscreenBottomSheet, FullscreenBottomSheetAdapter fullscreenBottomSheetAdapter) {
            fullscreenBottomSheet.dismissBanner((String) ((Pair) CollectionsKt.first((List) fullscreenBottomSheetAdapter.promoList)).getFirst(), fullscreenBottomSheetAdapter.promoType);
            return Unit.INSTANCE;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(PageViewHolder holder, int i) {
            Intrinsics.checkNotNullParameter(holder, "holder");
            Pair pair = this.promoList.get(i);
            holder.bind((String) pair.getFirst(), (PromoData) pair.getSecond());
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.promoList.size();
        }

        /* JADX INFO: compiled from: FullscreenBottomSheet.kt */
        public final class PageViewHolder extends RecyclerView.ViewHolder {
            final /* synthetic */ FullscreenBottomSheetAdapter this$0;
            private final FullscreenBottomSheetCell view;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public PageViewHolder(FullscreenBottomSheetAdapter fullscreenBottomSheetAdapter, FullscreenBottomSheetCell view) {
                super(view);
                Intrinsics.checkNotNullParameter(view, "view");
                this.this$0 = fullscreenBottomSheetAdapter;
                this.view = view;
            }

            public final FullscreenBottomSheetCell getView() {
                return this.view;
            }

            public final void bind(String promoId, PromoData promoData) {
                Intrinsics.checkNotNullParameter(promoId, "promoId");
                Intrinsics.checkNotNullParameter(promoData, "promoData");
                this.view.configureBanner(promoId, promoData, true);
                promoData.getUserControls().getCanDismiss();
            }
        }
    }
}
