package ru.dahl.messenger.ui.components;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.core.graphics.ColorUtils;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.load.resource.bitmap.CenterCrop;
import com.bumptech.glide.load.resource.bitmap.FitCenter;
import com.bumptech.glide.load.resource.bitmap.GranularRoundedCorners;
import com.bumptech.glide.load.resource.bitmap.RoundedCorners;
import com.fasterxml.jackson.core.JsonPointer;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.R;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.LayoutHelper;
import ru.dahl.messenger.data.entity.Appearance;
import ru.dahl.messenger.data.entity.BodyAction;
import ru.dahl.messenger.data.entity.CustomColors;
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
import ru.dahl.messenger.utils.DahlUtils;
import ru.dahl.messenger.utils.Tracker;

/* JADX INFO: compiled from: FullscreenBottomSheet.kt */
/* JADX INFO: loaded from: classes5.dex */
@SuppressLint({"ViewConstructor"})
public final class FullscreenBottomSheetCell extends RelativeLayout {
    private final LinkedHashMap<Button, PromoButton> buttonsMap;
    private LinearLayout buttonsView;
    private ImageView closeView;
    private PromoData currentPromoData;
    private String currentPromoId;
    private View gradientOverlayView;
    private ImageView iconView;
    private ImageView illustrationSquareView;
    private ImageView illustrationView;
    private boolean isInsideSlider;
    private TextView messageView;
    private final Function0 onDismissCallback;
    private ConstraintLayout parent;
    private final BaseFragment parentFragment;
    private final Position.Type promoType;
    private LinearLayout textContainer;
    private TextView titleView;

    /* JADX INFO: compiled from: FullscreenBottomSheet.kt */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[Image.Type.values().length];
            try {
                iArr[Image.Type.ICON.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Image.Type.MARKER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Image.Type.ILLUSTRATION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Image.Type.ILLUSTRATION_SQUARE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[PromoButton.Type.values().length];
            try {
                iArr2[PromoButton.Type.LINK.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[PromoButton.Type.ROUND_FILLED.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[PromoButton.Type.ROUND_FILLED_GRAY.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[PromoButton.Type.NONE.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureBanner$lambda$2$lambda$1(View view) {
    }

    public final Position.Type getPromoType() {
        return this.promoType;
    }

    public final BaseFragment getParentFragment() {
        return this.parentFragment;
    }

    public final Function0 getOnDismissCallback() {
        return this.onDismissCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FullscreenBottomSheetCell(Context context, Position.Type promoType, BaseFragment parentFragment, Function0 onDismissCallback) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(promoType, "promoType");
        Intrinsics.checkNotNullParameter(parentFragment, "parentFragment");
        Intrinsics.checkNotNullParameter(onDismissCallback, "onDismissCallback");
        this.promoType = promoType;
        this.parentFragment = parentFragment;
        this.onDismissCallback = onDismissCallback;
        this.buttonsMap = new LinkedHashMap<>();
        View viewInflate = View.inflate(context, R.layout.fullscreen_bottom_sheet, this);
        this.parent = (ConstraintLayout) viewInflate.findViewById(R.id.parent);
        this.textContainer = (LinearLayout) viewInflate.findViewById(R.id.textContainer);
        this.titleView = (TextView) viewInflate.findViewById(R.id.title);
        this.messageView = (TextView) viewInflate.findViewById(R.id.message);
        this.gradientOverlayView = viewInflate.findViewById(R.id.gradientOverlay);
        this.iconView = (ImageView) viewInflate.findViewById(R.id.iconView);
        this.illustrationSquareView = (ImageView) viewInflate.findViewById(R.id.illustrationSquareView);
        this.illustrationView = (ImageView) viewInflate.findViewById(R.id.illustrationView);
        this.buttonsView = (LinearLayout) viewInflate.findViewById(R.id.buttonsContainer);
        this.closeView = (ImageView) viewInflate.findViewById(R.id.closeView);
    }

    public static /* synthetic */ void configureBanner$default(FullscreenBottomSheetCell fullscreenBottomSheetCell, String str, PromoData promoData, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        fullscreenBottomSheetCell.configureBanner(str, promoData, z);
    }

    public final void configureBanner(final String promoId, PromoData promoData, boolean z) {
        ImageView imageView;
        Intrinsics.checkNotNullParameter(promoId, "promoId");
        Intrinsics.checkNotNullParameter(promoData, "promoData");
        this.currentPromoId = promoId;
        this.currentPromoData = promoData;
        this.isInsideSlider = z;
        ImageView imageView2 = this.closeView;
        if (imageView2 != null) {
            imageView2.setVisibility(promoData.getUserControls().getCanDismiss() ? 0 : 8);
        }
        Image image = promoData.getImage();
        Image.Type type = image != null ? image.getType() : null;
        Image.Type type2 = Image.Type.ILLUSTRATION;
        if (type != type2) {
            Image image2 = promoData.getImage();
            if ((image2 != null ? image2.getType() : null) != Image.Type.ILLUSTRATION_SQUARE) {
                if (Theme.isCurrentThemeDark()) {
                    ImageView imageView3 = this.closeView;
                    if (imageView3 != null) {
                        imageView3.setImageResource(R.drawable.close_fill_24_grey);
                    }
                } else {
                    ImageView imageView4 = this.closeView;
                    if (imageView4 != null) {
                        imageView4.setImageResource(R.drawable.close_fill_24_bright);
                    }
                }
            }
        }
        ImageView imageView5 = this.closeView;
        if (imageView5 != null) {
            imageView5.setOnClickListener(new View.OnClickListener() { // from class: ru.dahl.messenger.ui.components.FullscreenBottomSheetCell$$ExternalSyntheticLambda3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    FullscreenBottomSheetCell.configureBanner$lambda$0(this.f$0, promoId, view);
                }
            });
        }
        LinearLayout linearLayout = this.buttonsView;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
        }
        this.buttonsMap.clear();
        LinearLayout linearLayout2 = this.buttonsView;
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(8);
        }
        configureImage(promoData.getImage(), promoData.getAppearance().getCustomColors() != null);
        TextView textView = this.titleView;
        if (textView != null) {
            textView.setText(promoData.getTitle());
        }
        TextView textView2 = this.titleView;
        if (textView2 != null) {
            textView2.setMaxLines(3);
        }
        TextView textView3 = this.titleView;
        if (textView3 != null) {
            textView3.setEllipsize(TextUtils.TruncateAt.END);
        }
        TextView textView4 = this.titleView;
        if (textView4 != null) {
            textView4.setTypeface(AndroidUtilities.getTypeface(AndroidUtilities.TYPEFACE_ROBOTO_SEMI_BOLD));
        }
        TextView textView5 = this.messageView;
        if (textView5 != null) {
            List<PromoButton> promoButtons = promoData.getPromoButtons();
            Integer numValueOf = promoButtons != null ? Integer.valueOf(promoButtons.size()) : null;
            textView5.setMaxLines(((numValueOf != null && numValueOf.intValue() == 1) || numValueOf == null || numValueOf.intValue() != 2) ? 11 : 6);
        }
        if (promoData.getDescription() != null) {
            TextView textView6 = this.messageView;
            if (textView6 != null) {
                textView6.setText(promoData.getDescription());
            }
            TextView textView7 = this.messageView;
            if (textView7 != null) {
                textView7.setEllipsize(TextUtils.TruncateAt.END);
            }
            TextView textView8 = this.messageView;
            if (textView8 != null) {
                textView8.setVisibility(0);
            }
        } else {
            TextView textView9 = this.messageView;
            if (textView9 != null) {
                textView9.setVisibility(8);
            }
            if (!z && (imageView = this.closeView) != null) {
                imageView.setPadding(AndroidUtilities.dp(0.0f), AndroidUtilities.dp(0.0f), AndroidUtilities.dp(0.0f), AndroidUtilities.dp(0.0f));
            }
            setGravity(16);
        }
        Appearance appearance = promoData.getAppearance();
        Image image3 = promoData.getImage();
        applyAppearanceTheme(appearance, (image3 != null ? image3.getType() : null) == type2);
        BodyAction bodyAction = promoData.getBodyAction();
        if (bodyAction != null && bodyAction.getValue() != null) {
            setOnClickListener(new View.OnClickListener() { // from class: ru.dahl.messenger.ui.components.FullscreenBottomSheetCell$$ExternalSyntheticLambda4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    FullscreenBottomSheetCell.configureBanner$lambda$2$lambda$1(view);
                }
            });
        }
        if (promoData.getPromoButtons() != null) {
            for (PromoButton promoButton : promoData.getPromoButtons()) {
                View viewConfigureButton = configureButton(promoId, promoButton, promoData.getAppearance());
                LinearLayout linearLayout3 = this.buttonsView;
                if (linearLayout3 != null) {
                    int iDp = AndroidUtilities.dp(8.0f);
                    PromoButton.Type type3 = promoButton.getType();
                    PromoButton.Type type4 = PromoButton.Type.LINK;
                    linearLayout3.addView(viewConfigureButton, LayoutHelper.createLinear(-1, -2, 17, iDp, type3 != type4 ? AndroidUtilities.dp(2.0f) : AndroidUtilities.dp(4.0f), AndroidUtilities.dp(8.0f), promoButton.getType() == type4 ? AndroidUtilities.dp(6.0f) : AndroidUtilities.dp(4.0f)));
                }
            }
            LinearLayout linearLayout4 = this.buttonsView;
            if (linearLayout4 != null) {
                linearLayout4.setVisibility(0);
                return;
            }
            return;
        }
        LinearLayout linearLayout5 = this.buttonsView;
        if (linearLayout5 != null) {
            linearLayout5.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureBanner$lambda$0(FullscreenBottomSheetCell fullscreenBottomSheetCell, String str, View view) {
        fullscreenBottomSheetCell.dismissBanner(str, fullscreenBottomSheetCell.promoType);
        fullscreenBottomSheetCell.onDismissCallback.invoke();
    }

    private final void configureImage(Image image, boolean z) {
        ImageView imageView;
        ImageView imageView2;
        if (image != null) {
            ImageView imageView3 = this.iconView;
            if (imageView3 == null || (imageView = this.illustrationView) == null || (imageView2 = this.illustrationSquareView) == null) {
                return;
            }
            ConstraintSet constraintSet = new ConstraintSet();
            constraintSet.clone(this.parent);
            int i = WhenMappings.$EnumSwitchMapping$0[image.getType().ordinal()];
            if (i == 1) {
                String contentLink = image.getContentLink();
                if (contentLink != null) {
                    ((RequestBuilder) ((RequestBuilder) Glide.with(this).load(contentLink).transform(new CenterCrop())).diskCacheStrategy(DiskCacheStrategy.ALL)).into(imageView3);
                }
                constraintSet.connect(R.id.textContainer, 3, R.id.iconView, 4, 16);
                if (!z) {
                    updateIconTint();
                }
            } else if (i == 2) {
                String contentLink2 = image.getContentLink();
                if (contentLink2 != null) {
                    ((RequestBuilder) ((RequestBuilder) Glide.with(this).load(contentLink2).transform(new FitCenter(), new RoundedCorners(AndroidUtilities.dp(72.0f)))).diskCacheStrategy(DiskCacheStrategy.ALL)).into(imageView3);
                }
                constraintSet.connect(R.id.textContainer, 3, R.id.iconView, 4, 16);
            } else if (i == 3) {
                String contentLink3 = image.getContentLink();
                if (contentLink3 != null) {
                    ((RequestBuilder) ((RequestBuilder) Glide.with(this).load(contentLink3).transform(new CenterCrop(), new GranularRoundedCorners(30.0f, 30.0f, 0.0f, 0.0f))).diskCacheStrategy(DiskCacheStrategy.ALL)).into(imageView);
                }
                int i2 = R.id.textContainer;
                constraintSet.connect(i2, 4, R.id.buttonsContainer, 3, 0);
                constraintSet.setVerticalBias(i2, 0.75f);
            } else {
                if (i != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                String contentLink4 = image.getContentLink();
                if (contentLink4 != null) {
                    ((RequestBuilder) ((RequestBuilder) Glide.with(this).load(contentLink4).transform(new CenterCrop(), new GranularRoundedCorners(30.0f, 30.0f, 0.0f, 0.0f))).diskCacheStrategy(DiskCacheStrategy.ALL)).into(imageView2);
                }
            }
            constraintSet.applyTo(this.parent);
            return;
        }
        ImageView imageView4 = this.iconView;
        if (imageView4 != null) {
            imageView4.setVisibility(4);
        }
        ImageView imageView5 = this.illustrationView;
        if (imageView5 != null) {
            imageView5.setVisibility(4);
        }
        ImageView imageView6 = this.illustrationSquareView;
        if (imageView6 != null) {
            imageView6.setVisibility(4);
        }
    }

    private final void applyAppearanceTheme(Appearance appearance, boolean z) {
        int color;
        int color2;
        String descriptionText;
        String titleText;
        String background;
        CustomColors customColors = appearance.getCustomColors();
        if (customColors == null || (background = customColors.getBackground()) == null) {
            Theme.getColor(Theme.key_windowBackgroundWhite);
        } else {
            Color.parseColor(background);
        }
        if (customColors == null || (titleText = customColors.getTitleText()) == null) {
            color = Theme.getColor(Theme.key_windowBackgroundWhiteBlackText);
        } else {
            color = Color.parseColor(titleText);
        }
        if (customColors == null || (descriptionText = customColors.getDescriptionText()) == null) {
            color2 = Theme.getColor(Theme.key_windowBackgroundWhiteBlackText);
        } else {
            color2 = Color.parseColor(descriptionText);
        }
        if (z) {
            View view = this.gradientOverlayView;
            if (view != null) {
                view.setVisibility(0);
            }
            LinearLayout linearLayout = this.textContainer;
            if (linearLayout != null) {
                linearLayout.bringToFront();
            }
        }
        setBackground(null);
        TextView textView = this.titleView;
        if (textView != null) {
            textView.setTextColor(color);
        }
        TextView textView2 = this.messageView;
        if (textView2 != null) {
            textView2.setTextColor(color2);
        }
    }

    private final View configureButton(final String str, final PromoButton promoButton, Appearance appearance) {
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
        int i = WhenMappings.$EnumSwitchMapping$1[promoButton.getType().ordinal()];
        if (i == 1) {
            button = new Button(getContext());
            button.setMinWidth(0);
            button.setMinimumWidth(0);
            button.setPadding(0, 0, 0, 0);
            button.setGravity(49);
            button.setText(promoButton.getTitle());
            button.setTypeface(AndroidUtilities.getTypeface(AndroidUtilities.TYPEFACE_ROBOTO_SEMI_BOLD));
            button.setTextSize(15.0f);
            button.setIncludeFontPadding(false);
            button.setAllCaps(false);
            CustomColors customColors = appearance.getCustomColors();
            if (customColors == null || (secondaryButtonText = customColors.getSecondaryButtonText()) == null) {
                color = Theme.getColor(Theme.key_featuredStickers_addButton);
            } else {
                color = Color.parseColor(secondaryButtonText);
            }
            button.setTextColor(color);
            button.setBackground(null);
        } else if (i == 2) {
            button = new Button(getContext());
            button.setPadding(AndroidUtilities.dp(24.0f), AndroidUtilities.dp(16.0f), AndroidUtilities.dp(24.0f), AndroidUtilities.dp(16.0f));
            button.setText(promoButton.getTitle());
            int iDp = AndroidUtilities.dp(8.0f);
            CustomColors customColors2 = appearance.getCustomColors();
            if (customColors2 == null || (primaryButtonBackground = customColors2.getPrimaryButtonBackground()) == null) {
                color2 = Theme.getColor(Theme.key_featuredStickers_addButton);
            } else {
                color2 = Color.parseColor(primaryButtonBackground);
            }
            button.setBackground(Theme.createSimpleSelectorRoundRectDrawable(iDp, color2, Theme.blendOver(Theme.getColor(Theme.key_windowBackgroundWhite), Theme.getColor(Theme.key_listSelector))));
            button.setTypeface(AndroidUtilities.getTypeface(AndroidUtilities.TYPEFACE_ROBOTO_SEMI_BOLD));
            button.setGravity(17);
            button.setTextAlignment(4);
            button.setOutlineProvider(null);
            button.setMinHeight(0);
            button.setElevation(0.0f);
            button.setAllCaps(false);
            button.setIncludeFontPadding(false);
            button.setTextSize(15.0f);
            CustomColors customColors3 = appearance.getCustomColors();
            button.setTextColor((customColors3 == null || (primaryButtonText = customColors3.getPrimaryButtonText()) == null) ? -1 : Color.parseColor(primaryButtonText));
        } else if (i == 3) {
            button = new Button(getContext());
            button.setPadding(AndroidUtilities.dp(24.0f), AndroidUtilities.dp(16.0f), AndroidUtilities.dp(24.0f), AndroidUtilities.dp(16.0f));
            button.setText(promoButton.getTitle());
            int iDp2 = AndroidUtilities.dp(8.0f);
            CustomColors customColors4 = appearance.getCustomColors();
            if (customColors4 == null || (secondaryButtonBackground = customColors4.getSecondaryButtonBackground()) == null) {
                color3 = Theme.getColor(Theme.key_actionBarActionModeReaction);
            } else {
                color3 = Color.parseColor(secondaryButtonBackground);
            }
            button.setBackground(Theme.createSimpleSelectorRoundRectDrawable(iDp2, color3, Theme.blendOver(Theme.getColor(Theme.key_windowBackgroundWhite), Theme.getColor(Theme.key_listSelector))));
            button.setTypeface(AndroidUtilities.getTypeface(AndroidUtilities.TYPEFACE_ROBOTO_SEMI_BOLD));
            button.setGravity(17);
            button.setTextAlignment(4);
            button.setOutlineProvider(null);
            button.setMinHeight(0);
            button.setElevation(0.0f);
            button.setIncludeFontPadding(false);
            button.setAllCaps(false);
            button.setTextSize(15.0f);
            CustomColors customColors5 = appearance.getCustomColors();
            if (customColors5 == null || (secondaryButtonText2 = customColors5.getSecondaryButtonText()) == null) {
                color4 = Theme.getColor(Theme.key_windowBackgroundWhiteBlackText);
            } else {
                color4 = Color.parseColor(secondaryButtonText2);
            }
            button.setTextColor(color4);
        } else {
            button = new Button(getContext());
            button.setPadding(AndroidUtilities.dp(24.0f), AndroidUtilities.dp(4.0f), AndroidUtilities.dp(24.0f), AndroidUtilities.dp(4.0f));
            button.setText(promoButton.getTitle());
            int iDp3 = AndroidUtilities.dp(6.0f);
            CustomColors customColors6 = appearance.getCustomColors();
            if (customColors6 == null || (primaryButtonBackground2 = customColors6.getPrimaryButtonBackground()) == null) {
                color5 = Theme.getColor(Theme.key_featuredStickers_addButton);
            } else {
                color5 = Color.parseColor(primaryButtonBackground2);
            }
            button.setBackground(Theme.createSimpleSelectorRoundRectDrawable(iDp3, color5, ColorUtils.blendARGB(Theme.getColor(Theme.key_windowBackgroundWhite), Theme.getColor(Theme.key_listSelector), 1.0f)));
            button.setGravity(14);
            button.setOutlineProvider(null);
            button.setMinHeight(0);
            button.setElevation(0.0f);
            button.setAllCaps(false);
            button.setIncludeFontPadding(false);
            button.setTextSize(15.0f);
            CustomColors customColors7 = appearance.getCustomColors();
            button.setTextColor((customColors7 == null || (primaryButtonText2 = customColors7.getPrimaryButtonText()) == null) ? -1 : Color.parseColor(primaryButtonText2));
        }
        button.setOnClickListener(new View.OnClickListener() { // from class: ru.dahl.messenger.ui.components.FullscreenBottomSheetCell$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FullscreenBottomSheetCell.configureButton$lambda$12(promoButton, this, str, view);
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
    public static final void configureButton$lambda$12(PromoButton promoButton, FullscreenBottomSheetCell fullscreenBottomSheetCell, String str, View view) {
        String value;
        OnClick onClick = promoButton.getOnClick();
        if (onClick == null || (value = onClick.getValue()) == null) {
            return;
        }
        int i = WhenMappings.$EnumSwitchMapping$1[promoButton.getType().ordinal()];
        if (i == 1) {
            fullscreenBottomSheetCell.resolveOnClickAction(str, value, PromoClickType.LinkButton.INSTANCE);
            return;
        }
        if (i == 2) {
            fullscreenBottomSheetCell.resolveOnClickAction(str, value, PromoClickType.PrimaryButton.INSTANCE);
        } else if (i == 3) {
            fullscreenBottomSheetCell.resolveOnClickAction(str, value, PromoClickType.SecondaryButton.INSTANCE);
        } else {
            if (i != 4) {
                throw new NoWhenBranchMatchedException();
            }
            fullscreenBottomSheetCell.resolveOnClickAction(str, value, PromoClickType.LinkButton.INSTANCE);
        }
    }

    private final void resolveOnClickAction(String str, String str2, PromoClickType promoClickType) {
        if (!StringsKt.endsWith$default((CharSequence) str2, JsonPointer.SEPARATOR, false, 2, (Object) null)) {
            str2 = str2 + JsonPointer.SEPARATOR;
            Intrinsics.checkNotNull(str2);
        }
        Uri uri = Uri.parse(str2);
        if (StringsKt.equals$default(uri.getScheme(), "dahl", false, 2, null) || StringsKt.equals$default(uri.getScheme(), "telega", false, 2, null)) {
            resolveDeepLink(str, this.promoType, uri);
        } else {
            getContext().startActivity(new Intent("android.intent.action.VIEW", uri));
        }
        PromoRepository.Companion.currentInstance().clickPromo(str, promoClickType);
    }

    private final void resolveDeepLink(final String str, final Position.Type type, Uri uri) {
        String host = uri.getHost();
        if (host != null) {
            int iHashCode = host.hashCode();
            if (iHashCode == -871396564) {
                if (host.equals(DCDeepLinkHandler.MIGRATION_LINK)) {
                    DCMigrationHelper.showReenterBottomSheet(this.parentFragment, new Function0() { // from class: ru.dahl.messenger.ui.components.FullscreenBottomSheetCell$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FullscreenBottomSheetCell.resolveDeepLink$lambda$14(this.f$0, str, type);
                        }
                    });
                    return;
                }
                return;
            }
            if (iHashCode != 22337294) {
                if (iHashCode == 1241973558 && host.equals("app_review")) {
                    InAppReviewHelper.showInAppReviewSheet$default(this.parentFragment, new Function0() { // from class: ru.dahl.messenger.ui.components.FullscreenBottomSheetCell$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FullscreenBottomSheetCell.resolveDeepLink$lambda$13(this.f$0, str, type);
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
    public static final Unit resolveDeepLink$lambda$13(FullscreenBottomSheetCell fullscreenBottomSheetCell, String str, Position.Type type) {
        fullscreenBottomSheetCell.dismissBanner(str, type);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit resolveDeepLink$lambda$14(FullscreenBottomSheetCell fullscreenBottomSheetCell, String str, Position.Type type) {
        fullscreenBottomSheetCell.dismissBanner(str, type);
        return Unit.INSTANCE;
    }

    private final void updateIconTint() {
        if (Theme.isCurrentThemeNight()) {
            ImageView imageView = this.iconView;
            if (imageView != null) {
                imageView.setColorFilter(Theme.getColor(Theme.key_windowBackgroundWhiteBlackText));
                return;
            }
            return;
        }
        ImageView imageView2 = this.iconView;
        if (imageView2 != null) {
            imageView2.setColorFilter(Theme.getColor(Theme.key_windowBackgroundWhiteBlackText));
        }
    }

    public final void updateColors() {
        if (!this.buttonsMap.isEmpty()) {
            updateButtonColors(this.buttonsMap);
        }
        updateIconTint();
    }

    private final void dismissBanner(String str, Position.Type type) {
        PromoRepository.Companion.currentInstance().dismissPromo(str, type);
    }

    private final void updateButtonColors(Map<Button, PromoButton> map) {
        for (Map.Entry<Button, PromoButton> entry : map.entrySet()) {
            Button key = entry.getKey();
            int i = WhenMappings.$EnumSwitchMapping$1[entry.getValue().getType().ordinal()];
            if (i == 1) {
                key.setTextColor(Theme.getColor(Theme.key_featuredStickers_addButton));
            } else if (i == 2) {
                key.setBackground(Theme.createSimpleSelectorRoundRectDrawable(AndroidUtilities.dp(1000.0f), Theme.getColor(Theme.key_featuredStickers_addButton), Theme.getColor(Theme.key_featuredStickers_addButtonPressed)));
                key.setTextColor(-1);
            } else if (i == 3) {
                key.setBackground(Theme.createSimpleSelectorRoundRectDrawable(AndroidUtilities.dp(1000.0f), Theme.getColor(Theme.key_actionBarActionModeReaction), ColorUtils.blendARGB(Theme.getColor(Theme.key_windowBackgroundWhite), Theme.getColor(Theme.key_listSelector), 1.0f)));
                key.setTextColor(Theme.getColor(Theme.key_windowBackgroundWhiteBlackText));
            } else if (i != 4) {
                throw new NoWhenBranchMatchedException();
            }
        }
    }
}
