package ru.dahl.messenger.ui.components;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.R;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.LayoutHelper;
import org.telegram.ui.Components.LinkSpanDrawable;
import org.telegram.ui.Components.TextHelper;

/* JADX INFO: compiled from: SimpleBottomSheet.kt */
/* JADX INFO: loaded from: classes5.dex */
@SuppressLint({"ViewConstructor"})
final class BottomSheetView extends LinearLayout {
    private Function0 dismiss;
    private final ImageView icon;
    private final FrameLayout iconContainer;
    private final Button primaryButton;
    private final Theme.ResourcesProvider resourcesProvider;
    private final TextView secondaryButton;
    private final TextView subtitle;
    private final TextView title;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BottomSheetView(Context context, Theme.ResourcesProvider resourcesProvider) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.resourcesProvider = resourcesProvider;
        setOrientation(1);
        setPadding(0, 0, 0, AndroidUtilities.dp(16.0f));
        ImageButton imageButton = new ImageButton(context);
        imageButton.setBackground(null);
        if (Theme.isCurrentThemeDark()) {
            imageButton.setImageResource(R.drawable.close_fill_24_grey);
        } else {
            imageButton.setImageResource(R.drawable.close_fill_24_bright);
        }
        imageButton.setOnClickListener(new View.OnClickListener() { // from class: ru.dahl.messenger.ui.components.BottomSheetView$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BottomSheetView._init_$lambda$0(this.f$0, view);
            }
        });
        addView(imageButton, LayoutHelper.createLinear(24, 24, 8388661, 16, 16, 16, 0));
        FrameLayout frameLayout = new FrameLayout(context);
        this.iconContainer = frameLayout;
        frameLayout.setBackground(Theme.createCircleDrawable(AndroidUtilities.dp(80.0f), Theme.getColor(Theme.key_featuredStickers_addButton, resourcesProvider)));
        ImageView imageView = new ImageView(context);
        this.icon = imageView;
        frameLayout.addView(imageView, LayoutHelper.createFrame(52, 52, 17));
        addView(frameLayout, LayoutHelper.createLinear(80, 80, 1, 0, -24, 0, 0));
        imageView.setVisibility(8);
        LinkSpanDrawable.LinksTextView linksTextViewMakeLinkTextView = TextHelper.makeLinkTextView(context, 22.0f, Theme.key_windowBackgroundWhiteBlackText, false, resourcesProvider);
        this.title = linksTextViewMakeLinkTextView;
        linksTextViewMakeLinkTextView.setGravity(17);
        addView(linksTextViewMakeLinkTextView, LayoutHelper.createLinear(-1, -2, 1, 16, 16, 16, 4));
        linksTextViewMakeLinkTextView.setVisibility(8);
        LinkSpanDrawable.LinksTextView linksTextViewMakeLinkTextView2 = TextHelper.makeLinkTextView(context, 14.0f, Theme.key_windowBackgroundWhiteGrayText, false, resourcesProvider);
        this.subtitle = linksTextViewMakeLinkTextView2;
        linksTextViewMakeLinkTextView2.setGravity(17);
        addView(linksTextViewMakeLinkTextView2, LayoutHelper.createLinear(-1, -2, 1, 16, 0, 16, 0));
        linksTextViewMakeLinkTextView2.setVisibility(8);
        Button button = new Button(context);
        this.primaryButton = button;
        button.setPadding(AndroidUtilities.dp(34.0f), 0, AndroidUtilities.dp(34.0f), 0);
        button.setGravity(17);
        button.setTextSize(2, 16.0f);
        button.setTypeface(AndroidUtilities.bold());
        button.setAllCaps(false);
        button.setTextColor(Theme.getColor(Theme.key_featuredStickers_buttonText));
        int iDp = AndroidUtilities.dp(6.0f);
        int i = Theme.key_dialogButton;
        button.setBackgroundDrawable(Theme.createSimpleSelectorRoundRectDrawable(iDp, Theme.getColor(i), Theme.getColor(Theme.key_featuredStickers_addButtonPressed)));
        addView(button, LayoutHelper.createLinear(-1, 48, 1, 16, 24, 16, 0));
        button.setVisibility(8);
        TextView textView = new TextView(context);
        this.secondaryButton = textView;
        textView.setPadding(AndroidUtilities.dp(34.0f), AndroidUtilities.dp(12.0f), AndroidUtilities.dp(34.0f), 0);
        textView.setGravity(17);
        textView.setTextSize(1, 16.0f);
        textView.setTypeface(AndroidUtilities.bold());
        textView.setTextColor(Theme.getColor(i));
        addView(textView, LayoutHelper.createLinear(-1, 48, 1, 16, 8, 16, 0));
        textView.setVisibility(8);
    }

    public final Function0 getDismiss() {
        return this.dismiss;
    }

    public final void setDismiss(Function0 function0) {
        this.dismiss = function0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$0(BottomSheetView bottomSheetView, View view) {
        Function0 function0 = bottomSheetView.dismiss;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public static /* synthetic */ void setIcon$default(BottomSheetView bottomSheetView, int i, boolean z, float f, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            f = 40.0f;
        }
        bottomSheetView.setIcon(i, z, f);
    }

    public final void setIcon(int i, boolean z, float f) {
        this.icon.setVisibility(0);
        this.icon.setImageResource(i);
        int iDp = AndroidUtilities.dp(80.0f);
        ViewGroup.LayoutParams layoutParams = this.icon.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        layoutParams2.width = AndroidUtilities.dp(f);
        layoutParams2.height = AndroidUtilities.dp(f);
        if (z) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(1);
            gradientDrawable.setColors(new int[]{Color.parseColor("#3D4052"), Color.parseColor("#282A36"), Color.parseColor("#09090C")});
            gradientDrawable.setGradientType(0);
            gradientDrawable.setSize(iDp, iDp);
            this.iconContainer.setBackground(gradientDrawable);
            return;
        }
        if (iDp != layoutParams2.width) {
            this.iconContainer.setBackground(Theme.createCircleDrawable(iDp, Theme.getColor(Theme.key_featuredStickers_addButton, this.resourcesProvider)));
        } else {
            this.iconContainer.setBackground(null);
        }
    }

    public final void setTitle(CharSequence text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.title.setVisibility(0);
        this.title.setText(text);
    }

    public final void setSubTitle(CharSequence text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.subtitle.setVisibility(0);
        this.subtitle.setText(text);
    }

    public final void configurePrimaryButton(CharSequence text, View.OnClickListener onClickListener) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(onClickListener, "onClickListener");
        this.primaryButton.setVisibility(0);
        this.primaryButton.setText(text);
        this.primaryButton.setOnClickListener(onClickListener);
    }

    public final void configureSecondaryButton(CharSequence text, View.OnClickListener onClickListener) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(onClickListener, "onClickListener");
        this.secondaryButton.setVisibility(0);
        this.secondaryButton.setText(text);
        this.secondaryButton.setOnClickListener(onClickListener);
    }
}
