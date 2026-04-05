package ru.dahl.messenger.ui.components;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.LocaleController;
import org.telegram.messenger.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.Components.LayoutHelper;

/* JADX INFO: loaded from: classes5.dex */
public class IconTextCheckCell extends FrameLayout {
    private final AppCompatImageView check;
    private final AppCompatImageView icon;
    private boolean needDivider;
    private final TextView textView;

    public IconTextCheckCell(Context context) {
        this(context, false, false);
    }

    public IconTextCheckCell(Context context, boolean z, boolean z2) {
        super(context);
        boolean z3 = LocaleController.isRTL;
        z3 = z2 ? !z3 : z3;
        AppCompatImageView appCompatImageView = new AppCompatImageView(context);
        this.icon = appCompatImageView;
        appCompatImageView.setScaleType(ImageView.ScaleType.CENTER);
        int color = Theme.getColor(Theme.key_windowBackgroundWhiteGrayIcon);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        appCompatImageView.setColorFilter(new PorterDuffColorFilter(color, mode));
        addView(appCompatImageView, LayoutHelper.createFrame(24, 24.0f, (z3 ? 5 : 3) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
        TextView textView = new TextView(context);
        this.textView = textView;
        textView.setTextColor(Theme.getColor(z ? Theme.key_dialogTextBlack : Theme.key_windowBackgroundWhiteBlackText));
        textView.setTextSize(1, 16.0f);
        textView.setLines(1);
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        textView.setGravity((LocaleController.isRTL ? 5 : 3) | 16);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        addView(textView, LayoutHelper.createFrame(-1, -1.0f, (z3 ? 5 : 3) | 48, z3 ? 66.0f : 71.0f, 0.0f, z3 ? 71.0f : 66.0f, 0.0f));
        AppCompatImageView appCompatImageView2 = new AppCompatImageView(context);
        this.check = appCompatImageView2;
        appCompatImageView2.setImageResource(R.drawable.checkbig);
        appCompatImageView2.setColorFilter(new PorterDuffColorFilter(Theme.getColor(Theme.key_switchTrackChecked), mode));
        addView(appCompatImageView2, LayoutHelper.createFrame(18, 18.0f, (z3 ? 3 : 5) | 16, 22.0f, 0.0f, 22.0f, 0.0f));
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(AndroidUtilities.dp(50.0f) + (this.needDivider ? 1 : 0), TLObject.FLAG_30));
    }

    public void setIconTextAndCheck(int i, String str, boolean z, boolean z2) {
        this.icon.setImageResource(i);
        this.textView.setText(str);
        this.check.setVisibility(z ? 0 : 4);
        this.needDivider = z2;
        setWillNotDraw(!z2);
    }

    public void setChecked(boolean z) {
        this.check.setVisibility(z ? 0 : 4);
    }

    public boolean isChecked() {
        return this.check.getVisibility() == 0;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        if (this.needDivider) {
            canvas.drawLine(LocaleController.isRTL ? 0.0f : AndroidUtilities.dp(70.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (LocaleController.isRTL ? AndroidUtilities.dp(70.0f) : 0), getMeasuredHeight() - 1, Theme.dividerPaint);
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.CheckBox");
        accessibilityNodeInfo.setCheckable(true);
        accessibilityNodeInfo.setChecked(isChecked());
    }
}
