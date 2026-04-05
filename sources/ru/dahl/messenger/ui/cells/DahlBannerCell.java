package ru.dahl.messenger.ui.cells;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Color;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.load.resource.bitmap.FitCenter;
import com.bumptech.glide.load.resource.bitmap.RoundedCorners;
import com.fasterxml.jackson.core.JsonPointer;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.browser.Browser;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Cells.DialogsHintCell;
import org.telegram.ui.Components.AnimatedEmojiSpan;
import org.telegram.ui.Components.LayoutHelper;
import org.telegram.ui.Components.LinkSpanDrawable;
import ru.dahl.messenger.data.entity.Appearance;
import ru.dahl.messenger.data.entity.BodyAction;
import ru.dahl.messenger.data.entity.CustomColors;
import ru.dahl.messenger.data.entity.GroupedPromo;
import ru.dahl.messenger.data.entity.Image;
import ru.dahl.messenger.data.entity.OnClick;
import ru.dahl.messenger.data.entity.Position;
import ru.dahl.messenger.data.entity.PromoButton;
import ru.dahl.messenger.data.entity.PromoClickType;
import ru.dahl.messenger.data.entity.PromoData;
import ru.dahl.messenger.dc.DCDeepLinkHandler;
import ru.dahl.messenger.dc.DCMigrationHelper;
import ru.dahl.messenger.helpers.InAppReviewHelper;
import ru.dahl.messenger.promo.PromoRepository;
import ru.dahl.messenger.ui.components.PromoAdapter;
import ru.dahl.messenger.ui.components.TabIndicator;
import ru.dahl.messenger.utils.DahlUtils;
import ru.dahl.messenger.utils.Tracker;

/* JADX INFO: compiled from: DahlBannerCell.kt */
/* JADX INFO: loaded from: classes5.dex */
@SuppressLint({"ViewConstructor"})
public final class DahlBannerCell extends DialogsHintCell {
    private final LinkedHashMap<Button, PromoButton> buttonsMap;
    private LinearLayout buttonsView;
    private String currentPromoId;
    private GroupedPromo groupedPromo;
    private Image.Type iconViewType;
    private Function0 onDismissCallback;
    private final BaseFragment parentFragment;
    private final Position.Type promoType;
    private TabIndicator tabLayout;
    private ViewPager2 viewPager;

    /* JADX INFO: compiled from: DahlBannerCell.kt */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[PromoButton.Type.values().length];
            try {
                iArr[PromoButton.Type.LINK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PromoButton.Type.ROUND_FILLED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PromoButton.Type.ROUND_FILLED_GRAY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PromoButton.Type.NONE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[Image.Type.values().length];
            try {
                iArr2[Image.Type.ICON.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[Image.Type.MARKER.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[Image.Type.ILLUSTRATION.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[Image.Type.ILLUSTRATION_SQUARE.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    public final Position.Type getPromoType() {
        return this.promoType;
    }

    public final BaseFragment getParentFragment() {
        return this.parentFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DahlBannerCell(Context context, ViewGroup viewGroup, boolean z, Position.Type promoType, BaseFragment parentFragment) {
        super(context, viewGroup, z);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(promoType, "promoType");
        Intrinsics.checkNotNullParameter(parentFragment, "parentFragment");
        this.promoType = promoType;
        this.parentFragment = parentFragment;
        this.iconViewType = Image.Type.ICON;
        this.buttonsMap = new LinkedHashMap<>();
    }

    public final LinearLayout getButtonsView() {
        return this.buttonsView;
    }

    public final void setButtonsView(LinearLayout linearLayout) {
        this.buttonsView = linearLayout;
    }

    @Override // org.telegram.ui.Cells.DialogsHintCell
    public void updateColors() {
        GroupedPromo groupedPromo = this.groupedPromo;
        if (groupedPromo != null) {
            if (groupedPromo instanceof GroupedPromo.Multiple) {
                configureViewPager((GroupedPromo.Multiple) groupedPromo);
                return;
            }
            if (!(groupedPromo instanceof GroupedPromo.Single)) {
                throw new NoWhenBranchMatchedException();
            }
            if (Intrinsics.areEqual(((GroupedPromo.Single) groupedPromo).getData().getAppearance().getThemeType(), "custom")) {
                return;
            }
            super.updateColors();
            if (!this.buttonsMap.isEmpty()) {
                updateButtonColors(this.buttonsMap);
            }
            updateIconTint();
            return;
        }
        super.updateColors();
    }

    public final void setOnDismissCallback(Function0 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.onDismissCallback = callback;
    }

    public final void configure(GroupedPromo groupedPromo) {
        Intrinsics.checkNotNullParameter(groupedPromo, "groupedPromo");
        this.groupedPromo = groupedPromo;
        if (groupedPromo instanceof GroupedPromo.Multiple) {
            configureViewPager((GroupedPromo.Multiple) groupedPromo);
        } else {
            if (!(groupedPromo instanceof GroupedPromo.Single)) {
                throw new NoWhenBranchMatchedException();
            }
            GroupedPromo.Single single = (GroupedPromo.Single) groupedPromo;
            configureBanner$default(this, single.getId(), single.getData(), false, 4, null);
        }
    }

    private final void configureViewPager(final GroupedPromo.Multiple multiple) {
        int color;
        String background;
        removeAllViews();
        setCompact(false, true);
        ViewPager2 viewPager2 = new ViewPager2(getContext());
        this.viewPager = viewPager2;
        viewPager2.setAdapter(new PromoAdapter(multiple.getItems(), this.promoType, this.onDismissCallback, this.parentFragment));
        ViewPager2 viewPager22 = this.viewPager;
        if (viewPager22 != null) {
            viewPager22.setOffscreenPageLimit(5);
        }
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        this.contentView = linearLayout;
        addView(linearLayout, LayoutHelper.createFrame(-1, -1, 119));
        addToContentView(this.viewPager, LayoutHelper.createFrame(-1, -2.0f, 119, 0.0f, 0.0f, 0.0f, 0.0f));
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        TabIndicator tabIndicator = new TabIndicator(context);
        this.tabLayout = tabIndicator;
        CustomColors customColors = ((PromoData) ((Pair) CollectionsKt.first((List) multiple.getItems())).getSecond()).getAppearance().getCustomColors();
        if (customColors == null || (background = customColors.getBackground()) == null) {
            color = Theme.getColor(Theme.key_windowBackgroundWhite);
        } else {
            color = Color.parseColor(background);
        }
        tabIndicator.setBackground(Theme.createSimpleSelectorRoundRectDrawable(0, color, Theme.blendOver(Theme.getColor(Theme.key_windowBackgroundWhite), Theme.getColor(Theme.key_listSelector))));
        tabIndicator.setPadding(0, 0, 0, 10);
        tabIndicator.inflate(this.viewPager, multiple.getItems().size());
        addToContentView(tabIndicator, LayoutHelper.createFrame(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 0.0f));
        ViewPager2 viewPager23 = this.viewPager;
        if (viewPager23 != null) {
            viewPager23.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: ru.dahl.messenger.ui.cells.DahlBannerCell.configureViewPager.3
                @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
                public void onPageSelected(int i) {
                    int color2;
                    String background2;
                    Pair pair = multiple.getItems().get(i);
                    String str = (String) pair.getFirst();
                    PromoData promoData = (PromoData) pair.getSecond();
                    this.currentPromoId = str;
                    TabIndicator tabIndicator2 = this.tabLayout;
                    if (tabIndicator2 != null) {
                        CustomColors customColors2 = promoData.getAppearance().getCustomColors();
                        if (customColors2 == null || (background2 = customColors2.getBackground()) == null) {
                            color2 = Theme.getColor(Theme.key_windowBackgroundWhite);
                        } else {
                            color2 = Color.parseColor(background2);
                        }
                        tabIndicator2.setBackground(Theme.createSimpleSelectorRoundRectDrawable(0, color2, Theme.blendOver(Theme.getColor(Theme.key_windowBackgroundWhite), Theme.getColor(Theme.key_listSelector))));
                    }
                }
            });
        }
    }

    public static /* synthetic */ void configureBanner$default(DahlBannerCell dahlBannerCell, String str, PromoData promoData, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        dahlBannerCell.configureBanner(str, promoData, z);
    }

    public final void configureBanner(final String promoId, final PromoData promoData, boolean z) {
        int color;
        int color2;
        int color3;
        LinearLayout linearLayout;
        PromoButton promoButton;
        final String value;
        String descriptionText;
        String titleText;
        String background;
        Intrinsics.checkNotNullParameter(promoId, "promoId");
        Intrinsics.checkNotNullParameter(promoData, "promoData");
        setCompact(true, false);
        configureImage(promoData.getImage(), promoData.getAppearance().getCustomColors() != null, promoData.getPromoButtons() != null);
        this.titleView.setText(promoData.getTitle());
        this.titleView.setSingleLine(true);
        AnimatedEmojiSpan.TextViewEmojis textViewEmojis = this.titleView;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textViewEmojis.setEllipsize(truncateAt);
        if (promoData.getDescription() != null) {
            this.messageView.setText(promoData.getDescription());
            this.messageView.setSingleLine(true);
            this.messageView.setEllipsize(truncateAt);
        } else {
            if (!z) {
                LinkSpanDrawable.LinksTextView messageView = this.messageView;
                Intrinsics.checkNotNullExpressionValue(messageView, "messageView");
                messageView.setVisibility(8);
            }
            this.closeView.setPadding(AndroidUtilities.dp(0.0f), AndroidUtilities.dp(0.0f), AndroidUtilities.dp(0.0f), AndroidUtilities.dp(0.0f));
            this.contentView.setGravity(16);
        }
        int i = Theme.key_windowBackgroundWhite;
        int color4 = Theme.getColor(i);
        int color5 = Theme.getColor(i);
        int i2 = Theme.key_listSelector;
        setBackground(Theme.createSimpleSelectorRoundRectDrawable(0, color4, Theme.blendOver(color5, Theme.getColor(i2))));
        CustomColors customColors = promoData.getAppearance().getCustomColors();
        if (customColors == null || (background = customColors.getBackground()) == null) {
            color = Theme.getColor(i);
        } else {
            color = Color.parseColor(background);
        }
        setBackground(Theme.createSimpleSelectorRoundRectDrawable(0, color, Theme.blendOver(Theme.getColor(i), Theme.getColor(i2))));
        AnimatedEmojiSpan.TextViewEmojis textViewEmojis2 = this.titleView;
        if (customColors == null || (titleText = customColors.getTitleText()) == null) {
            color2 = Theme.getColor(Theme.key_windowBackgroundWhiteBlackText);
        } else {
            color2 = Color.parseColor(titleText);
        }
        textViewEmojis2.setTextColor(color2);
        LinkSpanDrawable.LinksTextView linksTextView = this.messageView;
        if (customColors == null || (descriptionText = customColors.getDescriptionText()) == null) {
            color3 = Theme.getColor(Theme.key_windowBackgroundWhiteBlackText);
        } else {
            color3 = Color.parseColor(descriptionText);
        }
        linksTextView.setTextColor(color3);
        if (promoData.getUserControls().getCanDismiss()) {
            setOnCloseListener(new View.OnClickListener() { // from class: ru.dahl.messenger.ui.cells.DahlBannerCell$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    DahlBannerCell.configureBanner$lambda$7(this.f$0, promoId, promoData, view);
                }
            });
        } else {
            ImageView chevronView = this.chevronView;
            Intrinsics.checkNotNullExpressionValue(chevronView, "chevronView");
            chevronView.setVisibility(8);
        }
        BodyAction bodyAction = promoData.getBodyAction();
        if (bodyAction != null && (value = bodyAction.getValue()) != null) {
            if (value.contentEquals("dahl://invite_friends_flow") || value.contentEquals("telega://invite_friends_flow")) {
                HashMap map = new HashMap();
                map.put("source", Tracker.InviteAnalyticsConstants.SOURCE_PROMO_BANNER);
                Tracker.trackEvent(Tracker.InviteAnalyticsConstants.EVENT_INVITE_ENTRY_POINT_SHOWN, map);
            }
            setOnClickListener(new View.OnClickListener() { // from class: ru.dahl.messenger.ui.cells.DahlBannerCell$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    DahlBannerCell.configureBanner$lambda$9$lambda$8(this.f$0, promoId, value, promoData, view);
                }
            });
        }
        LinearLayout linearLayout2 = this.buttonsView;
        if (linearLayout2 != null) {
            linearLayout2.removeAllViews();
        }
        if (this.buttonsView == null) {
            LinearLayout linearLayout3 = new LinearLayout(getContext());
            linearLayout3.setOrientation(0);
            this.buttonsView = linearLayout3;
            addToContentView(linearLayout3, LayoutHelper.createLinear(-1, -2, 48, 0, 10, 0, 0));
        }
        if (promoData.getPromoButtons() == null) {
            if (z || (linearLayout = this.buttonsView) == null) {
                return;
            }
            linearLayout.setVisibility(8);
            return;
        }
        List<PromoButton> promoButtons = promoData.getPromoButtons();
        boolean z2 = ((promoButtons == null || (promoButton = promoButtons.get(0)) == null) ? null : promoButton.getType()) != PromoButton.Type.LINK;
        for (PromoButton promoButton2 : promoData.getPromoButtons()) {
            boolean z3 = promoButton2.getType() == PromoButton.Type.LINK;
            View viewConfigureButton = configureButton(promoId, promoData.getPosition().getType(), promoButton2, promoData.getAppearance());
            LinearLayout linearLayout4 = this.buttonsView;
            if (linearLayout4 != null) {
                linearLayout4.addView(viewConfigureButton, LayoutHelper.createLinear(-2, AndroidUtilities.dp(z3 ? 6.0f : 10.0f), 48, (z3 && z2) ? AndroidUtilities.dp(1.0f) : 0, 0, AndroidUtilities.dp(3.0f), 0));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureBanner$lambda$7(DahlBannerCell dahlBannerCell, String str, PromoData promoData, View view) {
        dahlBannerCell.dismissBanner(str, promoData.getPosition().getType());
        dahlBannerCell.groupedPromo = null;
        Function0 function0 = dahlBannerCell.onDismissCallback;
        if (function0 != null) {
            function0.invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureBanner$lambda$9$lambda$8(DahlBannerCell dahlBannerCell, String str, String str2, PromoData promoData, View view) {
        dahlBannerCell.resolveOnClickAction(str, str2, promoData.getPosition().getType(), PromoClickType.Body.INSTANCE);
    }

    private final void resolveOnClickAction(String str, String str2, Position.Type type, PromoClickType promoClickType) {
        String str3;
        if (StringsKt.endsWith$default((CharSequence) str2, JsonPointer.SEPARATOR, false, 2, (Object) null)) {
            str3 = str2;
        } else {
            str3 = str2 + JsonPointer.SEPARATOR;
            Intrinsics.checkNotNull(str3);
        }
        Uri uri = Uri.parse(str3);
        if (StringsKt.equals$default(uri.getScheme(), "dahl", false, 2, null) || StringsKt.equals$default(uri.getScheme(), "telega", false, 2, null)) {
            resolveDeepLink(str, type, uri);
        } else {
            Browser.openUrl(getContext(), str2);
        }
        PromoRepository.Companion.currentInstance().clickPromo(str, promoClickType);
    }

    private final View configureButton(final String str, final Position.Type type, final PromoButton promoButton, Appearance appearance) {
        Button button;
        int color;
        String secondaryButtonText;
        int color2;
        String primaryButtonText;
        String primaryButtonBackground;
        int color3;
        int color4;
        String secondaryButtonText2;
        String secondaryButtonBackground;
        int color5;
        String primaryButtonText2;
        String primaryButtonBackground2;
        int i = WhenMappings.$EnumSwitchMapping$0[promoButton.getType().ordinal()];
        if (i != 1) {
            int color6 = -1;
            if (i == 2) {
                button = new Button(getContext());
                button.setPadding(24, 0, 24, 0);
                button.setText(promoButton.getTitle());
                CustomColors customColors = appearance.getCustomColors();
                if (customColors == null || (primaryButtonBackground = customColors.getPrimaryButtonBackground()) == null) {
                    color2 = Theme.getColor(Theme.key_featuredStickers_addButton);
                } else {
                    color2 = Color.parseColor(primaryButtonBackground);
                }
                button.setBackground(Theme.createSimpleSelectorRoundRectDrawable(1000, color2, Theme.blendOver(Theme.getColor(Theme.key_windowBackgroundWhite), Theme.getColor(Theme.key_listSelector))));
                button.setOutlineProvider(null);
                button.setMinHeight(0);
                button.setElevation(0.0f);
                button.setAllCaps(false);
                button.setIncludeFontPadding(false);
                button.setTextSize(14.0f);
                CustomColors customColors2 = appearance.getCustomColors();
                if (customColors2 != null && (primaryButtonText = customColors2.getPrimaryButtonText()) != null) {
                    color6 = Color.parseColor(primaryButtonText);
                }
                button.setTextColor(color6);
            } else if (i == 3) {
                button = new Button(getContext());
                button.setPadding(24, 0, 24, 0);
                button.setText(promoButton.getTitle());
                CustomColors customColors3 = appearance.getCustomColors();
                if (customColors3 == null || (secondaryButtonBackground = customColors3.getSecondaryButtonBackground()) == null) {
                    color3 = Theme.getColor(Theme.key_actionBarActionModeReaction);
                } else {
                    color3 = Color.parseColor(secondaryButtonBackground);
                }
                button.setBackground(Theme.createSimpleSelectorRoundRectDrawable(1000, color3, Theme.blendOver(Theme.getColor(Theme.key_windowBackgroundWhite), Theme.getColor(Theme.key_listSelector))));
                button.setOutlineProvider(null);
                button.setMinHeight(0);
                button.setElevation(0.0f);
                button.setIncludeFontPadding(false);
                button.setAllCaps(false);
                button.setTextSize(14.0f);
                CustomColors customColors4 = appearance.getCustomColors();
                if (customColors4 == null || (secondaryButtonText2 = customColors4.getSecondaryButtonText()) == null) {
                    color4 = Theme.getColor(Theme.key_windowBackgroundWhiteBlackText);
                } else {
                    color4 = Color.parseColor(secondaryButtonText2);
                }
                button.setTextColor(color4);
            } else {
                button = new Button(getContext());
                button.setPadding(24, 0, 24, 0);
                button.setText(promoButton.getTitle());
                CustomColors customColors5 = appearance.getCustomColors();
                if (customColors5 == null || (primaryButtonBackground2 = customColors5.getPrimaryButtonBackground()) == null) {
                    color5 = Theme.getColor(Theme.key_featuredStickers_addButton);
                } else {
                    color5 = Color.parseColor(primaryButtonBackground2);
                }
                button.setBackground(Theme.createSimpleSelectorRoundRectDrawable(1000, color5, Theme.blendOver(Theme.getColor(Theme.key_windowBackgroundWhite), Theme.getColor(Theme.key_listSelector))));
                button.setOutlineProvider(null);
                button.setMinHeight(0);
                button.setElevation(0.0f);
                button.setAllCaps(false);
                button.setIncludeFontPadding(false);
                button.setTextSize(14.0f);
                CustomColors customColors6 = appearance.getCustomColors();
                if (customColors6 != null && (primaryButtonText2 = customColors6.getPrimaryButtonText()) != null) {
                    color6 = Color.parseColor(primaryButtonText2);
                }
                button.setTextColor(color6);
            }
        } else {
            button = new Button(getContext());
            button.setMinWidth(0);
            button.setMinimumWidth(0);
            button.setPadding(0, 0, 0, 0);
            button.setGravity(8388611);
            button.setText(promoButton.getTitle());
            button.setTypeface(AndroidUtilities.getTypeface(AndroidUtilities.TYPEFACE_ROBOTO_SEMI_BOLD));
            button.setTextSize(14.0f);
            button.setIncludeFontPadding(false);
            button.setAllCaps(false);
            CustomColors customColors7 = appearance.getCustomColors();
            if (customColors7 == null || (secondaryButtonText = customColors7.getSecondaryButtonText()) == null) {
                color = Theme.getColor(Theme.key_featuredStickers_addButton);
            } else {
                color = Color.parseColor(secondaryButtonText);
            }
            button.setTextColor(color);
            button.setBackground(null);
        }
        button.setOnClickListener(new View.OnClickListener() { // from class: ru.dahl.messenger.ui.cells.DahlBannerCell$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DahlBannerCell.configureButton$lambda$19(promoButton, this, str, type, view);
            }
        });
        button.setEllipsize(TextUtils.TruncateAt.END);
        button.setSingleLine(true);
        button.setMaxWidth(AndroidUtilities.dp(155.0f));
        button.setSelected(true);
        this.buttonsMap.put(button, promoButton);
        return button;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureButton$lambda$19(PromoButton promoButton, DahlBannerCell dahlBannerCell, String str, Position.Type type, View view) {
        String value;
        String value2;
        String value3;
        String value4;
        int i = WhenMappings.$EnumSwitchMapping$0[promoButton.getType().ordinal()];
        if (i == 1) {
            OnClick onClick = promoButton.getOnClick();
            if (onClick == null || (value = onClick.getValue()) == null) {
                return;
            }
            dahlBannerCell.resolveOnClickAction(str, value, type, PromoClickType.LinkButton.INSTANCE);
            return;
        }
        if (i == 2) {
            OnClick onClick2 = promoButton.getOnClick();
            if (onClick2 == null || (value2 = onClick2.getValue()) == null) {
                return;
            }
            dahlBannerCell.resolveOnClickAction(str, value2, type, PromoClickType.PrimaryButton.INSTANCE);
            return;
        }
        if (i == 3) {
            OnClick onClick3 = promoButton.getOnClick();
            if (onClick3 == null || (value3 = onClick3.getValue()) == null) {
                return;
            }
            dahlBannerCell.resolveOnClickAction(str, value3, type, PromoClickType.SecondaryButton.INSTANCE);
            return;
        }
        if (i != 4) {
            throw new NoWhenBranchMatchedException();
        }
        OnClick onClick4 = promoButton.getOnClick();
        if (onClick4 == null || (value4 = onClick4.getValue()) == null) {
            return;
        }
        dahlBannerCell.resolveOnClickAction(str, value4, type, PromoClickType.LinkButton.INSTANCE);
    }

    private final void configureImage(Image image, boolean z, boolean z2) {
        if (image != null) {
            ImageView iconView = this.iconView;
            Intrinsics.checkNotNullExpressionValue(iconView, "iconView");
            iconView.setVisibility(0);
            this.iconViewType = image.getType();
            int i = WhenMappings.$EnumSwitchMapping$1[image.getType().ordinal()];
            if (i == 1) {
                this.contentView.setPadding(AndroidUtilities.dp(20.0f), AndroidUtilities.dp(4.0f), 0, AndroidUtilities.dp(4.0f));
                this.iconView.setLayoutParams(LayoutHelper.createLinear(28, 28, 17, 10, 0, 0, 0));
                String contentLink = image.getContentLink();
                if (contentLink != null) {
                    ((RequestBuilder) ((RequestBuilder) Glide.with(this).load(contentLink).transform(new FitCenter())).diskCacheStrategy(DiskCacheStrategy.ALL)).into(this.iconView);
                }
                if (z) {
                    return;
                }
                updateIconTint();
                return;
            }
            if (i == 2) {
                this.contentView.setPadding(AndroidUtilities.dp(20.0f), AndroidUtilities.dp(4.0f), 0, AndroidUtilities.dp(4.0f));
                this.iconView.setLayoutParams(LayoutHelper.createLinear(28, 28, 17, 10, 4, 0, 4));
                String contentLink2 = image.getContentLink();
                if (contentLink2 != null) {
                    ((RequestBuilder) ((RequestBuilder) Glide.with(this).load(contentLink2).transform(new FitCenter())).diskCacheStrategy(DiskCacheStrategy.ALL)).into(this.iconView);
                    return;
                }
                return;
            }
            if (i == 3) {
                int iDp = AndroidUtilities.dp(z2 ? 3.0f : 16.0f);
                this.contentView.setPadding(AndroidUtilities.dp(12.0f), iDp, 0, iDp);
                this.iconView.setLayoutParams(LayoutHelper.createLinear(48, 48, 16));
                String contentLink3 = image.getContentLink();
                if (contentLink3 != null) {
                    ((RequestBuilder) ((RequestBuilder) Glide.with(this).load(contentLink3).transform(new RoundedCorners(AndroidUtilities.dp(28.0f)))).diskCacheStrategy(DiskCacheStrategy.ALL)).into(this.iconView);
                    return;
                }
                return;
            }
            if (i != 4) {
                throw new NoWhenBranchMatchedException();
            }
            this.contentView.setPadding(AndroidUtilities.dp(12.0f), 0, 0, 0);
            this.iconView.setLayoutParams(LayoutHelper.createLinear(48, 48, 16));
            String contentLink4 = image.getContentLink();
            if (contentLink4 != null) {
                ((RequestBuilder) Glide.with(this).load(contentLink4).diskCacheStrategy(DiskCacheStrategy.ALL)).into(this.iconView);
                return;
            }
            return;
        }
        ImageView iconView2 = this.iconView;
        Intrinsics.checkNotNullExpressionValue(iconView2, "iconView");
        iconView2.setVisibility(8);
    }

    public final void dismissBanner(String id, Position.Type promoType) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(promoType, "promoType");
        PromoRepository.Companion.currentInstance().dismissPromo(id, promoType);
    }

    private final void updateIconTint() {
        if (this.iconViewType != Image.Type.ICON) {
            return;
        }
        if (Theme.isCurrentThemeNight()) {
            this.iconView.setColorFilter(Color.parseColor("#99EBEBF5"));
        } else {
            this.iconView.setColorFilter(Color.parseColor("#3D4052"));
        }
    }

    private final void resolveDeepLink(final String str, final Position.Type type, Uri uri) {
        String host = uri.getHost();
        if (host != null) {
            int iHashCode = host.hashCode();
            if (iHashCode == -871396564) {
                if (host.equals(DCDeepLinkHandler.MIGRATION_LINK)) {
                    DCMigrationHelper.showReenterBottomSheet(this.parentFragment, new Function0() { // from class: ru.dahl.messenger.ui.cells.DahlBannerCell$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return DahlBannerCell.resolveDeepLink$lambda$25(this.f$0, str, type);
                        }
                    });
                    return;
                }
                return;
            }
            if (iHashCode != 22337294) {
                if (iHashCode == 1241973558 && host.equals("app_review")) {
                    InAppReviewHelper.showInAppReviewSheet$default(this.parentFragment, new Function0() { // from class: ru.dahl.messenger.ui.cells.DahlBannerCell$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return DahlBannerCell.resolveDeepLink$lambda$24(this.f$0, str, type);
                        }
                    }, null, 4, null);
                    return;
                }
                return;
            }
            if (host.equals("invite_friends_flow")) {
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                DahlUtils.showInviteToTelegaShareAlert$default(context, this.parentFragment, Tracker.InviteAnalyticsConstants.SOURCE_PROMO_BANNER, false, null, null, 56, null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit resolveDeepLink$lambda$24(DahlBannerCell dahlBannerCell, String str, Position.Type type) {
        dahlBannerCell.dismissBanner(str, type);
        dahlBannerCell.groupedPromo = null;
        Function0 function0 = dahlBannerCell.onDismissCallback;
        if (function0 == null) {
            return null;
        }
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit resolveDeepLink$lambda$25(DahlBannerCell dahlBannerCell, String str, Position.Type type) {
        dahlBannerCell.dismissBanner(str, type);
        dahlBannerCell.groupedPromo = null;
        Function0 function0 = dahlBannerCell.onDismissCallback;
        if (function0 == null) {
            return null;
        }
        function0.invoke();
        return Unit.INSTANCE;
    }

    private final void updateButtonColors(Map<Button, PromoButton> map) {
        for (Map.Entry<Button, PromoButton> entry : map.entrySet()) {
            int i = WhenMappings.$EnumSwitchMapping$0[entry.getValue().getType().ordinal()];
            if (i == 1) {
                entry.getKey().setTextColor(Theme.getColor(Theme.key_featuredStickers_addButton));
            } else if (i == 2) {
                Button key = entry.getKey();
                key.setBackground(Theme.createSimpleSelectorRoundRectDrawable(1000, Theme.getColor(Theme.key_featuredStickers_addButton), Theme.getColor(Theme.key_featuredStickers_addButtonPressed)));
                key.setTextColor(-1);
            } else if (i == 3) {
                Button key2 = entry.getKey();
                key2.setBackground(Theme.createSimpleSelectorRoundRectDrawable(1000, Theme.getColor(Theme.key_actionBarActionModeReaction), Theme.blendOver(Theme.getColor(Theme.key_windowBackgroundWhite), Theme.getColor(Theme.key_listSelector))));
                key2.setTextColor(Theme.getColor(Theme.key_windowBackgroundWhiteBlackText));
            } else if (i != 4) {
                throw new NoWhenBranchMatchedException();
            }
        }
    }
}
