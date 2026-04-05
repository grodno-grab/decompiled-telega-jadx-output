package ru.dahl.messenger.ui.cells;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.RLottieDrawable;
import org.telegram.ui.Components.RLottieImageView;

/* JADX INFO: compiled from: CustomTextSettingsCell.kt */
/* JADX INFO: loaded from: classes5.dex */
public final class CustomTextSettingsCell extends FrameLayout {
    public static final Companion Companion = new Companion(null);
    private final LinearLayout container;
    private final LinearLayout contentRow;
    private final View divider;
    private final RLottieImageView icon;
    private final TextView linkTextView;
    private final TextView subtitleTextView;
    private final LinearLayout textContainer;
    private final TextView titleTextView;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CustomTextSettingsCell(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CustomTextSettingsCell(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ CustomTextSettingsCell(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomTextSettingsCell(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1, 16));
        linearLayout.setPadding(AndroidUtilities.dp(21.0f), AndroidUtilities.dp(8.0f), AndroidUtilities.dp(21.0f), AndroidUtilities.dp(2.0f));
        this.container = linearLayout;
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(0);
        linearLayout2.setLayoutParams(new FrameLayout.LayoutParams(-1, -2, 16));
        this.contentRow = linearLayout2;
        LinearLayout linearLayout3 = new LinearLayout(context);
        linearLayout3.setOrientation(1);
        linearLayout3.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        this.textContainer = linearLayout3;
        RLottieImageView rLottieImageView = new RLottieImageView(context);
        rLottieImageView.setScaleType(ImageView.ScaleType.CENTER);
        rLottieImageView.setColorFilter(new PorterDuffColorFilter(Theme.getColor(Theme.key_windowBackgroundWhiteGrayIcon), PorterDuff.Mode.MULTIPLY));
        this.icon = rLottieImageView;
        TextView textView = new TextView(context);
        textView.setTextColor(Theme.getColor(Theme.key_windowBackgroundWhiteBlackText));
        textView.setTextSize(1, 16.0f);
        textView.setMaxLines(2);
        textView.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        this.titleTextView = textView;
        TextView textView2 = new TextView(context);
        textView2.setTextColor(Theme.getColor(Theme.key_windowBackgroundWhiteGrayText2));
        textView2.setTextSize(1, 14.0f);
        textView2.setMaxLines(2);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.topMargin = AndroidUtilities.dp(2.0f);
        textView2.setLayoutParams(layoutParams);
        this.subtitleTextView = textView2;
        TextView textView3 = new TextView(context);
        textView3.setTextColor(Theme.getColor(Theme.key_windowBackgroundWhiteValueText));
        textView3.setPadding(AndroidUtilities.dp(24.0f), 0, 0, 0);
        textView3.setTextSize(1, 16.0f);
        textView3.setMaxLines(1);
        textView3.setEllipsize(TextUtils.TruncateAt.END);
        textView3.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        textView3.setGravity(8388629);
        this.linkTextView = textView3;
        View view = new View(context);
        view.setBackgroundColor(Theme.dividerPaint.getColor());
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, 1);
        layoutParams2.topMargin = AndroidUtilities.dp(8.0f);
        view.setLayoutParams(layoutParams2);
        this.divider = view;
        addView(linearLayout);
        linearLayout.addView(linearLayout2);
        linearLayout.addView(view);
        linearLayout2.addView(rLottieImageView);
        linearLayout2.addView(linearLayout3);
        linearLayout2.addView(textView3);
        linearLayout3.addView(textView);
        linearLayout3.addView(textView2);
        rLottieImageView.setVisibility(8);
    }

    public final void setTitle(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.titleTextView.setText(text);
    }

    public final void setSubtitle(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.subtitleTextView.setText(text);
    }

    public final void setLinkText(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.linkTextView.setText(text);
    }

    public final void setTextAndValueAndInfo(String text, String value, String info) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(info, "info");
        this.titleTextView.setText(text);
        this.linkTextView.setText(value);
        this.subtitleTextView.setText(info);
        this.icon.setVisibility(8);
    }

    public final void setTextAndValueAndIcon(CharSequence charSequence, CharSequence charSequence2, Drawable drawable) {
        this.titleTextView.setText(charSequence);
        this.linkTextView.setText(charSequence2);
        if (drawable instanceof RLottieDrawable) {
            this.icon.setAnimation((RLottieDrawable) drawable);
        } else {
            this.icon.setImageDrawable(drawable);
        }
        this.icon.setVisibility(0);
        this.titleTextView.setPaddingRelative(AndroidUtilities.dp(28.0f), AndroidUtilities.dp(4.0f), 0, 0);
        this.linkTextView.setVisibility(0);
        this.icon.setPadding(0, AndroidUtilities.dp(6.0f), 0, 0);
        this.subtitleTextView.setVisibility(8);
        ViewGroup.LayoutParams layoutParams = this.divider.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        ((LinearLayout.LayoutParams) layoutParams).setMarginStart(AndroidUtilities.dp(48.0f));
        LinearLayout linearLayout = this.container;
        linearLayout.setPaddingRelative(linearLayout.getPaddingStart(), linearLayout.getPaddingTop(), 0, linearLayout.getPaddingBottom());
        TextView textView = this.linkTextView;
        textView.setPaddingRelative(textView.getPaddingStart(), textView.getPaddingTop(), AndroidUtilities.dp(21.0f), textView.getPaddingBottom());
    }

    public static /* synthetic */ void setColors$default(CustomTextSettingsCell customTextSettingsCell, int i, int i2, int i3, int i4, int i5, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            i = Theme.getColor(Theme.key_windowBackgroundWhiteGrayIcon);
        }
        if ((i6 & 2) != 0) {
            i2 = Theme.getColor(Theme.key_windowBackgroundWhiteBlackText);
        }
        int i7 = i2;
        if ((i6 & 4) != 0) {
            i3 = Theme.getColor(Theme.key_windowBackgroundWhiteGrayText2);
        }
        int i8 = i3;
        if ((i6 & 8) != 0) {
            i4 = Theme.getColor(Theme.key_windowBackgroundWhiteValueText);
        }
        int i9 = i4;
        if ((i6 & 16) != 0) {
            i5 = Theme.dividerPaint.getColor();
        }
        customTextSettingsCell.setColors(i, i7, i8, i9, i5);
    }

    public final void setColors(int i, int i2, int i3, int i4, int i5) {
        this.titleTextView.setTextColor(i2);
        this.subtitleTextView.setTextColor(i3);
        this.linkTextView.setTextColor(i4);
        this.divider.setBackgroundColor(i5);
        this.icon.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.MULTIPLY));
    }

    /* JADX INFO: compiled from: CustomTextSettingsCell.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final CustomTextSettingsCell create(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return new CustomTextSettingsCell(context, null, 0, 6, null);
        }
    }
}
